<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="AJAX.aspx.cs" Inherits="_9.Pages.AJAX" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <title></title>
    <script type="text/javascript">
        function endRequest(sender, args) {
            if (args.get_error() != null) {
                alert(args.get_error().message);
            }
        }

        function InitializeRequest(sender, args) {
            if (pm.get_isInAsyncPostBack()) {
                args.set_cancel(true);
            }
        }

        function AbortPostBack() {
            if (pm.get_isInAsyncPostBack()) {
                pm.abortPostBack();
            }
        }
    </script>
</head>
<body>
    <form id="form1" runat="server">
        <div>
            <asp:ScriptManager ID="ScriptManager1" runat="server" OnAsyncPostBackError="ScriptManager1_AsyncPostBackError">
            </asp:ScriptManager>
            <asp:UpdatePanel ID="UpdatePanel4" runat="server" UpdateMode="Conditional">
            <ContentTemplate>
                <asp:Label ID="Label1" runat="server" />
                <br />
                <asp:Button ID="Button5" runat="server" Text="Update" OnClick="Button5_Click" />
            <br />
            </ContentTemplate>
            </asp:UpdatePanel>
            <asp:UpdatePanel ID="UpdatePanel" runat="server">
                <ContentTemplate>
                    <asp:CheckBox ID="CheckBox1" runat="server" />
                    <br />
                    <asp:RadioButton ID="RadioButton1" runat="server" />
                    <br />
                    <asp:TextBox ID="TextBox1" runat="server"></asp:TextBox>
                    <br />
                    <asp:Button ID="Button1" runat="server" Text="Set Default" OnClick="SetName" />
                    <asp:Button ID="Button2" runat="server" Text="Generate Error" OnClick="GenerateError" />
                </ContentTemplate>
                <Triggers>
                    <asp:AsyncPostBackTrigger ControlID="Button3" EventName="Click"/>
                </Triggers>
            </asp:UpdatePanel>
            <br />
            <asp:UpdatePanel ID="UpdatePanel1" runat="server">
                <ContentTemplate>
                    <br />
                    <asp:Button ID="Button3" runat="server" Text="TriggerEvent" OnClick="Event" />
                 </ContentTemplate>
            </asp:UpdatePanel>
            <br />
            <asp:UpdatePanel ID="UpdatePanel2" runat="server">
                <ContentTemplate>
                    <asp:TextBox ID="TextBox2" runat="server"></asp:TextBox>
                    <asp:Timer ID="Timer1" runat="server" Interval="7000" OnTick="TimerTick" ></asp:Timer>
                </ContentTemplate>
            </asp:UpdatePanel>
<%--            <asp:UpdatePanel ID="UpdatePanel3" runat="server">
                <ContentTemplate>
                    <asp:Button ID="Button4" runat="server" Text="Progress" OnClick="Pause" />
                </ContentTemplate>
            </asp:UpdatePanel>--%>
            <script>
                var pm = Sys.WebForms.PageRequestManager.getInstance();
                pm.add_initializeRequest(InitializeRequest);
                pm.add_endRequest(endRequest);
            </script>

            <asp:UpdatePanel ID="UpdatePanel6" runat="server" UpdateMode="Conditional">
            <ContentTemplate>
                    <asp:Label ID="Label8" runat="server"/>
                    <br />
                    <asp:Button ID="cmdRefreshTime" runat="server"
                        Text="Progress"
                        OnClick="cmdRefreshTime_Click" />
                </div>
            </ContentTemplate>
        </asp:UpdatePanel>

            <asp:UpdateProgress ID="UpdateProgress" runat="server" AssociatedUpdatePanelID="UpdatePanel6">
                <ProgressTemplate>
                    <img src="../loading-05.gif" />

                    <input type="button" value="Cancel" runat="server" onclick="AbortPostBack();" />
                </ProgressTemplate>
            </asp:UpdateProgress>
        </div>
    </form>
</body>
</html>
