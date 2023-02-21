using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Linq;
using System.Runtime.Remoting.Metadata.W3cXsd2001;
using System.Text;
using System.Threading.Tasks;

namespace ConsoleApp2
{
    class Program
    {
        static void Main(string[] args)
        {
            Stopwatch sWatch = new Stopwatch();
            for (; ; )
            {
                Console.WriteLine("Выберите операцию");
                Console.WriteLine("1. RSA");
                Console.WriteLine("2 Эль-гамаль");
                int key = Convert.ToInt32(Console.ReadLine());
                switch (key)
                {
                    case 1:
                        Console.WriteLine("Введите p");
                        long ps = Convert.ToInt32(Console.ReadLine());
                        Console.WriteLine("Введите n");
                        long n = Convert.ToInt32(Console.ReadLine());
                        sWatch.Start();
                        RSA rsa = new RSA();
                        rsa.Encrypt(ps, n);
                        rsa.Decrypt();
                        sWatch.Stop();
                        Console.WriteLine("Время выполнения");
                        Console.WriteLine(sWatch.ElapsedMilliseconds.ToString() + "мс");
                        break;
                    case 2:
                        sWatch.Start();
                        var strIn = "Дубатовка Яна Сергеевна";
                        var p = Numbers.GetNextPrimeAfter(1);
                        var g = Numbers.GetPRoot(p);
                        var x = Numbers.Rand(1, p - 1);
                        ElGamal elGamal = new ElGamal();
                        elGamal.Crypt(p, g, x, strIn);                       
                        elGamal.Decrypt(p, x);
                        sWatch.Stop();
                        Console.WriteLine("Время выполнения");
                        Console.WriteLine(sWatch.ElapsedMilliseconds.ToString() + "мс");
                        break;
                    default:
                        Console.WriteLine("Введите корректные данные");
                        break;
                }
            }
        }
    }
}
