using Steganography.Logic;

var pa = new PythonAdapter();
//Console.WriteLine(pa.Encrypt(@"C:\Users\yegor\Desktop\photo-1531804055935-76f44d7c3621.jpg", "Hello World!", "out1.png"));
Console.WriteLine(pa.Decrypt(@"D:\Учеба\ЗИиНИС\Курсовой проект\Steganography\TestProject\bin\Debug\net6.0\out.png", "(928, 470)\n(839, 192)\n(437, 1286)\n(980, 380)\n(22, 982)\n(182, 226)\n(416, 1361)\n(463, 151)\n(924, 1165)\n(652, 86)\n(876, 231)\n(512, 1242)"));