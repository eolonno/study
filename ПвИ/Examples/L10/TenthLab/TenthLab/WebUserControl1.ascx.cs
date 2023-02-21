using System;
using System.Collections.Generic;
using System.Linq;
using System.Web;
using System.Web.UI;
using System.Web.UI.WebControls;

namespace TenthLab
{
    public partial class WebUserControl1 : System.Web.UI.UserControl
    {

        //Для 12 лабы убрать в валидаторах EnableClientScript и добавить jQuery


        public string LastNameText
        {
            get { return LastName.Text; }
            set { LastName.Text = value; }
        }

        public string FirstNameText
        {
            get { return FirstName.Text; }
            set { FirstName.Text = value; }
        }

        public string MiddleNameText
        {
            get { return MiddleName.Text; }
            set { MiddleName.Text = value; }
        }

        public DateTime BirthdayDate
        {
            get { return DateTime.Parse(Birthday.Text); }
            set { Birthday.Text = $"{value.Day}.{value.Month}.{value.Year}"; }
        }

        public string GenderVal
        {
            get
            {
                if (RadioButtonList1.SelectedValue == "M") return "м";
                else if (RadioButtonList1.SelectedValue == "F") return "ж";
                else return "Error";
            }
            set
            {
                if (value == "м") RadioButtonList1.SelectedValue = "M";
                else if (value == "ж") RadioButtonList1.SelectedValue = "F";
            }
        }

        public string FacultyVal
        {
            get
            {
                return DropDownList1.SelectedItem.Text;
            }
            set
            {
                if (value == "Факультет1") DropDownList1.SelectedValue = "Faculty1";
                else if (value == "Факультет2") DropDownList1.SelectedValue = "Faculty2";
                else if (value == "Факультет3") DropDownList1.SelectedValue = "Faculty3";
            }
        }

        public int GroupVal
        {
            get { return Convert.ToInt32(Group.Text); }
            set { if(value > 0 && value < 101) Group.Text = value.ToString(); }
        }

        public string EnrollementDateVal
        {
            get { return EnrollmentDate.Text; }
            set { EnrollmentDate.Text = value.ToString(); }
        }

        public string OkButtonText
        {
            get
            {
                return Button1.Text;
            }
            set
            {
                Button1.Text = value;
            }
        }

        protected void Page_Load(object sender, EventArgs e)
        {

        }

        protected void Button2_Click(object sender, EventArgs e)
        {
            LastName.Enabled = true;
            FirstName.Enabled = true;
            MiddleName.Enabled = true;
            Birthday.Enabled = true;
            RadioButtonList1.Enabled = true;
            DropDownList1.Enabled = true;
            Group.Enabled = true;
            EnrollmentDate.Enabled = true;

            LastName.Text = "";
            FirstName.Text = "";
            MiddleName.Text = "";
            Birthday.Text = "";
            RadioButtonList1.SelectedValue = "M";
            DropDownList1.SelectedValue = "Faculty1";
            Group.Text = "";
            EnrollmentDate.Text = "";

            //ResultLabel.Visible = false;
        }

        protected void Button1_Click(object sender, EventArgs e)
        {
            //ResultLabel.Visible = true;
            LastName.Enabled = false;
            FirstName.Enabled = false;
            MiddleName.Enabled = false;
            Birthday.Enabled = false;
            RadioButtonList1.Enabled = false;
            DropDownList1.Enabled = false;
            Group.Enabled = false;
            EnrollmentDate.Enabled = false;
        }
    }
}