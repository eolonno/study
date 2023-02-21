using System.Text;
using BenchmarkDotNet.Attributes;

namespace ЛР__3;

public class Bench
{
    public static string OnlyRus
    {
        get
        {
            using (var sr = new StreamReader("OnlyRusText.txt", Encoding.UTF8))
            {
                return sr.ReadToEnd();
            }
        }
    }

    public static string EncodedMultiple
    {
        get
        {
            using (var sr = new StreamReader("OnlyRusTextEncodedByMultiple.txt", Encoding.UTF8))
            {
                return sr.ReadToEnd();
            }
        }
    }

    public static string EncodedSpiral
    {
        get
        {
            using (var sr = new StreamReader("OnlyRusTextEncodedBySpiral.txt", Encoding.UTF8))
            {
                return sr.ReadToEnd();
            }
        }
    }

    [Benchmark]
    public string Spiral()
    {
        var message = OnlyRus;
        int n = (int)Math.Pow(message.Length, 0.5);
        char[,] arr = new char[n, n];
        int count = n;
        int value = -n;
        int sum = -1;
        int k = 0;

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                arr[i, j] = message[i * n + j];
            }
        }
        message = "";

        do
        {
            value = -1 * value / n;
            for (int i = 0; i < count; i++, k++)
            {
                sum += value;
                message += arr[sum / n, sum % n];
            }
            value *= n;
            count--;
            for (int i = 0; i < count; i++, k++)
            {
                sum += value;
                message += arr[sum / n, sum % n];
            }
        } while (count > 0);

        return message;
    }

    [Benchmark]
    public string BackSpiral()
    {
        var message = EncodedSpiral;
        int n = (int)Math.Pow(message.Length, 0.5);
        char[,] arr = new char[n, n];
        int count = n;
        int value = -n;
        int sum = -1;
        int k = 0;

        do
        {
            value = -1 * value / n;
            for (int i = 0; i < count; i++, k++)
            {
                sum += value;
                arr[sum / n, sum % n] = message[k];
            }
            value *= n;
            count--;
            for (int i = 0; i < count; i++, k++)
            {
                sum += value;
                arr[sum / n, sum % n] = message[k];
            }
        } while (count > 0);

        message = "";

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < n; j++)
            {
                message += arr[i, j];
            }
        }

        return message;
    }

    [Benchmark]
    public string MultiplePermutation()
    {
        var message = OnlyRus;
        List<char> name = "егор".ToCharArray().ToList();
        List<char> surname = "аникеенко".ToCharArray().ToList();

        List<char> sortedName = name.OrderBy(x => x).ToList();
        List<char> sortedSurname = surname.OrderBy(x => x).ToList();

        char[,] multiplePermutation = new char[name.Count, surname.Count];

        for (int i = 0; i < multiplePermutation.GetLength(0); i++)
        {
            for (int j = 0; j < multiplePermutation.GetLength(1); j++)
            {
                multiplePermutation[sortedName.IndexOf(name[i]),
                                    sortedSurname.IndexOf(surname[j])]
                                  = message[i * multiplePermutation.GetLength(1) + j];
            }
        }

        message = "";

        for (int i = 0; i < multiplePermutation.GetLength(0); i++)
        {
            for (int j = 0; j < multiplePermutation.GetLength(1); j++)
            {
                message += multiplePermutation[i, j];
            }
        }
        return message;
    }

    [Benchmark]
    public string BackMultiplePermutation()
    {
        var message = EncodedMultiple;
        List<char> name = "егор".ToCharArray().ToList();
        List<char> surname = "аникеенко".ToCharArray().ToList();

        List<char> sortedName = name.OrderBy(x => x).ToList();
        List<char> sortedSurname = surname.OrderBy(x => x).ToList();

        char[,] multiplePermutation = new char[name.Count, surname.Count];

        for (int i = 0; i < multiplePermutation.GetLength(0); i++)
        {
            for (int j = 0; j < multiplePermutation.GetLength(1); j++)
            {
                multiplePermutation[name.IndexOf(sortedName[i]),
                                    surname.IndexOf(sortedSurname[j])]
                                  = message[i * multiplePermutation.GetLength(1) + j];
            }
        }

        message = "";

        for (int i = 0; i < multiplePermutation.GetLength(0); i++)
        {
            for (int j = 0; j < multiplePermutation.GetLength(1); j++)
            {
                message += multiplePermutation[i, j];
            }
        }

        return message;
    }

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
                dictionary[ch]++;
            }
        }

        foreach (var pair in dictionary)
        {
            Console.WriteLine(pair.Key + "," + pair.Value);
        }
    }

    public static void PrintDictionaries()
    {
        Console.WriteLine("-------------------------------\nOnlyRus");
        PrintDictionary(OnlyRus);
        Console.WriteLine("-------------------------------\nEncoded Spiral");
        PrintDictionary(EncodedSpiral);
        Console.WriteLine("-------------------------------\nEncoded Multiple");
        PrintDictionary(EncodedMultiple);
    }
}