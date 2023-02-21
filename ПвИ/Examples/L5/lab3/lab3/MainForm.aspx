<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="MainForm.aspx.cs" Inherits="lab3.MainForm" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
</head>
<body style="background-color:black; color: white;">
    <form id="form1" runat="server">
        <div>
            <asp:Label ID="Label1" runat="server" Text="Reset"></asp:Label>
            <input type="reset" id="Button1" value="Reset" runat="server" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label2" runat="server" Text="Button"></asp:Label>
            <input type="button" id="Button2" value="Button" runat="server" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label3" runat="server" Text="Submit"></asp:Label>
            <input type="submit" id="Button3" value="Submit" runat="server" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label4" runat="server" Text="Input File"></asp:Label>
            <input type="file" runat="server" id="myFile" name="myFile" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label5" runat="server" Text="Input Text"></asp:Label>
            <input type="text" runat="server" id="InputText1" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label6" runat="server" Text="Input Password"></asp:Label>
             <input type="password" runat="server" id="InputPassword1" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label7" runat="server" Text="Input Check Box"></asp:Label>
            <input type="checkbox" runat="server" id="InputCheckBox1" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label8" runat="server" Text="Input Radio Buttons"></asp:Label>
            <input type="radio" name="gender" value="male" runat="server" onserverclick="onClick" onserverchange="onChange"/>
            <input type="radio" name="gender" value="female" runat="server" onserverclick="onClick" onserverchange="onChange"/>
        </div>
        <div>
            <asp:Label ID="Label9" runat="server" Text="Input Text Area"></asp:Label><br>
            <textarea rows="4" cols="50" runat="server" id="TextArea1" onserverclick="onClick" onserverchange="onChange"></textarea>
        </div>
        <div>
            <asp:Label ID="Label10" runat="server" Text="Input Select"></asp:Label>
            <select runat="server" id="Select1" onserverclick="onClick" onserverchange="onChange">
            </select>
        </div>
        <br>
    </form>
</body>
</html>
