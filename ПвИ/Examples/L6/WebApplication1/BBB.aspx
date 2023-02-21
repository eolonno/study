<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="BBB.aspx.cs" Inherits="WebApplication1.BBB" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title>3-B</title>
</head>
<body>
    <form id="form1" runat="server">
        <div>
            Фамилия
            <asp:TextBox ID="TextBox1" runat="server"></asp:TextBox>
            <asp:RegularExpressionValidator Text="Фамилия" enableclientscript="False" ErrorMessage="Ошибка в фамилии" ControlToValidate="TextBox1" ValidationExpression="[а-яА-Я]+" runat="server" Display="None" />
            <asp:RequiredFieldValidator runat="server" enableclientscript="False" Display="None" ErrorMessage="Ошбика в фамилии" ControlToValidate="TextBox1" /><br />
            Имя
            <asp:TextBox ID="TextBox2" runat="server"></asp:TextBox>
            <asp:RegularExpressionValidator Text="Имя" enableclientscript="False" ErrorMessage="Ошибк в имени" ControlToValidate="TextBox2" ValidationExpression="[а-яА-Я]+" runat="server" />
            <asp:RequiredFieldValidator runat="server" Display="None" enableclientscript="False" ErrorMessage="Ошбика в имени" ControlToValidate="TextBox2" /><br />
            Отчество
             <asp:TextBox ID="TextBox3" runat="server"></asp:TextBox>
            <asp:RegularExpressionValidator Text="Имя" enableclientscript="False" ErrorMessage="Ошибк в отчествте" ControlToValidate="TextBox3" ValidationExpression="[а-яА-Я]+" runat="server" />
            <asp:RequiredFieldValidator runat="server" Display="None" enableclientscript="False" ErrorMessage="Ошбика в отчестве" ControlToValidate="TextBox3" /><br />
            Дата рождения
             <asp:TextBox ID="TextBox4" runat="server"></asp:TextBox>
            <asp:RangeValidator ID="BirthDay" Text="Дата рождения" enableclientscript="False" ErrorMessage="Ошбика в дате рождения" ControlToValidate="TextBox4" runat="server" />
            <asp:RequiredFieldValidator runat="server" enableclientscript="False" Display="None" ErrorMessage="Дата рождения" ControlToValidate="TextBox4" /><br />
            Сумма
            <asp:TextBox ID="TextBox5" runat="server"></asp:TextBox>
            <asp:RangeValidator runat="server" ID="Sum" Type="Integer" enableclientscript="False" Display="Static" ControlToValidate="TextBox5" ErrorMessage="Ошибка в сумме" MinimumValue="1000" MaximumValue="2000" />
            <asp:RequiredFieldValidator runat="server" Display="None" enableclientscript="False" ErrorMessage="Ошбика в сумме" ControlToValidate="TextBox5" /> <br />
            E-mail
            <asp:TextBox ID="TextBox6" runat="server"></asp:TextBox>
            <asp:RegularExpressionValidator runat="server" enableclientscript="False" ErrorMessage="Ошибка в e-mail" ControlToValidate="TextBox6" ValidationExpression="^[a-zA-Z][\w\.-]*[a-zA-Z0-9]@[a-zA-Z0-9][\w\.-]*[a-zA-Z0-9]\.[a-zA-Z][a-zA-Z\.]*[a-zA-Z]+$" />
            <asp:RequiredFieldValidator runat="server" Display="None" enableclientscript="False" ErrorMessage="Ошибка в e-mail" ControlToValidate="TextBox6" /><br />
            Пароль
            <asp:TextBox TextMode="Password" runat="server" ID="Password"></asp:TextBox>
            <asp:RequiredFieldValidator runat="server" Display="None" enableclientscript="False" ErrorMessage="Ошибка в пароле" ControlToValidate="Password" />
            <asp:CustomValidator runat="server" Display="None" enableclientscript="False" ErrorMessage="Ошибка в пароле" ControlToValidate="Password" OnServerValidate="OnServerValidate" /><br />

            <asp:Button ID="Button" Text="Отправить" runat="server" /><br />
            <asp:ValidationSummary ID="Valid" enableclientscript="False" DisplayMode="BulletList" HeaderText="Ошибки в следующих полях:" runat="server" />
        </div>
    </form>
</body>
</html>
