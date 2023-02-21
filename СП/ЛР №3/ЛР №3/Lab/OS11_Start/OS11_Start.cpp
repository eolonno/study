#include <csignal>
#include <iostream>
#include <Windows.h>
#include <cstdlib>
#include "HashTable.h"
#include <string>
#include <thread>

using namespace std;

string key = "my_key";
string value = "my_value";
HT::HTHANDLE* ht = NULL;

void PeriodicSnap()
{
	while (true)
	{
		if (HT::Snap(ht)) {
			printf("\nSuccessful snap");
		}
		else {
			printf("\nFail snap");
		}
		//Sleep(ht->SecSnapshotInterval);
		Sleep(3000);
	}
}

void StartHT(LPCSTR FileName) {
	//path of mapping file
	char cwd[MAX_PATH];
	GetModuleFileNameA(NULL, cwd, MAX_PATH);
	string path(cwd);
	int pos = path.find_last_of("/") + 1;
	string filePath = path.substr(0, pos) + FileName;
	char* filePathCost = (char*)filePath.c_str();

	ht = HT::Open(filePathCost);

	if (ht != NULL) {
		printf("\nHT-Storage Created filename=%s, snapshotinterval=%d, capacity = %d, maxkeylength = %d, maxdatalength = %d",
			filePathCost, ht->SecSnapshotInterval, ht->Capacity, ht->MaxKeyLength, ht->MaxPayloadLength);
		wprintf(L"\nFilemap name: %s", ht->fileMapName);
	}
	else {
		printf("\nSome error fail@");
	}

	//thread periodicSnap(PeriodicSnap);
	//periodicSnap.join();

	if (HT::Snap(ht)) {
		printf("\nSuccessful snap");
	}
	else {
		printf("\nFail snap");
	}

	HT::Close(ht);
}

int main(int argc, char* argv[])
{
	setlocale(LC_ALL, "ru");
	int capacity = 20, keyLen = 20, valLen = 64, snapTime = 5;
	if (argc != 2) {
		printf("\nDefault parameters are used", argc);
		argv[1] = (char*)"D:\\Ó÷åáà\\ÑÏ\\ËÐ ¹3\\ËÐ ¹3\\Lab\\HT\\file.txt";
	}
	StartHT(argv[1]);
	return 0;
}