using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class BBB : System.Web.UI.Page
    {
        protected void Page_Load(object sender, EventArgs e)
        {
            BirthDay.Type = ValidationDataType.Date;
            BirthDay.MinimumValue = DateTime.MinValue.ToShortDateString();
            BirthDay.MaximumValue = DateTime.MaxValue.ToShortDateString();
        }

        protected void OnServerValidate(object source, ServerValidateEventArgs args)
        {
            var psw = Password.Text;
            if(psw.Length < 7)
            {
                args.IsValid = false;
                return;
            }

            for(var i=0; i<psw.Length; i++)
            {
                for(var j = i+1; j< psw.Length; j++)
                {
                    if (psw[i] == psw[j])
                    {
                        args.IsValid = false;
                        return;
                    }
                }
            }
            args.IsValid = true;
        }
    }
}