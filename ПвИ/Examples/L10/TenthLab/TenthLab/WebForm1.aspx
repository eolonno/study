<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="WebForm1.aspx.cs" Inherits="TenthLab.WebForm1" %>
<%@ Register Src="~/WebUserControl1.ascx" TagName="WebUserControl1" TagPrefix="uc1" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <title></title>
</head>
<body>
    <form id="form1" runat="server">
    <div>
        <uc1:WebUserControl1 runat="server" ID="WebUserControl1"
            LastNameText="Фамилия" FirstNameText="Имя" MiddleNameText="Отчество" BirthdayDate="1.1.1997" 
            GenderVal="ж" FacultyVal="Факультет2"
            GroupVal="15" EnrollementDateVal="1.1.2015" OkButtonText="Подтвердить" />
    </div>
    </form>
</body>
</html>
