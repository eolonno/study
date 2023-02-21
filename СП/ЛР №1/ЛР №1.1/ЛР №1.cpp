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

	char text[] = "D:\\Учеба\\СП\\ЛР №1\\lab1.txt";
	wchar_t wtext[sizeof(text) / sizeof(text[0])];
	mbstowcs(wtext, text, strlen(text) + 1);
	ptr = wtext;


	printFileInfo(ptr);
	cout << "\n\nprintFileTxt: \n";

	printFileTxt(ptr);
	cout << endl;

	/*delRowFileTxt(ptr, 1);
	delRowFileTxt(ptr, 3);
	delRowFileTxt(ptr, 8);
	delRowFileTxt(ptr, 10);
	printFileTxt(ptr);*/

	//LPWSTR name1;

	//char text1[] = "new string";
	//wchar_t wtext1[sizeof(text1) / sizeof(text1[0])];
	//mbstowcs(wtext1, text1, strlen(text1) + 1);
	//name1 = wtext1;


	//LPWSTR name2;
	//{
	//	char text2[] = "another one row";
	//	wchar_t wtext2[sizeof(text2) / sizeof(text2[0])];
	//	mbstowcs(wtext2, text2, strlen(text2) + 1);
	//	name2 = wtext2;
	//}

	//insRowFileTxt(ptr, name1, 6);
	//insRowFileTxt(ptr, name2, -1);

	//printWatchPowFileTxt(ptr, 20000);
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