#define _CRT_SECURE_NO_WARNINGS
#include <iostream>
#include <string>
#include <Windows.h>
#include <fstream>
#include <clocale>
using namespace std;

BOOL printFileInfo(LPWSTR FileName);
BOOL printFileTxt(LPWSTR FileName);
BOOL delRowFileTxt(LPWSTR FileName, DWORD row);
BOOL insRowFileTxt(LPWSTR FileName, LPWSTR str, DWORD row);
BOOL printWatchPowFileTxt(LPWSTR FileName, DWORD mlsec);

using namespace std;

int main()
{
	setlocale(LC_ALL, "Russian");
	SetConsoleCP(1251);
	SetConsoleOutputCP(1251);

	LPWSTR ptr;

	char text[] = "D:\\Ó÷åáà\\ÑÏ\\ËÐ ¹1\\lab1.txt";
	wchar_t wtext[sizeof(text) / sizeof(text[0])];
	mbstowcs(wtext, text, strlen(text) + 1);
	ptr = wtext;

	printWatchPowFileTxt(ptr, 20000);
}

BY_HANDLE_FILE_INFORMATION fileinfo;

BOOL printFileInfo(LPWSTR FileName) {
	try
	{
		ZeroMemory(&fileinfo, sizeof(BY_HANDLE_FILE_INFORMATION));

		HANDLE hf = CreateFile(
			FileName,
			NULL,
			NULL,
			NULL,
			OPEN_EXISTING,
			FILE_ATTRIBUTE_NORMAL,
			NULL
		);

		if (hf != INVALID_HANDLE_VALUE)
		{
			if (GetFileInformationByHandle(hf, &fileinfo))
			{
				FILETIME fc;
				FILETIME fa;
				FILETIME fw;

				GetFileTime(hf, &fc, &fa, &fw);
				SYSTEMTIME cm;
				SYSTEMTIME wm;

				FileTimeToSystemTime(&fc, &cm);
				FileTimeToSystemTime(&fw, &wm);

				string fileType;
				wstring ws(FileName);
				string myVarS = string(ws.begin(), ws.end());

				switch (GetFileType(hf))
				{
				case FILE_TYPE_CHAR:
				{
					fileType = "The specified file is a character file, usually an LPT device or console.";
					break;
				}
				case FILE_TYPE_DISK:
				{
					fileType = "The specified file is a disk file.";
					break;
				}
				case FILE_TYPE_PIPE:
				{
					fileType = "The specified file is a socket, named pipe, or anonymous pipe.";
					break;
				}
				case FILE_TYPE_REMOTE:
				{
					fileType = "Not used.";
					break;
				}
				case FILE_TYPE_UNKNOWN:
				{
					fileType = "Either the type of the specified file is unknown, or an error has occurred.";
					break;
				}
				default:
					fileType = "Uknown file type";
					break;
				}

				cout << "File name: " << myVarS.substr(myVarS.find_last_of('/') + 1) << endl
					<< "File type: " << fileType << endl
					<< "File type: " << myVarS.substr(myVarS.find_last_of('.') + 1) << endl
					<< "File size: " << fileinfo.nFileSizeLow << endl
					<< "Date and time created file: " << cm.wHour + 3 << ":" << cm.wMinute
					<< " " << cm.wDay << "/" << cm.wMonth << "/" << cm.wYear << endl
					<< "Date and time changed file: " << wm.wHour + 3 << ":" << wm.wMinute
					<< " " << wm.wDay << "/" << wm.wMonth << "/" << wm.wYear << endl;
			}
			CloseHandle(hf);
		}
		return true;
	}
	catch (const std::exception&)
	{
		return false;
	}
}

BOOL printFileTxt(LPWSTR FileName) {
	try
	{
		HANDLE hf = CreateFile(
			FileName,
			GENERIC_READ,
			NULL,
			NULL,
			OPEN_EXISTING,
			FILE_ATTRIBUTE_NORMAL,
			NULL
		);

		if (hf != INVALID_HANDLE_VALUE)
		{
			DWORD n = NULL;
			char read[1024];
			ZeroMemory(read, sizeof(read));

			BOOL successfulRead = ReadFile(
				hf,
				&read,
				sizeof(read),
				&n,
				NULL
			);

			if (successfulRead) {
				cout << read << endl;
			}
		}
		CloseHandle(hf);
		return true;
	}
	catch (const std::exception&)
	{
		return false;
	}
}

BOOL delRowFileTxt(LPWSTR FileName, DWORD row) {
	try
	{
		HANDLE hf = CreateFile(
			FileName,
			GENERIC_READ | GENERIC_WRITE,
			NULL,
			NULL,
			OPEN_EXISTING,
			FILE_ATTRIBUTE_NORMAL,
			NULL
		);

		if (hf != INVALID_HANDLE_VALUE)
		{
			DWORD n = NULL;
			char read[1024];
			ZeroMemory(read, sizeof(read));

			BOOL successfulRead = ReadFile(
				hf,
				&read,
				sizeof(read),
				&n,
				NULL
			);

			if (successfulRead)
			{
				string result;
				int countN = 0;
				bool find = false;

				for (size_t i = 0; i < sizeof(read) / sizeof(char); i++)
				{
					if (read[i] == '\0' && read[i + 1] == '\0')
					{
						break;
					}

					if (countN == row)
					{
						if (read[i] == '\n')
						{
							find = false;
							countN++;
							continue;
						}
						else
						{
							find = true;
						}
					}

					if (read[i] == '\n' && !find)
					{
						result += read[i];
						countN++;
					}

					if (read[i] != '\n' && !find)
					{
						result += read[i];
					}
				}

				CloseHandle(hf);

				hf = CreateFile(
					FileName,
					GENERIC_WRITE,
					NULL,
					NULL,
					TRUNCATE_EXISTING,
					FILE_ATTRIBUTE_NORMAL,
					NULL
				);

				BOOL successfulWrite = WriteFile(
					hf,
					result.c_str(),
					result.length(),
					&n,
					NULL
				);
			}
		}
		CloseHandle(hf);
		return true;
	}
	catch (const std::exception&)
	{
		return false;
	}
}

