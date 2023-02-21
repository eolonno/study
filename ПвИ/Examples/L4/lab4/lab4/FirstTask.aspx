<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="FirstTask.aspx.cs" Inherits="lab4.FirstTask" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
</head>
<body style="background-color:lightgray; color:white;">
    <form id="form1" runat="server">
        <div>
            <asp:TextBox ID="TextBox1" runat="server" ValidationGroup="gr1" Width="200px"></asp:TextBox>
        </div>
        <div>
            <asp:DropDownList ID="DropDownList1" runat="server" ValidationGroup="gr1" Width="200px">
                <asp:ListItem Text="Item0" Value="0" />
                <asp:ListItem Text="Item1" Value="1" />
                <asp:ListItem Text="Item2" Value="2" />
            </asp:DropDownList>
        </div>
        <div>
            <asp:TextBox ID="TextBox2" runat="server"  ValidationGroup="gr1"></asp:TextBox>
            <asp:TextBox ID="TextBox3" runat="server"  ValidationGroup="gr1"></asp:TextBox>
        </div>
        <div>
            <asp:TextBox ID="TextBox4" runat="server" ValidationGroup="gr2"></asp:TextBox>
            <asp:TextBox ID="TextBox5" runat="server" ValidationGroup="gr2"></asp:TextBox>
            <div>
                <asp:Button ID="Button2" runat="server" Text="GR3" ValidationGroup="gr2"/>
            </div>
        </div>
        <div>
            <asp:TextBox ID="TextBox6" runat="server" ValidationGroup="gr3"></asp:TextBox>
            <div>
                <asp:Button ID="Button3" runat="server" Text="GR3 Regular" ValidationGroup="gr3"/>
            </div>
        </div>
        <div>
            <asp:TextBox ID="TextBox7" runat="server" ValidationGroup="gr4"></asp:TextBox>
            <div>
                <asp:Button ID="Button4" runat="server" Text="GR4 Custom" ValidationGroup="gr4"/>
            </div>
        </div>
        <div>
            <asp:Button ID="Button1" runat="server" Text="Check" ValidationGroup="gr1" Width="200px"/>
        </div>
        <asp:RequiredFieldValidator ID="RequiredFieldValidator1" runat="server" ErrorMessage="RequiredFieldValidator" ValidationGroup="gr1"
            ControlToValidate="DropDownList1">
            Fill DropDownList1
        </asp:RequiredFieldValidator>
        <asp:RequiredFieldValidator ID="RequiredFieldValidator2" runat="server" ErrorMessage="Fill value to TextBox1" ValidationGroup="gr1"
            ControlToValidate="TextBox1">
        </asp:RequiredFieldValidator>
        <asp:RangeValidator ID="RangeValidator1" runat="server" ErrorMessage="RangeValidator" ControlToValidate="TextBox2" Type="Integer" MaximumValue="200"
            ValidationGroup="gr1" MinimumValue="100">
            Invalit value of range[100;200].
        </asp:RangeValidator>
        <asp:RangeValidator ID="RangeValidator2" runat="server" ErrorMessage="RangeValidator" ControlToValidate="TextBox3" Type="Date" MaximumValue="31.12.2011" 
            ValidationGroup="gr1" MinimumValue="01.01.2011">
            Invalit value of range[01.01.2011;31.12.2011].
        </asp:RangeValidator>
        <asp:CompareValidator ID="CompareValidator1" runat="server" ErrorMessage="Error date1 >= date2" ValidationGroup="gr2" ControlToCompare="TextBox5"
            ControlToValidate="TextBox4" Operator="LessThan" Type="Date">
        </asp:CompareValidator>
        <asp:RegularExpressionValidator ID="RegularExpressionValidator1" runat="server" ErrorMessage="Email format INVALID!" ControlToValidate="TextBox6" 
            ValidationExpression="\S+@\S+\.\S+"/>
        <asp:CustomValidator ID="CustomValidator1" runat="server" ErrorMessage="Value Should be simple" ControlToValidate="TextBox7" ValidationGroup="gr4"
            ClientValidationFunction="SimpleValueValidator">
        </asp:CustomValidator>
        <script>
            function SimpleValueValidator(c, a) {
                let iDels = 0;
                const iValue = Number(a.Value);

                if (isNaN(iValue)) {
                    a.IsValid = false;
                    return;
                }

                for (let i = 1; i <= Number(a.Value); i++) {
                    if (iValue % i === 0) {
                        iDels++;
                    }
                }

                a.IsValid = iDels === 2;
                alert(iDels);
            }
        </script>
    </form>
</body>
</html>
