using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace WindowsFormsApp1
{
    public partial class Form1 : Form
    {
        ServiceReference1.WebService1SoapClient client;
        public Form1()
        {
            client = new ServiceReference1.WebService1SoapClient();
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            label1.Text = this.client.Sum(Int32.Parse(textBox1.Text), Int32.Parse(textBox2.Text)).ToString();
        }

        private void button2_Click(object sender, EventArgs e)
        {
            label1.Text = this.client.Sub(Int32.Parse(textBox1.Text), Int32.Parse(textBox2.Text)).ToString();
        }

        private void button3_Click(object sender, EventArgs e)
        {
            label1.Text = this.client.Mul(Int32.Parse(textBox1.Text), Int32.Parse(textBox2.Text)).ToString();
        }

        private void button5_Click(object sender, EventArgs e)
        {
            this.client.Add(textBox3.Text);
        }

        private void button4_Click(object sender, EventArgs e)
        {
            label2.Text = this.client.Get();
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }
    }
}
