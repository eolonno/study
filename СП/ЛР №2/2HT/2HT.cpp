#include <iomanip> 
#include <iostream>
#include <string>
#include <tchar.h>
#include <Windows.h>
#include "HT.h"

int main()
{

	HT::HTHANDLE* ht = HT::Create(5, 5, 16, 16, L"D:/Учеба/СП/ЛР №2/HT.ht");
	HT::HTHANDLE* ht2 = HT::Create(5, 5, 16, 16, L"D:/Учеба/СП/ЛР №2/HT2.ht");


	if (ht != nullptr)
		std::cout << "Created\n";

	const int key = 12;
	const int pload = 1002;
	HT::Element* el = new HT::Element(&key, sizeof(key), &pload, sizeof(pload));
	if (HT::Insert(ht, el))
		std::cout << "Inserted\n";
	if (HT::Insert(ht2, el))
		std::cout << "Inserted\n";

	const int key2 = 13;
	TCHAR pload2[] = _T("h1e"); //перевод строки в Юникод
	HT::Element* el3 = new HT::Element(&key2, sizeof(key2), &pload2, sizeof(pload2));
	if (HT::Insert(ht, el3))
		std::cout << "Unicode symbols inserted\n";
	if (HT::Insert(ht2, el3))
		std::cout << "Unicode symbols inserted\n";

	if (HT::Snap(ht))
		std::cout << "Snap!\n";
	if (HT::Snap(ht2))
		std::cout << "Snap!\n";

	const int pload3 = 2003;
	if (HT::Update(ht, el, &pload3, sizeof(pload3)))
		std::cout << "Updated\n";
	if (HT::Update(ht2, el, &pload3, sizeof(pload3)))
		std::cout << "Updated\n";

	HT::Element* hte = HT::Get(ht, el);
	HT::print(hte);

	if (HT::Delete(ht, el))
		std::cout << "Deleted\n";

	if (HT::Close(ht))
		std::cout << "Closed\n";
	if (HT::Close(ht2))
		std::cout << "Closed\n";

	std::cout << "\a\a\a\a\a\a\a\aThe end!";

}
