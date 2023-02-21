#include <iostream>
#include <Windows.h>

using namespace std;

int main()
{
	try
	{
		HMODULE hmdll = LoadLibrary(L"D:\\Учеба\\СП\\ЛР №3\\ЛР №3\\Dll1\\Debug\\Dll1.dll");
		if (!hmdll)
			throw "-- LoadLibrary failed\n";
		cout << "-- LoadLibrary succesfull\n";


		if (!FreeLibrary(hmdll))
			throw "-- FreeLibrary failed";
		cout << "-- FreeLibrary succesfull\n";
	}
	catch (const char* em)
	{
		cout << "-- Error: " << em << "\n";
	}
}
