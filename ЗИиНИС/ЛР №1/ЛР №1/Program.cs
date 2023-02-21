public static class lab1
{
    public static void Main()
    {
        Console.WriteLine("GCD(4, 20): " + ЛР__1.Math.GCD(4, 20));
        Console.WriteLine("GCD(256, 512, 1024): " + ЛР__1.Math.GCD(ЛР__1.Math.GCD(256, 512), 1024));

        Console.WriteLine("\nAre numbers simple?");

        var inputList = new List<int>();
        var n = 553;
        //for (var i = 2; i <= n; i++)
        //{
        //    inputList.Add(i);
        //}
        //foreach (var pair in ЛР__1.Math.IsSimpleForList(inputList))
        //{
        //    if (pair.Value)
        //        Console.WriteLine(pair.Key + ": " + pair.Value);
        //}

        Console.WriteLine("==========================");
        inputList = new List<int>();
        var m = 521;
        for (var i = m; i <= n; i++)
        {
            inputList.Add(i);
        }
        foreach (var pair in ЛР__1.Math.IsSimpleForList(inputList))
        {
            if (pair.Value)
                Console.WriteLine(pair.Key + ": " + pair.Value);
        }
    }

}