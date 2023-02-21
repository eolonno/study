namespace ЛР__1;

public static class Math
{
    private static bool IsSimple(int N)
    {
        for (var i = 2; i <= (int)(N / 2); i++)
        {
            if (N % i == 0)
                return false;
        }
        return true;
    }

    public static int GCD(int a, int b)
    {
        while (b != 0)
        {
            var temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static Dictionary<int, bool> IsSimpleForList(List<int> inputList)
    {
        var outputDictionary = new Dictionary<int, bool>();
        foreach (var number in inputList)
        {
            outputDictionary.Add(number, IsSimple(number));
        }

        return outputDictionary;
    }
}