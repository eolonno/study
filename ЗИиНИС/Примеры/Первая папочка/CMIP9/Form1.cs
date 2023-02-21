using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Asymethric
{
    public partial class Form1 : Form
    {
        private string input = "";
        private string output = "";
        Encoding encoding = Encoding.UTF8;
        KnapsackEncrypt knapsack = new KnapsackEncrypt(8);


        public Form1()
        {
            InitializeComponent();
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }

        private void button1_Click(object sender, EventArgs e)
        {
            byte[] b = { 130 };
            Encoding enc8 = Encoding.UTF8;
            Console.WriteLine(enc8.GetString(b));
            Console.WriteLine(Convert.ToString(b[0], 2));

        }

        private void label1_Click(object sender, EventArgs e)
        {

        }

        private void textBox1_TextChanged(object sender, EventArgs e)
        {
            input = textBox1.Text;
        }

        private void textBox2_TextChanged(object sender, EventArgs e)
        {

        }

        private void button1_Click_1(object sender, EventArgs e)
        {
            textBox2.Text = "";
            byte[] bytes = Encoding.UTF8.GetBytes(input);
            int[] result = knapsack.encrypt(bytes);
            for (int i = 0; i < result.Length; i++)
            {
                textBox2.Text += result[i] + ", ";
            }

        }

        private void button2_Click(object sender, EventArgs e)
        {

            string[] separator = { ", " };
            string[] stringNumbers = input.Split(separator, StringSplitOptions.RemoveEmptyEntries);
            int[] numbers = new int[stringNumbers.Length];
            try
            {
                for (int i = 0; i < stringNumbers.Length; i++)
                {
                    numbers[i] = Convert.ToInt32(stringNumbers[i]);
                }
            }
            catch (Exception ex)
            {
                textBox2.Text = "Неверный фомат ввода. Используйте int, int, int, ";
            }
            byte[] bytes = knapsack.decrypt(numbers);
            textBox2.Text = encoding.GetString(bytes);

        }
    }
}
