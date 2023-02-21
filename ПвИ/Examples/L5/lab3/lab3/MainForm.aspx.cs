using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;
using System.Web.UI.HtmlControls;


namespace lab3
{
    public class Log {
        public string name;
        public string overClick;
        public string overChange;

        public Log(string name, string overClick, string overChange) {
            this.name = name;
            this.overClick = overClick;
            this.overChange = overChange;
        }
    }
    public partial class MainForm : System.Web.UI.Page
    {
        public static HtmlTable t = new HtmlTable();

        public static List<Log> logs = new List<Log>();

        public static void AddLog(string controlName, string overClick, string overChange) {
            MainForm.logs.Add(new Log(controlName, overClick, overChange));
        }

        public static HtmlTable PrepareTable() {

            HtmlTable table = MainForm.t;

            table.Rows.Clear();

            table.Border = 1;
            table.CellPadding = 3;
            table.CellSpacing = 3;
            table.BorderColor = "white";

            foreach (Log log in MainForm.logs) {
                HtmlTableRow r = new HtmlTableRow();
                HtmlTableCell c;
                c = new HtmlTableCell(); c.InnerHtml = log.name; r.Cells.Add(c);
                c = new HtmlTableCell(); c.InnerHtml = log.overClick; r.Cells.Add(c);
                c = new HtmlTableCell(); c.InnerHtml = log.overChange; r.Cells.Add(c);
                table.Rows.Add(r);
            }

            return MainForm.t;
        }
        protected void Page_Load(object sender, EventArgs e)
        {
            if (!Page.IsPostBack) {
                Select1.Items.Add("Bmw");
                Select1.Items.Add("Mercedes-Benz");
                Select1.Items.Add("Audi");

                MainForm.AddLog("Html Control", "OverClick", "OverChange");
            }

            this.Controls.Add(PrepareTable());
        }

        protected void onClick(object sender, System.EventArgs e)
        {   
            MainForm.AddLog(sender.GetType().ToString(), "yes", "no");
            this.Controls.Add(PrepareTable());
        }

        protected void onChange(object sender, System.EventArgs e)
        {
            MainForm.AddLog(sender.GetType().ToString(), "no", "yes");
            this.Controls.Add(PrepareTable());
        }
    }
}