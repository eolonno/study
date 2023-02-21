using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using Microsoft.Win32;

namespace CMIP_4
{
    /// <summary>
    /// Логика взаимодействия для MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        string filePath = "";
        enum CryptType
        {
            Marsh, Mnozh
        };

        int curCryptType = (int)CryptType.Marsh;

        const string ALPHABET = "aäbcdefghijklmnoöpqrsßtuüvwxyz";
        int N = ALPHABET.Length;
        string key1 = "dubatovk";
        string key2 = "yanik";



        StringBuilder stringOrigin;
        StringBuilder stringCrypt = new StringBuilder();

        public MainWindow()
        {
            InitializeComponent();
        }

        private void RadioButton_Checked(object sender, RoutedEventArgs e)
        {
            RadioButton pressed = (RadioButton)sender;
            switch (pressed.Name)
            {
                case "Marsh":
                    {
                        curCryptType = (int)CryptType.Marsh;
                        break;
                    }
                case "Mnozh":
                    {
                        curCryptType = (int)CryptType.Mnozh;
                        break;
                    }
            }
        }

        private void btn_Click(object sender, RoutedEventArgs e)
        {
            switch (((Button)sender).Name)
            {
                case "openFileBtn":
                    {
                        OpenFileDialog openFileDialog = new OpenFileDialog();
                        openFileDialog.InitialDirectory = @"D:\3 course\КРИПТО\CMIP_4\CMIP_4_UI";
                        if (openFileDialog.ShowDialog() == true)
                        {
                            filePath = openFileDialog.FileName;
                            initFile(filePath);
                        }
                        break;
                    }
                case "cryptText":
                    {
                        encrypt();
                        break;
                    }
                case "decryptText":
                    {
                        decrypt();
                        break;
                    }
            }
        }

        private void initFile(string Path)
        {
            using (FileStream stream = new FileStream(Path, FileMode.Open))
            {

                TextRange doc = new TextRange(tbOriginText.Document.ContentStart, tbOriginText.Document.ContentEnd);
                doc.Load(stream, DataFormats.Text);

                string str = doc.Text.ToLower().Replace("\r", " ").Replace("\n", " ");
                str = Regex.Replace(str, @"\W+", " ");
                stringOrigin = new StringBuilder(str);
            }
        }

