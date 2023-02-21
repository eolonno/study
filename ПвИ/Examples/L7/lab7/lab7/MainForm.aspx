<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="MainForm.aspx.cs" Inherits="lab7.MainForm" Theme="skin" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <form id="form1" runat="server">
        <div>
            <asp:Label CssClass="text" ID="Label1" runat="server" Text="Button" EnableTheming="false"></asp:Label>
            <asp:Button CssClass="button text" ID="Button1" runat="server" Text="Button" EnableTheming="false"/>
        </div>
        <div>
            <asp:Label ID="Label2" runat="server" Text="Button_SKIN_1" EnableTheming="true"></asp:Label>
            <asp:Label ID="Label3" runat="server" Text="Button_SKIN_2" EnableTheming="true" SkinID="label_2"></asp:Label>
            <asp:Button ID="Button2" runat="server" Text="Button" EnableTheming="true"/>
            <asp:TextBox ID="TextBox1" runat="server"  EnableTheming="true"></asp:TextBox>
        </div>
    </form>
</body>
</html>
