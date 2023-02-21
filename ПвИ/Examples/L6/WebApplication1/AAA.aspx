<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="AAA.aspx.cs" Inherits="WebApplication1.AAA" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title>3-2</title>
</head>
<body>
    <form id="form1" runat="server">
        <h3>1</h3>
        <div>
            <asp:TextBox ID="TextBox1" runat="server"></asp:TextBox><br />
            <asp:RequiredFieldValidator ID="RequiredFieldValidatorTextBox"  enableclientscript="False" ControlToValidate="TextBox1" Display="Dynamic" ErrorMessage="Text is empty" ValidationGroup="Task1Elements" runat="server"/><br />
            <asp:DropDownList ID="DropDownList1" runat="server"></asp:DropDownList><br />
            <asp:RequiredFieldValidator ID="RequiredFieldValidatorDropDownList"  enableclientscript="False" ControlToValidate="DropDownList1" Display="Dynamic" ErrorMessage="Error Drop Down list validation" ValidationGroup="Task1Elements" runat="server" /><br />
            <asp:Button ID="Button1" runat="server" Text="Click!!" OnClick="Button1_Click" ValidationGroup="Task1Elements" /><br />
        </div>
        <h3>2</h3>
        <div>
            <asp:TextBox ID="TextBox2" runat="server"></asp:TextBox><br />
            <asp:RangeValidator runat="server" ValidationGroup="Task2Elements"  enableclientscript="False" Display="Dynamic" ControlToValidate="TextBox2" Type="Integer" ErrorMessage="Error in number" MinimumValue="100" MaximumValue="200" /><br />
            <asp:TextBox ID="TextBox3" runat="server"></asp:TextBox><br />
            <asp:RangeValidator runat="server" ValidationGroup="Task2Elements"  enableclientscript="False" Display="Dynamic" ControlToValidate="TextBox3" Type="Date" ErrorMessage="Error in date" ID="DateValidator" /><br />
            <asp:Button ID="Button2" runat="server" Text="Click!!" ValidationGroup="Task2Elements" />
        </div>
        <h3>3</h3>
        <div>
             <asp:TextBox ID="TextBox4" runat="server"></asp:TextBox><br />
             <asp:TextBox ID="TextBox5" runat="server"></asp:TextBox><br />
            <asp:CompareValidator runat="server" Operator="LessThan" enableclientscript="False" ValidationGroup="Task3Elements" Display="Dynamic" ControlToValidate="TextBox4" ControlToCompare="TextBox5" ErrorMessage="Error in dates" Type="Date" />
             <asp:Button ID="Button3" runat="server" Text="Click!!" ValidationGroup="Task3Elements" /><br />
        </div>
        <h3>4</h3>
        <div>
            <asp:TextBox ID="TextBox6" runat="server"></asp:TextBox><br />
            <asp:RegularExpressionValidator runat="server" enableclientscript="False" ValidationGroup="Task4Elements" ErrorMessage="Error in email" ControlToValidate="TextBox6" 
                ValidationExpression="^([\w\.\-]+)@([\w\-]+)((\.(\w){2,3})+)$" /><br />
             <asp:Button ID="Button4" runat="server" Text="Click!!" ValidationGroup="Task4Elements" /><br />
        </div>
        <h3>5</h3>
        <div>
             <asp:TextBox ID="TextBox7" runat="server" ValidationGroup="Task5Elements"></asp:TextBox>
            <asp:CustomValidator runat="server" enableclientscript="False" ValidationGroup="Task5Elements" ErrorMessage="ERROR IN NUMBER" ControlToValidate="TextBox7" OnServerValidate="Unnamed_ServerValidate" /><br />
            <asp:Label ID="Label1" runat="server"></asp:Label>
            <asp:Button ID="Button5" runat="server" Text="Click!!" ValidationGroup="Task5Elements" /><br />
            <script type="text/javascript" src="./a.js"></script>
        </div>
    </form>
</body>
</html>
