#include "pch.h"
#include "HT.h"
#include <Windows.h>
#include <iostream>
#include <string>
#include <regex>
#include <TCHAR.H>
#include <time.h>
#include <stdio.h>

using namespace std;

namespace HT
{
	int CurrentSize = 0;

	HTMeta::HTMeta() {

	}

	HTMeta::HTMeta(
		int Capacity,
		int SecSnapshotInterval,
		int MaxKeyLength,
		int MaxPayloadLength
	)
	{
		this->Capacity = Capacity;
		this->SecSnapshotInterval = SecSnapshotInterval;
		this->MaxKeyLength = MaxKeyLength;
		this->MaxPayloadLength = MaxPayloadLength;
	}

	HTHANDLE::HTHANDLE()
	{
		HTMeta* meta = new HTMeta(10, 10, 10, 10);
		this->Meta = *meta;
	}

	HTHANDLE::HTHANDLE(int Capacity, int SecSnapshotInterval, int MaxKeyLength, int MaxPayloadLength, const char FileName[512])
	{
		HT::HTMeta* meta = new HT::HTMeta(Capacity, SecSnapshotInterval, MaxKeyLength, MaxPayloadLength);
		this->Meta = *meta;
		strcpy(this->FileName, FileName);
	}

	HT::HTHANDLE::HTHANDLE(HT::HTMeta* pHTMeta, const char FileName[512])
	{
		this->Meta = *pHTMeta;
		strcpy(this->FileName, FileName);
	}

	Element::Element()
	{
	}

	Element::Element(const void* key, int keylength)
	{
		this->key = (char*)key;
		this->keylength = keylength;
	}

	Element::Element(const void* key, int keylength, const void* payload, int  payloadlength)
	{
		this->key = (char*)key;
		this->keylength = keylength;
		this->payload = (char*)payload;
		this->payloadlength = payloadlength;
	}

	Element::Element(Element* oldelement, const void* newpayload, int  newpayloadlength)
	{
		oldelement->payload = newpayload;
		oldelement->payloadlength = newpayloadlength;
	}

	DWORD WINAPI snapCallback(LPVOID hthandle)
	{
		int snapTime = ((HT::HTHANDLE*)hthandle)->Meta.SecSnapshotInterval * 1000;
		int slept = 0;

		for (;;)
		{
			int sleepTime = snapTime < 1000 ? snapTime : 500;
			Sleep(sleepTime);
			slept += sleepTime;

			if (snapTime <= slept)
			{
				HT::Snap(((HT::HTHANDLE*)hthandle));
				slept = 0;
			}

			if (!((HT::HTHANDLE*)hthandle)->alive)
				return TRUE;
		}
	}

	int HashBytes(LPCVOID bytes, int numOfBytes)
	{
		LPBYTE pByte = (LPBYTE)bytes;
		int res = 0;

		for (int i = 0; i < numOfBytes; i++)
		{
			res ^= *(pByte + i) << (8 * (i % sizeof(int)));
		}

		return (int)abs(((float)res / 1.61803));
	}

	LPVOID HT::HTHANDLE::keyAddr(int n) const
	{
		return (LPVOID)((LPBYTE)(LPBYTE)this->Addr + sizeof(HTMeta) + n * (this->Meta.MaxKeyLength + this->Meta.MaxPayloadLength));
	}


	LPVOID HT::HTHANDLE::payloadAddr(int n) const
	{
		return (LPVOID)((LPBYTE)(LPBYTE)this->Addr + sizeof(HTMeta) + n * (this->Meta.MaxKeyLength + this->Meta.MaxPayloadLength)
			+ this->Meta.MaxKeyLength);
	}

	bool isMemEmpty(LPCVOID mem, int len)
	{
		LPVOID zeroBuf = malloc(len);
		memset(zeroBuf, 0, len);

		bool res = (0 == memcmp(zeroBuf, mem, len));

		free(zeroBuf);

		return res;
	}

	HTHANDLE* Create(int	Capacity, int SecSnapshotInterval, int MaxKeyLength,
		int MaxPayloadLength, const char FileName[512])
	{
		CurrentSize = 0;
		HT::HTHANDLE* ht = new HT::HTHANDLE(Capacity, SecSnapshotInterval, MaxKeyLength, MaxPayloadLength, FileName);

		wchar_t wtext[60];
		mbstowcs(wtext, ht->FileName, strlen(ht->FileName) + 1);

		ht->File = CreateFile
		(
			wtext,
			GENERIC_WRITE | GENERIC_READ,
			FILE_SHARE_READ | FILE_SHARE_WRITE,
			NULL,
			CREATE_ALWAYS,
			FILE_ATTRIBUTE_NORMAL,
			NULL
		);

		HT::HTMeta* meta = new HT::HTMeta(
			Capacity,
			SecSnapshotInterval,
			MaxKeyLength,
			MaxPayloadLength
		);

		DWORD numberOfMetaBytesWritten;
		WriteFile(
			ht->File,
			meta,
			sizeof(HT::HTMeta),
			&numberOfMetaBytesWritten,
			NULL
		);

		if (ht->FileMapping != NULL)
			return HT::Open(FileName);
		else
			return NULL;
	}