        private void encrypt()
        {
            TextRange inputText = new TextRange(tbOriginText.Document.ContentStart, tbOriginText.Document.ContentEnd);
            TextRange outputText = new TextRange(tbCryptText.Document.ContentStart, tbCryptText.Document.ContentEnd);
            string input = inputText.Text, output = "";
            outputText.Text = "";

            DateTime Start = new DateTime();
            DateTime Stoped = new DateTime();
            TimeSpan Elapsed = new TimeSpan();

            switch (curCryptType)
            {
                case (int)CryptType.Marsh:
                    {
                        Start = DateTime.Now;

                        int width = 6;
                        input = input.Trim();

                        if ((input.Length % width) != 0)
                            for (int k = 0; k < input.Length % width; k++)
                                input += "_";

                        int length = input.Length / width;

                        char[,] arr = new char[length, width];

                        int ind = 0;

                        for (int k = 0; k < length; k++)
                        {
                            for (int f = 0; f < width; f++)
                            {
                                arr[k, f] = input[ind];
                                ind++;
                            }
                        }


                        output += arr[length - 1, width - 1];
                        bool right = true;
                        bool diag = false;

                        int i = 0;
                        int j = 0;

                        while (j != width - 1 && i != length - 1)
                        {
                            if (right && !diag)
                            {
                                output += arr[i, j + 1];
                                j++;
                                if (i == 0)
                                {
                                    right = false;
                                    diag = true;
                                }
                                if (i == length - 1)
                                {
                                    right = true;
                                    diag = true;
                                }
                            }
                            else if (!right && diag)
                            {
                                output += arr[i + 1, j - 1];
                                j--;
                                i++;
                                if (j  == 0 || j == width - 1)
                                {
                                    right = false;
                                    diag = false;
                                }
                                if (i == length - 1)
                                {
                                    right = true;
                                    diag = false;
                                }
                            }
                            else if (!right && !diag)
                            {
                                output += arr[i + 1, j];
                                i++;
                                if (j == 0)
                                {
                                    right = true;
                                    diag = true;
                                }
                                if (j == width - 1)
                                {
                                    right = false;
                                    diag = true;
                                }
                            }
                            else if (right && diag)
                            {
                                output += arr[i - 1, j + 1];
                                i--;
                                j++;
                                if (i == 0 || i == length - 1)
                                {
                                    right = true;
                                    diag = false;
                                }
                                if (j == width - 1)
                                {
                                    right = false;
                                    diag = false;
                                }
                            }
                        }


                        outputText.Text = output;
                        Stoped = DateTime.Now;
                        break;
                    }

                case (int)CryptType.Mnozh:
                    {
                        Start = DateTime.Now;

                        string str = "";
                        input = input.Trim();

                        if (input.Length > (key1.Length * key2.Length))
                            for (int i = 0; i < key1.Length * key2.Length; i++)
                                str += input[i];
                        else if (input.Length < (key1.Length * key2.Length))
                        {
                            str = input;
                            for (int i = 0; i < key1.Length * key2.Length - input.Length; i++)
                                str += "_";
                        }
                        else str = input;

                        char[,] arr = new char[key1.Length, key2.Length];
                        int ind = 0;

                        for (int k = 0; k < key1.Length; k++)
                        {
                            for (int f = 0; f < key2.Length; f++)
                            {
                                arr[k, f] = str[ind];
                                ind++;
                            }
                        }

                        string key1Asc = String.Join("", key1.ToCharArray(0, key1.Length).OrderBy(c => c));
                        string key2Asc = String.Join("", key2.ToCharArray(0, key2.Length).OrderBy(c => c));

                        char symb = ' ';                      

                        for (int i = 0; i < key1.Length; i++)
                        {
                            for (int j = 0; j < key1.Length; j++)
                            {
                                if (key1Asc[i] == key1[j])
                                {
                                    for (int k = 0; k < key2.Length; k++)
                                    {
                                        symb = arr[i, k];
                                        arr[i, k] = arr[j, k];
                                        arr[j, k] = symb;
                                    }
                                }
                            }
                        }

                        for (int i = 0; i < key2.Length; i++)
                        {
                            for (int j = 0; j < key2.Length; j++)
                            {
                                if (key2Asc[i] == key2[j])
                                {
                                    for (int k = 0; k < key1.Length; k++)
                                    {
                                        symb = arr[k, i];
                                        arr[k, i] = arr[k, j];
                                        arr[k, j] = symb;
                                    }
                                }
                            }
                        }

                        for (int k = 0; k < key2.Length; k++)
                        {
                            for (int f = 0; f < key1.Length; f++)
                            {
                                output += arr[f, k];
                            }
                        }

                        outputText.Text = output;
                        Stoped = DateTime.Now;
                        break;
                    }
            }

            Elapsed = Stoped.Subtract(Start);
            countSymbolText_2.Text = Convert.ToString(Elapsed.TotalMilliseconds) + "мс";

            int countSymbol = inputText.Text.Length;
            countSymbolText_1.Text = countSymbol + " символов";
        }

