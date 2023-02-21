<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="Default.aspx.cs" Inherits="Lab6.WebForm1" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
</head>
<body>
    <form id="form1" runat="server">
    <div>
    <asp:TextBox runat="server" ID="x"></asp:TextBox><br />        
    <asp:TextBox runat="server" ID="y"></asp:TextBox><br />
        Результат <asp:Label runat="server" ID="result"></asp:Label><br /><br /> 

        <asp:Button runat="server" ID="but_sum" Text="+" OnClick="but_sum_Click"/>        
        <asp:Button runat="server" ID="but_sub" Text="-" OnClick="but_sub_Click"/>        
        <asp:Button runat="server" ID="but_mul" Text="*" OnClick="but_mul_Click"/>
        
      
  
        <br /><br />
    <asp:TextBox runat="server" ID="text"></asp:TextBox><br /><br />        
    <asp:Button runat="server" ID="Button2" Text="Add" OnClick="Button2_Click"/> 
    <asp:Button runat="server" ID="Button1" Text="Get" OnClick="Button1_Click"/> 
    <br />Результат  <asp:Label runat="server" ID="resultS"></asp:Label>
    </div>
    </form>
</body>
</html>
