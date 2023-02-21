<%@ Control Language="C#" AutoEventWireup="true" CodeBehind="WebUserControl1.ascx.cs" Inherits="WebApplication1.WebUserControl1" %>
<div>
    <asp:Label runat="server">Family</asp:Label>
    <asp:TextBox runat="server" ID="surname" /><br />
    <asp:Label runat="server">Name</asp:Label>
    <asp:TextBox runat="server" ID="name" /><br />
    <asp:Label runat="server">Patronymic</asp:Label>
    <asp:TextBox runat="server" ID="father_name" /><br />
    <asp:Label runat="server">Birthday</asp:Label>
    <asp:TextBox runat="server" ID="birthday" type="date"/><br />
    <asp:Label runat="server">Sex</asp:Label>
    <asp:RadioButtonList ID="RadioButtonList1" runat="server">
        <asp:ListItem Value="0" Text="female" />
        <asp:ListItem Value="1" Text="male" />
    </asp:RadioButtonList>
    <br />
    <asp:Label runat="server">Faculty</asp:Label>
    <asp:DropDownList ID="DropDownList1" runat="server">
        <asp:ListItem>HTIT</asp:ListItem>
        <asp:ListItem>IT</asp:ListItem>
        <asp:ListItem>IE</asp:ListItem>
    </asp:DropDownList><br />
    <br />
    <asp:Label runat="server">Group</asp:Label>
    <asp:TextBox runat="server" ID="group" />
    <br />
    <asp:Label runat="server">Year of receipt</asp:Label>
    <asp:TextBox runat="server" ID="year" />
    <asp:Button ID="input" runat="server" ValidationGroup="one" UseSubmitBehavior="False" /><br />
    <asp:Button ID="Button2" runat="server" Text="Reject" />

    <asp:RequiredFieldValidator ID="qqq" runat="server" EnableClientScript="False" ErrorMessage="Enter family" ControlToValidate="surname" ValidationGroup="one" Display="None" />
    <asp:RangeValidator ID="www" runat="server" EnableClientScript="False" ErrorMessage="Number of group may is define of range 1-10" ControlToValidate="group" MinimumValue="1" MaximumValue="100" ValidationGroup="one" Type="Integer" Display="None" />

    <asp:ValidationSummary ValidationGroup="one" DisplayMode="BulletList" EnableClientScript="true" HeaderText="Errors were found:" runat="server" />

</div>