        private void decrypt()
        {
            TextRange inputText = new TextRange(tbOriginText.Document.ContentStart, tbOriginText.Document.ContentEnd);
            TextRange outputText = new TextRange(tbCryptText.Document.ContentStart, tbCryptText.Document.ContentEnd);
            string input = inputText.Text, output = "";

            DateTime Start = new DateTime();
            DateTime Stoped = new DateTime();
            TimeSpan Elapsed = new TimeSpan();

            switch (curCryptType)
            {
                case (int)CryptType.Marsh:
                    {
                        outputText.Text = "";
                        Start = DateTime.Now;

                        int width = 6;
                        input = input.Trim();

                        int length = input.Length / width; 
                        char[,] arr = new char[length, width];

                        bool right = true;
                        bool diag = false;

                        int i = 0;
                        int j = 0;
                        int ind = 0;
                        arr[0, 0] = input[input.Length - 1];

                        while (j != width - 1 && i != length - 1)
                        {
                            if (right && !diag)
                            {
                                arr[i, j + 1] = input[ind];
                                j++;
                                if (i == 0)
                                {
                                    right = false;
                                    diag = true;
                                }
                                if (i == length - 1)
                                {
                                    right = true;
                                    diag = true;
                                }
                            }
                            else if (!right && diag)
                            {
                                arr[i + 1, j - 1] = input[ind];
                                j--;
                                i++;
                                if (j == 0 || j == width - 1)
                                {
                                    right = false;
                                    diag = false;
                                }
                                if (i == length - 1)
                                {
                                    right = true;
                                    diag = false;
                                }
                            }
                            else if (!right && !diag)
                            {
                                arr[i + 1, j] = input[ind];
                                i++;
                                if (j == 0)
                                {
                                    right = true;
                                    diag = true;
                                }
                                if (j == width - 1)
                                {
                                    right = false;
                                    diag = true;
                                }
                            }
                            else if (right && diag)
                            {
                                arr[i - 1, j + 1] = input[ind];
                                i--;
                                j++;
                                if (i == 0 || i == length - 1)
                                {
                                    right = true;
                                    diag = false;
                                }
                                if (j == width - 1)
                                {
                                    right = false;
                                    diag = false;
                                }
                            }
                        }

                        for (int k = 0; k < length; k++)
                        {
                            for (int f = 0; f < width; f++)
                            {
                                output += arr[k, f];
                            }
                        }

                        outputText.Text = output;
                        Stoped = DateTime.Now;
                        break;
                    }
                case (int)CryptType.Mnozh:
                    {
                        Start = DateTime.Now;

                        input = input.Trim();

                        char[,] arr = new char[key1.Length, key2.Length];
                        int ind = 0;

                        for (int k = 0; k < key2.Length; k++)
                        {
                            for (int f = 0; f < key1.Length; f++)
                            {
                                arr[f, k] = input[ind];
                                ind++;
                            }
                        }

                        string key1Asc = String.Join("", key1.ToCharArray(0, key1.Length).OrderBy(c => c));
                        string key2Asc = String.Join("", key2.ToCharArray(0, key2.Length).OrderBy(c => c));

                        char symb = ' ';

                        for (int i = 0; i < key1.Length; i++)
                        {
                            for (int j = 0; j < key1.Length; j++)
                            {
                                if (key1Asc[i] == key1[j])
                                {
                                    for (int k = 0; k < key2.Length; k++)
                                    {
                                        symb = arr[j, k];
                                        arr[j, k] = arr[i, k];
                                        arr[i, k] = symb;
                                    }
                                }
                            }
                        }

                        for (int i = 0; i < key2.Length; i++)

                        {
                            for (int j = 0; j < key2.Length; j++)
                            {
                                if (key2Asc[i] == key2[j])
                                {
                                    for (int k = 0; k < key1.Length; k++)
                                    {
                                        symb = arr[k, j];
                                        arr[k, j] = arr[k, i];
                                        arr[k, i] = symb;
                                    }
                                }
                            }
                        }

                        for (int k = 0; k < key1.Length; k++)
                        {
                            for (int f = 0; f < key2.Length; f++)
                            {
                                output += arr[k, f];
                            }
                        }


                        outputText.Text = output;
                        Stoped = DateTime.Now;
                        break;
                    }
            }
            Elapsed = Stoped.Subtract(Start);
            countSymbolText_2.Text = Convert.ToString(Elapsed.TotalMilliseconds)+"мс";

            int countSymbol = inputText.Text.Length;
            countSymbolText_1.Text = countSymbol + " символов";
        }
    }
}
