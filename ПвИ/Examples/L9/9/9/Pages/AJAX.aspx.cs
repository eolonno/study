using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace _9.Pages
{
    public partial class AJAX : System.Web.UI.Page
    {
        protected void SetName( object sender, EventArgs e )
        {
            if (CheckBox1.Checked)
            {
                CheckBox1.Checked = false;
                RadioButton1.Checked = false;
                TextBox1.Text = "";
            }
            else
            {
                CheckBox1.Checked = true;
                RadioButton1.Checked = true;
                TextBox1.Text = "Default value";
            }
        }

        protected void GenerateError(object sender, EventArgs e)
        {
            throw new Exception("Fail");
        }

        protected void ScriptManager1_AsyncPostBackError( object sender, AsyncPostBackErrorEventArgs e )
        {
            ScriptManager1.AsyncPostBackErrorMessage = "Warning: Custom error activated";
        }

        protected void Event( object sender, EventArgs e )
        {
            SetName( null, null );
        }

        protected void TimerTick(object sender, EventArgs e)
        {
            TextBox2.Text = ((Timer)sender).ID;
        }

        System.Timers.Timer tmr = new System.Timers.Timer() { Interval = 12000 };

        protected void Pause(object sender, EventArgs e)
        {
            tmr.Start();
            tmr.Elapsed += Tick;
            while (tmr != null) { }
        }

        protected void Tick(object sender, EventArgs e)
        {
            tmr.Stop();
            tmr = null;
        }

        protected void Button5_Click(object sender, EventArgs e)
        {
            Label1.Text = "<br />" + DateTime.Now + "<br />";
        }

        protected void cmdRefreshTime_Click(object sender, EventArgs e)
        {
            System.Threading.Thread.Sleep(10000);
            Label8.Text = "Отмены не произошло =)";
        }
    }
}