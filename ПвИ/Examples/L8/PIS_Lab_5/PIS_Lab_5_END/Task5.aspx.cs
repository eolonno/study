using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace PIS_Lab_5_END
{
    public partial class Task5 : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            Label1.Text += "<br/> " + DateTime.Now.ToString();
        }

        private static string GetDate(HttpContext context)
        {
            return "<br/> Banana " + DateTime.Now.ToString();
        }
    }
}