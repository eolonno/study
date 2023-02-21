using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Asymethric
{
    class KnapsackEncrypt
    {
        private int z;
        private int[] d;
        private int[] e;
        private int a;
        private int n;
        private int aInv;
        private Random rand = new Random();

        public KnapsackEncrypt(int _z)
        {
            z = _z;
            d = new int[z];
            e = new int[z];
            SuperSequence();
        }

        private void SuperSequence()
        {
            // сверхвозрастающая последовательность d
            int sum = 0;
            int di;
            for (int i = 0; i < z; i++)
            {
                do
                {
                    di = rand.Next(0,z) + sum;
                } while (di < sum);
                d[i] = ++di;
                sum += d[i];
            }

            a = rand.Next(0, sum);
            do
            {
                //значение n должно быть больше суммы всех чисел последовательности
                n = rand.Next(0, sum) + sum;
            } while (GCD(n, a) != 1); //должны быть взаимно простыми, т.е НОД (а, n) = 1

            aInv = modInverse(a, n);

            for (int i = 0; i < z; i++)
            {
                e[i] = (d[i] * a) % n; //получаем открытый ключ
            }
        }

        public int[] encrypt(byte[] data)
        {
            int[] result = new int[data.Length];
            string binaryCode;
            int sum;
            // разбиваем сообщение на блоки, по размерам равные числу элементов последовательности ключей (8)
            for (int i = 0; i < result.Length; i++)
            {
                binaryCode = Convert.ToString(data[i], 2);
                sum = 0;
                for(int j = binaryCode.Length; j<z; j++)
                {
                    binaryCode = "0" + binaryCode;
                }
                // 1 - элемент присутствует, 0 - нет
                // складывает те элементы из открытого ключа, где 1
                for (int j = 0; j < z; j++)
                {
                    if (binaryCode[j] == '1')
                    {
                        sum += e[j];
                    }
                }
                result[i] = sum;
            }
            return result;
        }

        public byte[] decrypt(int[] data)
        {
            string binaryCode ="";
            int sum;
            byte[] result = new byte[data.Length];
            for (int i = 0; i < result.Length; i++)
            {
                binaryCode = "";
                sum = (data[i] * aInv) % n;  // ищем вес первого элемента
                for (int j = z - 1; j >= 0; j--)
                {  // проходим сверхвозр посл-ть d в обратном порядке
                   // ищем какие элементы составляют вес, ставим 1 если входит
                    if (d[j] <= sum)
                    {
                        sum -= d[j];
                        binaryCode = "1" + binaryCode;
                    }
                    else
                    {
                        binaryCode = "0" + binaryCode;
                    }
                }
                result[i] = Convert.ToByte(binaryCode, 2);  // из 2 в 10
            }
            return result;
        }

        //НОД
        int GCD(int x, int y)
        {
            return y == 0 ? x : GCD(y, x % y);
        }

        static int modInverse(int a, int m)
        {
            a = a % m;
            for (int x = 1; x < m; x++)
                if ((a * x) % m == 1)
                    return x;
            return 1;
        }


    }
}
