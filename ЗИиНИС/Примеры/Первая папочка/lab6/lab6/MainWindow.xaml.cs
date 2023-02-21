using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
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

namespace lab6
{
    /// <summary>
    /// Логика взаимодействия для MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        public MainWindow()
        {
            InitializeComponent();
        }

        char[] first_name = new char[] { 'u', 'l', 'a', 'd', 'z', 'i', 'm', 'i', 'r' };
        char[] last_name = new char[] { 'k', 'a', 'l', 'e', 's', 'n', 'i', 'k', 'o', 'v', 'i', 'c', 'h' };
        char[] patronymic = new char[] { 'a', 'l', 'e', 'x', 'a', 'n', 'd', 'r', 'a', 'v', 'i', 'c', 'h' };

        const int MATRIX_ROWS = 3;
        const int MATRIX_COLUMNS = 26;

        char[,] rotor = new char[MATRIX_ROWS, MATRIX_COLUMNS] {
            {'E', 'K', 'M', 'F', 'L', 'G', 'D', 'Q', 'V', 'Z', 'N', 'T', 'O', 'W', 'Y', 'H', 'X', 'U', 'S', 'P', 'A', 'I', 'B', 'R', 'C', 'J'},
            {'L', 'E', 'Y', 'J', 'V', 'C', 'N', 'I', 'X', 'W', 'P', 'B', 'Q', 'M', 'D', 'R', 'T', 'A', 'K', 'Z', 'G', 'F', 'U', 'H', 'O', 'S'},
            {'F', 'S', 'O', 'K', 'A', 'N', 'U', 'E', 'R', 'H', 'M', 'B', 'T', 'I', 'Y', 'C', 'W', 'L', 'Q', 'P', 'Z', 'X', 'V', 'G', 'J', 'D' }
        };

        Dictionary<char, char> reflector = new Dictionary<char, char>
        {
            { 'A','Y' }, { 'B', 'R' }, {'C','U' }, {'D','H' },
            {'E','Q' },{'F','S' }, {'G','L' },{'I','P' },
            { 'J','X' },{'K','N' }, {'M','O' },{'T','Z' },
            { 'V','W' }
        };

        int[] rotorShifts = new int[3] { 3, 1, 3 };

        private void encrypt_btn_Click(object sender, RoutedEventArgs e)
        {
            first_name_tb.Text = this.Enigma(first_name);
            last_name_tb.Text = this.Enigma(last_name);
            patronymic_tb.Text = this.Enigma(patronymic);
        }

        public void shiftRotor(int n)
        {
            string temp = "";
            int shCount = rotorShifts[n - 1];
            for (int i = 0; i < 26; i++)
            {
                temp += (i - shCount < 0) ?
                    rotor[n, 26 + (i - shCount)] : rotor[n, i - shCount];
            }
            for (int i = 0; i < 26; i++)
            {
                rotor[n, i] = temp[i];
            }
        }

        public string Enigma(char[] key)
        {
            char[] keySH = new char[key.Length];
            for (int i = 0; i < key.Length; i++)
            {
                keySH[i] = key[i];
            }

            

            for (int k = 0; k < key.Length; k++)
            {
                for (int n = 3; n > 0; n--)
                {
                    for (int i = 0; i < 26; i++)
                    {
                        if (keySH[k] == rotor[0, i])
                        {
                            keySH[k] = rotor[n, i];
                            break;
                        }

                    }
                }

                foreach (KeyValuePair<char, char> entry in reflector)
                {
                    if (keySH[k] == entry.Value)
                    {
                        keySH[k] = entry.Key;
                    }
                    else if (keySH[k] == entry.Key)
                    {
                        keySH[k] = entry.Value;
                    }
                }

                for (int n = 1; n < 4; n++)
                {
                    for (int i = 0; i < 26; i++)
                    {
                        if (keySH[k] == rotor[0, i])
                        {
                            keySH[k] = rotor[n, i];
                            break;
                        }

                    }
                }

                for (int i = 1; i < 4; i++)
                {
                    shiftRotor(i);
                }
            }

            string res = "";
            for (int i = 0; i < keySH.Length; i++)
                res += keySH[i];
            return res;
        }
    }
}
