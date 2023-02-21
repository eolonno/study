using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace WebApplication1
{
    public partial class FFE : System.Web.UI.Page
    {
        static int count = 0;
        protected void Page_Load(object sender, EventArgs e)
        {

        }
        protected void Button4_Click(object sender, EventArgs e)
        {
            this.MultiView1.ActiveViewIndex = (this.MultiView1.ActiveViewIndex + 1) % 3;
        }


        protected void MultiView1_ActiveViewChanged(object sender, EventArgs e)
        {

        }

        protected void Button5_Click(object sender, EventArgs e)
        {
            count++;
            if (count == 1)
            {
                AdRotator1.KeywordFilter = null;
            }
            else if (count == 2)
            {
                AdRotator1.KeywordFilter = "b1";
            }
            else if (count == 3)
            {
                AdRotator1.KeywordFilter = "b2";
                count = 0;
            }
        }

        protected void Wizard1_FinishButtonClick(object sender, WizardNavigationEventArgs e)
        {

        }
        enum StepIndex { NAME = 0, CAR = 1, DATE = 2, ENGINE = 3, OPTIONS = 4, CONFIRM = 5 }
        protected void Wizard1_ActiveStepChanged(object sender, EventArgs e)
        {
            String buf = "";
            foreach (ListItem li in this.CheckBoxList1.Items)
            {
                if (li.Selected)
                    buf += li.Value + " ";
            }
            if (Wizard1.ActiveStepIndex.Equals((int)StepIndex.CONFIRM))
            {
                this.Finish.Text = TextBox4.Text + "<br>" + RadioButtonList1.SelectedValue
                    + "<br>" + buf + "<br>" + Calendar1.SelectedDate.Day + "." + Calendar1.SelectedDate.Month + "." + Calendar1.SelectedDate.Year +
                    "<br>" + ListBox1.SelectedValue;
            }
        }

        protected void TreeView1_SelectedNodeChanged(object sender, EventArgs e)
        {
            TreeNode tn = this.TreeView1.SelectedNode;
            String txt = tn.Value;
            if (tn.ShowCheckBox != null && (bool)tn.ShowCheckBox)
                txt += (tn.Checked ? " установлен " : " сброшен");
            Label6.Text += txt + "<br>";
            bool? h;
        }

        protected void TreeView1_TreeNodeCheckChanged(object sender, TreeNodeEventArgs e)
        {
            TreeNode tn = this.TreeView1.SelectedNode;
            if(tn!=null)
            Label6.Text += (tn.Value + (tn.Checked ? " установлен" : " сброшен")) + "<br>";
        }

        protected void Button1_Click(object sender, EventArgs e)
        {
            Label7.Text += TextBox1.Text + " ";
        }

        protected void Button2_Click(object sender, EventArgs e)
        {
            Label9.Text += TextBox2.Text + " ";
        }

        protected void Button3_Click(object sender, EventArgs e)
        {
            Label8.Text += TextBox3.Text + " ";
        }

        protected void Menu1_MenuItemClick(object sender, MenuEventArgs e)
        {
            Menu mnu = (Menu)sender;
            Label10.Text += mnu.SelectedItem.Text + " " + mnu.SelectedItem.Value + "<br>";
        }
    }
}