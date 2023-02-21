<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="5.aspx.cs" Inherits="WebApplication1._5" %>

<%@ Register TagPrefix="chn" TagName="WebUserControl1" Src="./WebUserControl1.ascx" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title>35</title>
</head>
<body>
    <form id="form1" runat="server">
        <chn:WebUserControl1 runat="server" Surname="Bulava" Name="Hanna" Fathername="Fiodarauna" Faculty="IT" Group="1" Date="1998-08-14" Year="2016" Sex="female" Input="Ввод" />
    </form>
</body>
</html>
