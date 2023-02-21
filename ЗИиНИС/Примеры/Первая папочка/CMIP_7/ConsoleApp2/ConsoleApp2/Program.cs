using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Runtime.Remoting.Metadata.W3cXsd2001;
using System.Security.Cryptography.X509Certificates;
using System.Text;
using System.Threading.Tasks;

namespace ConsoleApp2
{
    class Program
    {
        public static string keyEncode;
        public static string keyDecode;
        public static string s = "";
        public static void readFile(string name)
        {
            StreamReader sr = new StreamReader(name);
            while (!sr.EndOfStream)
            {
                s += sr.ReadLine();
            }
            sr.Close();
        }
        public static void writeFile(string name, string text)
        {
            StreamWriter swg = new StreamWriter(name);
            swg.WriteLine(text);
            swg.Close();
            Process.Start(name);
        }
        static void Main(string[] args)
        {
            DESAlgorithm des = new DESAlgorithm();
            Stopwatch sWatch = new Stopwatch();

            Console.WriteLine("Алгоритм DES");
            s = "";
            string key = "Безопасность";
            sWatch.Start();
            readFile("in.txt");
            s = des.StringToRightLength(s);
            des.CutStringIntoBlocks(s);
            key = des.CorrectKeyWord(key, s.Length / (2 * des.Blocks.Length));
            keyEncode = key;
            key = des.StringToBinaryFormat(key);

            for (int j = 0; j < des.quantityOfRounds; j++)
            {
                for (int i = 0; i < des.Blocks.Length; i++)
                    des.Blocks[i] = des.EncodeDES_One_Round(des.Blocks[i], key);

                key = des.KeyToNextRound(key);
            }
            key = des.KeyToPrevRound(key);
            keyDecode = des.StringFromBinaryToNormalFormat(key);
            string result = "";
            for (int i = 0; i < des.Blocks.Length; i++)
                result += des.Blocks[i];
            writeFile("out1.txt", des.StringFromBinaryToNormalFormat(result));
            s = "";
            key = des.StringToBinaryFormat(keyDecode);
            readFile("out1.txt");
            s = des.StringToBinaryFormat(s);

            des.CutBinaryStringIntoBlocks(s);

            for (int j = 0; j < des.quantityOfRounds; j++)
            {
                for (int i = 0; i < des.Blocks.Length; i++)
                    des.Blocks[i] = des.DecodeDES_One_Round(des.Blocks[i], key);

                key = des.KeyToPrevRound(key);
            }

            key = des.KeyToNextRound(key);

            string results = "";

            for (int i = 0; i < des.Blocks.Length; i++)
                results += des.Blocks[i];

            writeFile("out2.txt", des.StringFromBinaryToNormalFormat(results));

            sWatch.Stop();
            Console.WriteLine("Время выполнения");
            Console.WriteLine(sWatch.ElapsedMilliseconds.ToString() + "мс");

            Console.ReadLine();

        }
    }
}