BOOL insRowFileTxt(LPWSTR FileName, LPWSTR str, DWORD row) {
	try
	{
		HANDLE hf = CreateFile(
			FileName,
			GENERIC_READ | GENERIC_WRITE,
			NULL,
			NULL,
			OPEN_EXISTING,
			FILE_ATTRIBUTE_NORMAL,
			NULL
		);

		if (hf != INVALID_HANDLE_VALUE)
		{
			DWORD n = NULL;
			char read[1024];
			ZeroMemory(read, sizeof(read));

			BOOL successfulRead = ReadFile(
				hf,
				&read,
				sizeof(read),
				&n,
				NULL
			);

			if (successfulRead)
			{
				int countLines = 0;
				for (size_t i = 0; i < sizeof(read) / sizeof(char); i++)
				{
					if (read[i] == '\n')
					{
						countLines++;
					}

					if (read[i] == '\0' && read[i + 1] == '\0')
					{
						break;
					}
				}

				int newRow = ((int)row + countLines) % countLines;
				newRow += (int)row < 0 ? 2 : 0;

				string result;
				int countN = 0;
				bool find = false;

				for (size_t i = 0; i < sizeof(read) / sizeof(char); i++)
				{
					if (countN == newRow)
					{
						wstring ws(str);
						string myVarS = string(ws.begin(), ws.end());
						result += myVarS + "\n";
						countN++;
						find = true;
					}

					if (read[i] == '\0' && read[i + 1] == '\0')
					{
						break;
					}

					if (read[i] == '\n')
					{
						result += read[i];
						countN++;
					}

					if (read[i] != '\n')
					{
						result += read[i];
					}
				}

				if (!find)
				{
					wstring ws(str);
					string myVarS = string(ws.begin(), ws.end());
					result += "\n" + myVarS;
				}

				cout << result;

				CloseHandle(hf);

				hf = CreateFile(
					FileName,
					GENERIC_WRITE,
					NULL,
					NULL,
					TRUNCATE_EXISTING,
					FILE_ATTRIBUTE_NORMAL,
					NULL
				);

				BOOL successfulWrite = WriteFile(
					hf,
					result.c_str(),
					result.length(),
					&n,
					NULL
				);

				cout << endl;
			}
		}
		CloseHandle(hf);
		return true;
	}
	catch (const std::exception&)
	{
		return false;
	}
}

BOOL printWatchPowFileTxt(LPWSTR FileName, DWORD mlsec) {
	try
	{
		HANDLE hFile = CreateFile2(FileName, GENERIC_READ, 0, OPEN_EXISTING, NULL);
		if (hFile == INVALID_HANDLE_VALUE)
			return false;

		char fileTxt[1024];
		ZeroMemory(fileTxt, sizeof(fileTxt));
		DWORD readBytes;
		if (!ReadFile(hFile, fileTxt, 1024, &readBytes, NULL))
		{
			CloseHandle(hFile);
			return false;
		}

		CloseHandle(hFile);


		int numRows = 1;
		for (size_t i = 0; i < readBytes; i++)
			if (fileTxt[i] == '\n')
				numRows++;

		cout << "Amount of rows before watch: " << numRows << "\nStarting watching file\n";

		wstring ws(FileName);
		ws = ws.substr(0, ws.find_last_of('\\'));

		HANDLE hFileChange = FindFirstChangeNotification(
			ws.c_str(),
			false,
			FILE_NOTIFY_CHANGE_LAST_WRITE);

		if (hFileChange == INVALID_HANDLE_VALUE)
			return false;

		bool succeded = true, end_cycle = false;
		while (true)
		{
			switch (WaitForSingleObject(hFileChange, mlsec))
			{
			case WAIT_OBJECT_0:
			{
				cout << "File changed. Amount of rows after change: ";

				hFile = INVALID_HANDLE_VALUE;
				while (hFile == INVALID_HANDLE_VALUE)
					hFile = CreateFile2(FileName, GENERIC_READ, 0, OPEN_EXISTING, NULL);

				char fileTxtNew[1024];
				ZeroMemory(fileTxtNew, sizeof(fileTxtNew));

				if (!ReadFile(hFile, fileTxtNew, 1024, &readBytes, NULL))
				{
					CloseHandle(hFile);
					return false;
				}
				CloseHandle(hFile);

				numRows = 1;
				for (size_t i = 0; i < readBytes; i++)
					if (fileTxtNew[i] == '\n')
						numRows++;
				cout << numRows << endl;
				break;
			}
			case WAIT_TIMEOUT:
				cout << "No changes found\n";
				end_cycle = true;
				break;
			default:
				succeded = false;
				end_cycle = true;
				break;
			}
			if (end_cycle)
				break;
			FindNextChangeNotification(hFileChange);
		}
		FindCloseChangeNotification(hFileChange);

		return true;
	}
	catch (const std::exception& e)
	{
		cout << e.what() << endl;
		return false;
	}
}