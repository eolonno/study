using BenchmarkDotNet.Running;

namespace lab2;

public static class Program
{


    public static void Main()
    {
        //var summary = BenchmarkRunner.Run<Bench>();

        var key = "Аникеенко";
        var text = "Привет, мир!";

        Console.WriteLine("\nШифр Цезаря:");

        Console.WriteLine(Cesar.Encrypt(key, text));
        Console.WriteLine(Cesar.Decrypt(key, Cesar.Encrypt(key, text)));

        Console.WriteLine("\nШифр Виженера:");
        Console.WriteLine(Vigenere.Encrypt(key, text));
        Console.WriteLine(Vigenere.Decrypt(key, Vigenere.Encrypt(key, text)));


        //Bench.PrintDictionaries();
    }


}