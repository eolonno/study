using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;
using System.Web.UI.HtmlControls;

namespace WebApplication1
{
    public partial class HTML1 : System.Web.UI.Page
    {
        private HtmlTable t;

        protected void Page_Load(object sender, EventArgs e)
        {
            if (!Page.IsPostBack)
            {
                Select1.Items.Add("1");
                Select1.Items.Add("2");
                Select1.Items.Add("3");
            }


            if (this.t == null)
            {
                this.t = new HtmlTable(); ;

                this.t.Border = 1;
                this.t.CellPadding = 3;
                this.t.CellSpacing = 3;
                this.t.Align = "center";
                this.t.BorderColor = "blue";
                HtmlTableRow r;
                HtmlTableCell c;
                r = new HtmlTableRow();
                c = new HtmlTableCell(); c.InnerHtml = "Html Control"; r.Cells.Add(c);
                c = new HtmlTableCell(); c.InnerHtml = "onserverclic"; r.Cells.Add(c);
                c = new HtmlTableCell(); c.InnerHtml = "onserverchange"; r.Cells.Add(c);
                this.t.Rows.Add(r);
                r = new HtmlTableRow();
                c = new HtmlTableCell(); c.InnerHtml = "HtmlInputReset"; r.Cells.Add(c);
                c = new HtmlTableCell(); c.InnerHtml = "NO"; r.Cells.Add(c);
                c = new HtmlTableCell(); c.InnerHtml = "NO"; r.Cells.Add(c);
                this.t.Rows.Add(r);
                this.Controls.Add(this.t);
            }
        }

       // HtmlInputText,HtmlInputCheckBox,  HtmlInputRadioButton, HtmlInputHidden, HtmlInputSelect, HtmlInputTextArea
        protected void OnChange(object sender, EventArgs e)
        {
            if (sender is Control control)
            {
                AddToTable(control.ToString(), "YES", "NO");
            }
        }

        private void AddToTable(string method, string onClick, string onChange)
        {
            this.t.Rows.Add(new HtmlTableRow
            {
                Cells = { new HtmlTableCell { InnerText = method }, new HtmlTableCell { InnerText = onClick }, new HtmlTableCell { InnerText = onChange } }
            });
        }

        //HtmlAnchor, HtmlButton,HtmlInputButton,HtmlInputSubmit, HtmlInputReset, HtmlInputImage

        protected void OnClick(object sender, EventArgs e)
        {
            if (sender is Control control)
            {
                AddToTable(control.ToString(), "YES", "NO");
            }
        }
    }
}