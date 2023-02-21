<%@ Control Language="C#" AutoEventWireup="true" CodeBehind="WebUserControl1.ascx.cs" Inherits="TenthLab.WebUserControl1" %>

<div>
            <table>
                <tr>
                    <td >
                        <asp:Label ID="Label1" runat="server" Text="Фамилия" ></asp:Label>
                    </td>
                    <td >
                        <asp:TextBox ID="LastName" runat="server"></asp:TextBox>
                    </td>
                </tr>
                <tr>
                    <td >
                        <asp:Label ID="Label2" runat="server" Text="Имя" ></asp:Label>
                    </td>
                    <td >
                        <asp:TextBox ID="FirstName" runat="server"></asp:TextBox>
                    </td>
                </tr>
                <tr>
                    <td >
                        <asp:Label ID="Label3" runat="server" Text="Отчество" ></asp:Label>
                    </td>
                    <td >
                        <asp:TextBox ID="MiddleName" runat="server"></asp:TextBox>
                    </td>
                </tr>
                <tr>
                    <td >
                        <asp:Label ID="Label4" runat="server" Text="Дата рождения" ></asp:Label>
                    </td>
                    <td >
                        <asp:TextBox ID="Birthday" runat="server" placeholder="01.01.1900"></asp:TextBox>
                    </td>
                </tr>
                <tr>
                    <td >
                        <asp:Label ID="Label5" runat="server" Text="Пол" ></asp:Label>
                    </td>
                    <td >
                        <asp:RadioButtonList ID="RadioButtonList1" runat="server" RepeatDirection="Horizontal">
                            <asp:ListItem Selected="True" Value="M">м</asp:ListItem>
                            <asp:ListItem Value="F">ж</asp:ListItem>
                        </asp:RadioButtonList>
                    </td>
                </tr>
                <tr>
                    <td >
                        <asp:Label ID="Label6" runat="server" Text="Факультет" ></asp:Label>
                    </td>
                    <td >
                        <asp:DropDownList ID="DropDownList1" runat="server">
                            <asp:ListItem Value="Faculty1">Факультет1</asp:ListItem>
                            <asp:ListItem Value="Faculty2">Факультет2</asp:ListItem>
                            <asp:ListItem Value="Faculty3">Факультет3</asp:ListItem>
                        </asp:DropDownList>
                    </td>
                </tr>
                <tr>
                    <td>
                        <asp:Label ID="Label7" runat="server" Text="Группа"></asp:Label>
                    </td>
                    <td>
                        <asp:TextBox runat="server" ID="Group"></asp:TextBox>
                    </td>
                </tr>

                <tr>
                    <td>
                        <asp:Label ID="Label8" runat="server" Text="Дата поступления"></asp:Label>
                    </td>
                    <td>
                        <asp:TextBox runat="server" ID="EnrollmentDate"></asp:TextBox>
                    </td>
                </tr>
                
                
            </table>
            <input id="Submit1" type="submit" value="Проверить" /> <br />
            <asp:Button ID="Button1" runat="server" Text="Ввод" OnClick="Button1_Click" />
            &nbsp;<asp:Button ID="Button2" runat="server" Text="Отказаться" OnClick="Button2_Click" />
            <asp:Label ID="ResultLabel" runat="server" Visible="false" Text="Успешно введено"></asp:Label>
            <br />
            <asp:ValidationSummary ID="ValidationSummary1" runat="server" ForeColor="Red" />
            <asp:RequiredFieldValidator ID="RequiredFieldValidator3" runat="server" EnableClientScript="false" ErrorMessage="Фамилия должна быть введена"
                Display="None" ControlToValidate="LastName"></asp:RequiredFieldValidator>
            <asp:RequiredFieldValidator ID="RequiredFieldValidator4" runat="server" EnableClientScript="false" ErrorMessage="Группа должна быть введена"
                Display="None" ControlToValidate="Group"></asp:RequiredFieldValidator>
            <asp:RangeValidator ID="RangeValidator1" runat="server" EnableClientScript="false" ErrorMessage="Группа должна быть в диапазоне [1, 100]" 
                MaximumValue="100" MinimumValue="1" ControlToValidate="Group" ForeColor="Red" Type="Integer"></asp:RangeValidator>
            
        </div>