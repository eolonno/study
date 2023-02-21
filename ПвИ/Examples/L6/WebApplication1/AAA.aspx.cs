using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class AAA : System.Web.UI.Page
    {
        protected void Page_PreRender(object sender, EventArgs e)
        {
            DateValidator.MinimumValue = new DateTime(2011, 1, 1).ToShortDateString();
            DateValidator.MaximumValue = new DateTime(2011, 12, 31).ToShortDateString();
        }
        protected void Page_Load(object sender, EventArgs e)
        {
            if (DropDownList1.Items.Count == 0)
            {
                DropDownList1.Items.Add("");
                DropDownList1.Items.Add("1");
                DropDownList1.Items.Add("2");
                DropDownList1.Items.Add("3");
            }
        }

        protected void Button1_Click(object sender, EventArgs e)
        {
            System.Diagnostics.Debug.WriteLine("TEST");
        }

        protected void Unnamed_ServerValidate(object source, ServerValidateEventArgs args)
        {
            args.IsValid = Numb(TextBox7.Text);
        }

        private bool Numb(string s)
        {
            int n = Int32.Parse(s);
            if (n == 1) return false;
            if (n == 2) return true;
            for(int i=2; i <= Math.Ceiling(Math.Sqrt(n)); i++)
            {
                if (n % i == 0) return false;
            }
            return true;
        }
    }
}