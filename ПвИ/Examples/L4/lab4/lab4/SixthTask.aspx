<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="SixthTask.aspx.cs" Inherits="lab4.SixthTask" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>

    <script>
        function CheckRusLetters(c, a) {
            a.IsValid = /^[?!,.а-яА-ЯёЁ\s]+$/.test(a.Value) && a.Value.split(' ').length === 3;
        }

        function CheckPassword(c, o) {
            let oMap = {};
            o.IsValid = o.Value.split('').reduce((bTotal, cCur) => {
                if (!oMap[cCur] && bTotal) {
                    oMap[cCur] = true;
                } else {
                    bTotal = false;
                }
                return bTotal;
            }, true) && o.Value.length > 6;
        }
        </script>
</head>
<body style="background-color:black; color:white;">
    <form id="form1" runat="server">
        <div>
            <asp:Label ID="Label1" runat="server" Text="FIO" Width="63px"></asp:Label>
            <asp:TextBox ID="TextBox1" runat="server"></asp:TextBox>
        </div>
        <div>
            <asp:Label ID="Label2" runat="server" Text="Burn date" Width="63px"></asp:Label>
            <asp:TextBox ID="TextBox2" runat="server"></asp:TextBox>
        </div>
        <div>
            <asp:Label ID="Label3" runat="server" Text="Email" Width="63px"></asp:Label>
            <asp:TextBox ID="TextBox3" runat="server"></asp:TextBox>
        </div>
        <div>
            <asp:Label ID="Label4" runat="server" Text="Summ" Width="63px"></asp:Label>
            <asp:TextBox ID="TextBox4" runat="server"></asp:TextBox>
        </div>
        <div>
            <asp:Label ID="Label5" runat="server" Text="Password" Width="63px"></asp:Label>
            <asp:TextBox ID="TextBox5" TextMode="Password" runat="server" ></asp:TextBox>
        </div>
        <div>
            <asp:Button ID="Button1" runat="server" ValidationGroup="gr1" Text="Verify" />
        </div>
        <div>
            <asp:CustomValidator ID="CustomValidator1" runat="server" ErrorMessage="Value Should contains only russian letters" ControlToValidate="TextBox1" 
                ValidationGroup="gr1" ClientValidationFunction="CheckRusLetters" Display="None">
            </asp:CustomValidator>
        </div>
        <div>
            <asp:CompareValidator Display="None" ID="CompareValidator1" ValidationGroup="gr1" runat="server" ErrorMessage="Value should be less then current date" Type="Date" 
                ControlToValidate="TextBox2" ControlToCompare="TextBox6" Operator="LessThan"></asp:CompareValidator>
            <asp:TextBox ID="TextBox6" Visible="false" runat="server">30.09.2019</asp:TextBox>
        </div>
        <div>
             <asp:RegularExpressionValidator Display="None" ID="RegularExpressionValidator1" ValidationGroup="gr1" runat="server" ErrorMessage="Email format INVALID!" ControlToValidate="TextBox3" 
            ValidationExpression="\S+@\S+\.\S+"/>
        </div>
        <div>
            <asp:RangeValidator Display="None" ID="RangeValidator1" runat="server" ErrorMessage=" Invalit value of range[1000;2000]." ControlToValidate="TextBox4" Type="Integer" MaximumValue="2000"
            ValidationGroup="gr1" MinimumValue="1000">
        </asp:RangeValidator>
        </div>
        <div>
            <asp:CustomValidator Display="None" ID="CustomValidator2" ValidationGroup="gr1" runat="server" ErrorMessage="Password must be longer then 7 letters and include contains only uniq symbols"
                ClientValidationFunction="CheckPassword" ControlToValidate="TextBox5"></asp:CustomValidator>
        </div>
        <div>
            <asp:ValidationSummary ID="ValidationSummary1" runat="server" Font-Bold="False" ValidationGroup="gr1" />
        </div>
    </form>

</body>
</html>
