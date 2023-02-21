using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace PIS_Lab_5_END
{
    public partial class Task4 : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            String x = "";
            foreach (String s in Request.QueryString)
            {
                x += " " + s + ":" + Request[s];
            }
            this.Label1.Text += "<br/>" + x + " " + DateTime.Now.ToString();
        }

    }
}