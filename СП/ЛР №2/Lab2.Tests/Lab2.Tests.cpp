#include "pch.h"
#include "CppUnitTest.h"
#include "HT.h"
#include <tchar.h>

using namespace Microsoft::VisualStudio::CppUnitTestFramework;

namespace Lab2Tests
{
	TEST_CLASS(Lab2Tests)
	{
	public:
		HT::HTHANDLE* ht = HT::Create(5, 5, 16, 16, L"D:/Учеба/СП/ЛР №2/HT.ht");

		TEST_METHOD(CreateHt)
		{
			Assert::IsTrue(ht);
		}

		TEST_METHOD(InsertUnicodeElement)
		{
			const int key3 = 13;
			TCHAR pload3[] = _T("h1e"); //перевод строки в Юникод
			HT::Element* el3 = new HT::Element(&key3, sizeof(key3), &pload3, sizeof(pload3));
			Assert::IsTrue(HT::Insert(ht, el3));
		}

		TEST_METHOD(InsertIntElement)
		{
			const int key = 12;
			const int pload = 1002;
			HT::Element* el = new HT::Element(&key, sizeof(key), &pload, sizeof(pload));
			Assert::IsTrue(HT::Insert(ht, el));
		}

		TEST_METHOD(Snap)
		{
			Assert::IsTrue(HT::Snap(ht));
		}

		TEST_METHOD(UpdateElement)
		{
			const int key = 100;
			const int pload = 8500;
			HT::Element* el = new HT::Element(&key, sizeof(key), &pload, sizeof(pload));
			HT::Insert(ht, el);
			const int pload2 = 2003;
			Assert::IsTrue(HT::Update(ht, el, &pload2, sizeof(pload2)));
		}

		TEST_METHOD(GetElement)
		{
			const int key = 8;
			const int pload = 2000;
			HT::Element* el = new HT::Element(&key, sizeof(key), &pload, sizeof(pload));
			HT::Insert(ht, el);
			HT::Element* hte = HT::Get(ht, el);
			Assert::IsNotNull(hte);
		}

		TEST_METHOD(DeleteElement)
		{
			const int key = 84;
			const int pload = 4070;
			HT::Element* el = new HT::Element(&key, sizeof(key), &pload, sizeof(pload));
			HT::Insert(ht, el);
			Assert::IsTrue(HT::Delete(ht, el));
		}

		TEST_METHOD(CloseHt)
		{
			HT::HTHANDLE* htc = HT::Create(5, 5, 16, 16, L"D:/Учеба/СП/ЛР №2/HTc.ht");
			Assert::IsTrue(HT::Close(htc));
		}
	};
}