	HTHANDLE* Open(const char FileName[512])
	{
		CurrentSize = 0;
		HT::HTHANDLE* ht = new HTHANDLE();
		strcpy(ht->FileName, FileName);

		wchar_t wtext[60];
		mbstowcs(wtext, ht->FileName, strlen(ht->FileName) + 1);

		ht->File = CreateFile
		(
			wtext,
			GENERIC_WRITE | GENERIC_READ,
			FILE_SHARE_READ | FILE_SHARE_WRITE,
			NULL,
			OPEN_ALWAYS,
			FILE_ATTRIBUTE_NORMAL,
			NULL
		);

		string t;
		HT::HTMeta meta;

		DWORD numberOfBytesRead;
		ReadFile(
			ht->File,
			&meta,
			sizeof(HT::HTMeta),
			&numberOfBytesRead,
			NULL
		);

		ht->Meta = meta;
		ht->MaxContentSize = (ht->Meta.Capacity * (ht->Meta.MaxKeyLength + ht->Meta.MaxPayloadLength));

		ht->FileMapping = CreateFileMapping(
			ht->File,
			NULL,
			PAGE_READWRITE,
			NULL,
			sizeof(HT::HTMeta) + ht->MaxContentSize,
			NULL
		);

		ht->Addr = MapViewOfFile(
			ht->FileMapping,
			FILE_MAP_ALL_ACCESS,
			NULL,
			0, //starting point must be alligned with file page zize
			sizeof(HTMeta) + ht->MaxContentSize
		);
		if (!ht->Addr) {
			printf("MapViewOfFile error N: (%d).\n", GetLastError((HT::HTHANDLE*)ht));
		}

		ht->hSnapThread = CreateThread(NULL, NULL, snapCallback, (LPVOID)ht, NULL, NULL);

		if (ht->FileMapping != NULL)
			return ht;
		else
			return NULL;
	}

	BOOL Snap(const HTHANDLE* hthandle)
	{
		try
		{
			FlushViewOfFile(hthandle->Addr, sizeof(HTMeta) + hthandle->MaxContentSize);
			FlushFileBuffers(hthandle->File);
			return true;
		}
		catch (const std::exception&)
		{
			cout << GetLastError((HT::HTHANDLE*)hthandle);
			return false;
		}
	}

	BOOL Close(HTHANDLE* hthandle)
	{
		try
		{
			hthandle->alive = false;
			WaitForSingleObject(hthandle->hSnapThread, INFINITE);

			UnmapViewOfFile(hthandle->Addr);

			if (!CloseHandle(hthandle->File))
				throw "Close File failed";

			if (!CloseHandle(hthandle->FileMapping))
				throw "Close File failed";

			return true;
		}
		catch (const std::exception&)
		{
			return false;
		}
	}

	BOOL Insert(const HTHANDLE* hthandle, const Element* element)
	{
		try
		{
			int firstEmptyRecordInd = -1;
			int maxKeyLength = hthandle->Meta.MaxKeyLength;
			int hash = HashBytes(element->key, element->keylength) % hthandle->Meta.Capacity;

			for (int ii = hash; ii < hthandle->Meta.Capacity + hash; ii++)
			{
				int i = ii % hthandle->Meta.Capacity;

				LPCVOID nKey = hthandle->keyAddr(i);

				if (isMemEmpty(nKey, maxKeyLength))
					firstEmptyRecordInd = firstEmptyRecordInd == -1 ? i : firstEmptyRecordInd;

				LPVOID maxLenKey = malloc(maxKeyLength);
				memset(maxLenKey, 0, maxKeyLength);
				memcpy(maxLenKey, element->key, element->keylength);

				if (!memcmp(nKey, maxLenKey, maxKeyLength))
				{
					free(maxLenKey);
					cout << GetLastError((HT::HTHANDLE*)hthandle);
					return false;
				}
				free(maxLenKey);
			}

			if (firstEmptyRecordInd == -1)
			{
				cout << GetLastError((HT::HTHANDLE*)hthandle);
				return false;
			}

			LPVOID nKey = hthandle->keyAddr(firstEmptyRecordInd);
			LPVOID nPayload = hthandle->payloadAddr(firstEmptyRecordInd);

			memcpy(nKey, element->key, element->keylength);
			memcpy(nPayload, element->payload, element->payloadlength);

		}
		catch (const std::exception&)
		{
			cout << GetLastError((HT::HTHANDLE*)hthandle);
			return false;
		}
	}

