<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="Default.aspx.cs" Inherits="Custom_user_control.Default" %>

<%@ Register src="WebUserControl1.ascx" tagname="WebUserControl1" tagprefix="uc1" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
</head>
<body>
    <form id="form1" runat="server">
        <div>
                <uc1:WebUserControl1 ID="WebUserControl11" runat="server" BirthDate="03.05.1998" Faculty="FIT" Firstname="Alieksei" Group="01" Lastname="Vodchyts" Middlename="Gennadievich" Sex="М" EnterDate="09.01.2015" OKButton="Подтвердить" CancelButton="Отклонить" />
        </div>
    </form>
</body>
</html>
