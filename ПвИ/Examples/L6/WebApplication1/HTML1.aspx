<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="HTML1.aspx.cs" Inherits="WebApplication1.HTML1" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title>3-1</title>
</head>
<body>
    <form id="form1" runat="server">
        <div>
            Элемент HTMLInputReset
            <input id="Reset1" type="reset" value="reset" runat="server" onserverclick="OnClick" /> <br />
                Элемент HTMLInputButton
            <input id="Button1" type="button" value="button" runat="server" onserverclick="OnClick" /> <br />
                Элемент HTMLInputSubmit
            <input id="Submit1" type="submit" value="submit" runat="server" onserverclick="OnClick"/> <br />

            Элемент HTMLInputFile
            <input id="File1" type="file" runat="server"/> <br />

            Элемент HTMLInputText
            <input id="Text1" type="text" runat="server" onserverchange="OnChange"/> <br />

            Элемент HTMLInputPassword
            <input id="Password1" type="password" runat="server" onserverchange="OnChange"/><br />

            Элемент HTMLInputCheckBox
            <input id="Checkbox1" type="checkbox" runat="server" onserverchange="OnChange"/><br />

            Элемент HTMLInputRadioButton
            <input id="Radio1" type="radio" runat="server" onserverchange="OnChange"/><br />
 
            Элемент HTMLTextArea
            <textarea id="TextArea1" cols="20" rows="2" runat="server" onserverchange="OnChange"></textarea><br />
 
            Элемент HTMLSelect
            <select id="Select1" runat="server" onserverchange="OnChange">  </select> <br />
        </div>
    </form>
</body>
</html>