	BOOL Delete(const HTHANDLE* hthandle, const Element* element)
	{
		try
		{
			int maxKeyLength = hthandle->Meta.MaxKeyLength;

			int hash = HashBytes(element->key, element->keylength) % hthandle->Meta.Capacity;

			for (int ii = hash; ii < hthandle->Meta.Capacity + hash; ii++)
			{
				int i = ii % hthandle->Meta.Capacity;

				LPVOID maxLenKey = malloc(maxKeyLength);
				memset(maxLenKey, 0, maxKeyLength);
				memcpy(maxLenKey, element->key, element->keylength);

				LPVOID nKey = hthandle->keyAddr(i);

				if (0 == memcmp(maxLenKey, nKey, maxKeyLength))
				{
					memset(nKey, 0, maxKeyLength + hthandle->Meta.MaxPayloadLength);

					free(maxLenKey);
					return TRUE;
				}
				free(maxLenKey);
			}

		}
		catch (const std::exception&)
		{
			cout << GetLastError((HT::HTHANDLE*)hthandle);
			return false;
		}
	}

	Element* Get(const HTHANDLE* hthandle, const Element* element)
	{
		try
		{
			int maxKeyLength = hthandle->Meta.MaxKeyLength;
			int maxPayloadLength = hthandle->Meta.MaxPayloadLength;

			int hash = HashBytes(element->key, element->keylength) % hthandle->Meta.Capacity;

			for (int ii = hash; ii < hthandle->Meta.Capacity + hash; ii++)
			{
				int i = ii % hthandle->Meta.Capacity;

				LPVOID maxLenKey = malloc(maxKeyLength);
				memset(maxLenKey, 0, maxKeyLength);
				memcpy(maxLenKey, element->key, element->keylength);

				LPVOID nKey = hthandle->keyAddr(i);

				if (0 == memcmp(maxLenKey, nKey, maxKeyLength))
				{
					LPVOID newElKey = malloc(element->keylength);
					memcpy(newElKey, nKey, element->keylength);

					LPVOID newElPayload = malloc(maxPayloadLength);
					memcpy(newElPayload, hthandle->payloadAddr(i), maxPayloadLength);

					HT::Element* el = new HT::Element(
						newElKey,
						element->keylength,
						newElPayload,
						hthandle->Meta.MaxPayloadLength
					);

					free(maxLenKey);
					return el;
				}
				free(maxLenKey);
			}
		}
		catch (const std::exception&)
		{
			cout << GetLastError((HT::HTHANDLE*)hthandle);
			return NULL;
		}
	}

	BOOL Update(const HTHANDLE* hthandle, const Element* oldelement, const void* newpayload, int newpayloadlength)
	{
		try
		{
			int maxKeyLength = hthandle->Meta.MaxKeyLength;
			int maxPayloadLength = hthandle->Meta.MaxPayloadLength;

			int hash = HashBytes(oldelement->key, oldelement->keylength) % hthandle->Meta.Capacity;

			for (int ii = hash; ii < hthandle->Meta.Capacity + hash; ii++)
			{
				int i = ii % hthandle->Meta.Capacity;

				LPVOID maxLenKey = malloc(maxKeyLength);
				memset(maxLenKey, 0, maxKeyLength);
				memcpy(maxLenKey, oldelement->key, oldelement->keylength);

				LPVOID nKey = hthandle->keyAddr(i);

				if (0 == memcmp(nKey, maxLenKey, maxKeyLength))
				{
					LPVOID oldPayload = hthandle->payloadAddr(i);
					memset(oldPayload, 0, maxPayloadLength);
					memcpy(oldPayload, newpayload, newpayloadlength);

					free(maxLenKey);

					return TRUE;
				}
				free(maxLenKey);
			}
		}
		catch (const std::exception&)
		{
			GetLastError((HT::HTHANDLE*)hthandle);
			return false;
		}
	}

	char* GetLastError(HTHANDLE* ht)
	{
		string message = string("Error in work with file: ").append(ht->FileName);
		return (char*)message.c_str();
	}

	void print(const Element* element)
	{
		std::cout << *(int*)element->key << "\n"
			<< element->keylength << "\n"
			<< *(int*)element->payload << "\n"
			<< element->payloadlength << "\n";
	}
}