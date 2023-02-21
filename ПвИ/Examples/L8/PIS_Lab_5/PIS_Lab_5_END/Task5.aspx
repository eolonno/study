<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="Task5.aspx.cs" Inherits="PIS_Lab_5_END.Task5" %>
<%@ OutputCache  Duration="7" VaryByParam="10"%>
<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
</head>
<body>
    <form id="form1" runat="server">
        <div>
            <asp:Label ID="Label1" runat="server" Text="Label"></asp:Label>
            <br />
            <asp:Substitution ID="Substitution1" runat="server" MethodName="GetDate"/>
        </div>
    </form>
</body>
</html>
