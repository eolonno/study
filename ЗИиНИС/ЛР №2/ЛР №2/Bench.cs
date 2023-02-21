using System.Text;
using BenchmarkDotNet.Attributes;

namespace lab2;

public class Bench
{
    private static string key = "Аникеенко";
    private static string text
    {
        get
        {
            var pathToText = @"D:\Учеба\ЗИиНИС\ЛР №2\Pelevin Numbers.txt";
            var txt = new StringBuilder();
            using (var sr = new StreamReader(pathToText))
            {
                txt.Append(sr.ReadToEnd());
            }

            return txt.ToString();
        }
    }

    private static string encryptedCesar => Cesar.Encrypt(key, text);
    private static string encryptedVigenere => Vigenere.Encrypt(key, text);

    public static void PrintKey()
    {
        Console.WriteLine($"Key: {key}");
    }

    [Benchmark]
    public string CesarEncrypt() => Cesar.Encrypt(key, text);

    [Benchmark]
    public string CesarDecrypt() => Cesar.Decrypt(key, encryptedCesar);

    [Benchmark]
    public string VigenereEncrypt() => Vigenere.Encrypt(key, text);

    [Benchmark]
    public string VigenereDecrypt() => Vigenere.Decrypt(key, encryptedVigenere);

    public static void PrintDictionary(string txt)
    {
        var dictionary = new Dictionary<char, int>();

        foreach (var ch in txt)
        {
            if (dictionary.ContainsKey(ch))
                dictionary[ch]++;
            else
            {
                dictionary.Add(ch, 1);
            }
        }

        foreach (var pair in dictionary)
        {
            Console.WriteLine(pair.Key + "," + pair.Value);
        }
    }

    public static void PrintDictionaries()
    {
        Console.WriteLine("-------------------------------\nVigenere Encrypt");
        PrintDictionary(Vigenere.Encrypt(key, text));
        Console.WriteLine("-------------------------------\nVigenere Decrypt");
        PrintDictionary(Vigenere.Decrypt(key, encryptedVigenere));
        Console.WriteLine("-------------------------------\nCesar Encrypt");
        PrintDictionary(Cesar.Encrypt(key, text));
        Console.WriteLine("-------------------------------\nCesar Decrypt");
        PrintDictionary(Cesar.Decrypt(key, encryptedVigenere));
    }
}