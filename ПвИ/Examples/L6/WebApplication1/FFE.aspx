<%@ Page Language="C#" AutoEventWireup="true" CodeBehind="FFE.aspx.cs" Inherits="WebApplication1.FFE" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head runat="server">
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>Task 31</title>
    <style>
        body {
            margin: 0;
            padding: 0;
        }

        .container {
            margin: 0 auto;
            width: 900px;
            font-family: 'Segoe Print';
            font-size: 20px;
            margin-top: 20px;
        }

        .txtBox {
            width: 250px;
            padding: 5px;
            font-family: 'Segoe Print';
            font-size: 20px;
            border-radius: 25px;
            outline: none;
            border: 2px solid #2873e9;
            box-shadow: none;
            padding-left:15px;
            margin-top: 7px;
            margin-bottom: 7px;
        }
        .btn,
        .navigationButton_wizard {
            padding:10px 20px;
            margin: 7px;
            background-color: whitesmoke;
            box-shadow:none;
            font-family: 'Segoe Print';
            font-size: 16px;
            font-weight: bold;
            border: 2px solid black;
        }

        .btn:hover,
        .navigationButton_wizard:hover{
            background-color: black;
            color: white;
        }

        .wizard {
           background-color: white;
           padding: 15px;
           margin: 7px;
           border: 2px solid black;
           font-family: 'Segoe Print';
           font-size: 20px;
           width: auto;
           height: auto;
        }

        .header_wizard {
            background-color: black;
            border: 2px solid orange;
            font-weight: bold;
            font-size: 20px;
            color: white;
            text-align: center;

        }
        .sideBar_wizard {
            background-color: #72bee0;
            font-size: 20px; 
            vertical-align: middle;
            padding: 7px;
        }
        .sideBarButton_wizard{
            color: white;
            text-decoration: none;
        }
        .navigationButton_wizard {
            padding: 5px 10px;
        }

        .step_wizard {
            color: black;
        }

        .table_wizard {
            min-height: 250px; 
            min-width: 350px;
            padding:10px;
        }
       
        .wizardStep_block {
            display: flex;
            flex-direction: column;
            padding: 10px;
        }
        
    </style>
</head>
<body>
    <div class="container">
    <form id="form1" runat="server">
            <div>
                <asp:MultiView ID="MultiView1" runat="server" ActiveViewIndex="0">
                    <asp:View ID="View1" runat="server">
                        Now view is: 
                        <asp:Label ID="Label1" runat="server" Text="View1"></asp:Label>
                        <br />
                        <asp:TextBox ID="TextBox1" CssClass="txtBox" runat="server"></asp:TextBox>
                        <asp:Label ID="Label7" runat="server"></asp:Label>
                        <br />
                        <asp:Button ID="Button1" CssClass="btn" runat="server" Text="Show text from TextBox" OnClick="Button1_Click" />
                        
                        <asp:Wizard ID="Wizard1" CssClass="wizard" runat="server" DisplayCancelButton="True" OnActiveStepChanged="Wizard1_ActiveStepChanged" OnFinishButtonClick="Wizard1_FinishButtonClick" ActiveStepIndex="0"  StepPreviousButtonText="Previous" StepNextButtonText="Next" FinishPreviousButtonText="Cancel">
                           
                            <FinishNavigationTemplate>
                                <asp:Button ID="FinishPreviousButton" runat="server"  CommandName="MovePrevious" CausesValidation="False" Text="Prvious" />
                                <asp:Button ID="FinishButton" runat="server" CommandName="MoveComplete" Text="Done" />
                                <asp:Button ID="CancelButton" runat="server" CommandName="Cancel" Text="Cancel" CausesValidation="False" />
                            </FinishNavigationTemplate>

                            <HeaderStyle CssClass="header_wizard"  />
                            <NavigationButtonStyle CssClass="navigationButton_wizard" />
                            <SideBarButtonStyle CssClass="sideBarButton_wizard" />
                            <SideBarStyle CssClass="sideBar_wizard"  />
                           
                            <StartNavigationTemplate>
                                <asp:Button ID="StartNextButton" runat="server" CssClass="navigationButton_wizard"  CommandName="MoveNext" Text="Next" />
                                <asp:Button ID="CancelButton" runat="server" CssClass="navigationButton_wizard"  CommandName="Cancel" Text="Cancel" CausesValidation="False"/>
                            </StartNavigationTemplate>

                            <StepStyle CssClass="step_wizard" />
                            <WizardSteps>

                                <asp:WizardStep runat="server" ID="Step1" Title="Step 1">
                                    <div class="wizardStep_block">                                      
                                        <asp:Label ID="Label4" runat="server" Text="Name"></asp:Label>                                       
                                        <asp:TextBox ID="TextBox4" runat="server" CssClass="txtBox"></asp:TextBox>                                       
                                    </div>                                                            
                                </asp:WizardStep>

                                <asp:WizardStep runat="server" Title="Step 2">                                    
                                    <asp:RadioButtonList ID="RadioButtonList1" runat="server">
                                        <asp:ListItem>ФИТ</asp:ListItem>
                                        <asp:ListItem>ХТиТ</asp:ListItem>
                                        <asp:ListItem>ТОВ</asp:ListItem>
                                        <asp:ListItem>ИЭФ</asp:ListItem>
                                    </asp:RadioButtonList>                                        
                                </asp:WizardStep>

                                <asp:WizardStep runat="server" Title="Step 3">                                
                                    <asp:Calendar ID="Calendar1" runat="server" SelectionMode="DayWeekMonth"></asp:Calendar>                                
                                </asp:WizardStep>

                                <asp:WizardStep runat="server" Title="Step 4">
                                    <div class="wizardStep_block">
                                        <asp:Label ID="Label5" runat="server" Text="Любимые фрукты"></asp:Label>              
                                        <asp:ListBox ID="ListBox1" runat="server">
                                            <asp:ListItem>Бананы</asp:ListItem>
                                            <asp:ListItem>Манго</asp:ListItem>
                                            <asp:ListItem>Яблоки</asp:ListItem>
                                            <asp:ListItem>Мандарины</asp:ListItem>
                                        </asp:ListBox>
                                    </div>                                           
                                </asp:WizardStep>

                                <asp:WizardStep runat="server" Title="Step5">
                                    <div class="wizardStep_block">
                                        <asp:Label ID="Label11" runat="server" Text="Дополнительно"></asp:Label>
                                        <asp:CheckBoxList ID="CheckBoxList1" runat="server">
                                            <asp:ListItem>БГТУ</asp:ListItem>
                                            <asp:ListItem>БНТУ</asp:ListItem>
                                            <asp:ListItem>БГУИР</asp:ListItem>
                                            <asp:ListItem>БГПУ</asp:ListItem>
                                        </asp:CheckBoxList>
                                   </div>
                                </asp:WizardStep>
                                <asp:WizardStep runat="server" StepType="Complete">
                                    <div class="wizardStep_block">
                                        <asp:Label ID="Finish" runat="server"></asp:Label>
                                    </div>                                    
                                </asp:WizardStep>

                            </WizardSteps>
                        </asp:Wizard>

                    </asp:View>
                    <asp:View ID="View2" runat="server">
                        <asp:Label ID="Label2" runat="server" Text="View2"></asp:Label>
                        <asp:TextBox ID="TextBox2" runat="server" Width="203px"></asp:TextBox>
                        <asp:Label ID="Label9" runat="server"></asp:Label><br />
                        <asp:Button ID="Button2" runat="server" Text="View2" OnClick="Button2_Click" />
                        <br />

                        <asp:TreeView ID="TreeView1" runat="server" ImageSet="Msdn" NodeIndent="10" OnSelectedNodeChanged="TreeView1_SelectedNodeChanged" OnTreeNodeCheckChanged="TreeView1_TreeNodeCheckChanged" NodeWrap="true">
                            <HoverNodeStyle BackColor="#CCCCCC" BorderColor="#888888" BorderStyle="Solid" Font-Underline="True" />
                            <Nodes>
                                <asp:TreeNode Text="NodeRoot" Value="NodeRoot" ToolTip="Подсказка">
                                    <asp:TreeNode Checked="True" ShowCheckBox="True" Text="Node 1" Value="Node1">
                                        <asp:TreeNode ImageUrl="~/Image/a.ico" Text="Node 2" Value="Node2" ToolTip="img"></asp:TreeNode>
                                    </asp:TreeNode>
                                </asp:TreeNode>
                            </Nodes>
                            <NodeStyle Font-Names="Verdana" Font-Size="8pt" ForeColor="Black" HorizontalPadding="5px" NodeSpacing="1px" VerticalPadding="2px" />
                            <ParentNodeStyle Font-Bold="False" />
                            <SelectedNodeStyle BackColor="White" BorderColor="#888888" BorderStyle="Solid" BorderWidth="1px" Font-Underline="False" HorizontalPadding="3px" VerticalPadding="1px" />
                        </asp:TreeView>
                        <br />

                        <asp:Label ID="Label6" runat="server" Text="Check"></asp:Label>
                    </asp:View>

                    <asp:View ID="View3" runat="server">
                        <asp:Label ID="Label3" runat="server" Text="View3"></asp:Label>
                        <asp:TextBox ID="TextBox3" runat="server" Width="203px"></asp:TextBox>
                        <asp:Label ID="Label8" runat="server"></asp:Label><br />
                        <asp:Button ID="Button3" runat="server" Text="View3" OnClick="Button3_Click" />
                        <br />
                        <asp:Menu ID="Menu1" runat="server" BackColor="#F7F6F3" DynamicHorizontalOffset="2" Font-Names="Verdana" Font-Size="0.8em" ForeColor="#7C6F57" StaticSubMenuIndent="10px" OnMenuItemClick="Menu1_MenuItemClick">
                            <DynamicHoverStyle BackColor="#7C6F57" ForeColor="White" />
                            <DynamicMenuItemStyle HorizontalPadding="5px" VerticalPadding="2px" />
                            <DynamicMenuStyle BackColor="#F7F6F3" />
                            <DynamicSelectedStyle BackColor="#5D7B9D" />
                            <Items>
                                <asp:MenuItem Text="First Element" ToolTip="Menu" Value="First Element">
                                    <asp:MenuItem Text="Child Element1" Value="Child Element">
                                        <asp:MenuItem Text="Level 3" Value="Level 3"></asp:MenuItem>
                                    </asp:MenuItem>
                                    <asp:MenuItem Text="Child Element2" Value="Child Element2"></asp:MenuItem>
                                </asp:MenuItem>
                                <asp:MenuItem Text="Second Element" Value="Second Element"></asp:MenuItem>
                            </Items>
                            <StaticHoverStyle BackColor="#7C6F57" ForeColor="White" />
                            <StaticMenuItemStyle HorizontalPadding="5px" VerticalPadding="2px" />
                            <StaticMenuStyle VerticalPadding="20px" />
                            <StaticSelectedStyle BackColor="#5D7B9D" />
                            <StaticItemTemplate>
                                <%# Eval("Text") %>
                            </StaticItemTemplate>
                        </asp:Menu>
                        <asp:Label ID="Label10" runat="server"></asp:Label>
                        <br />
                    </asp:View>

                </asp:MultiView>
                <asp:Button ID="Button4" runat="server" Text="MultyView" OnClick="Button4_Click" />
            </div>
            <asp:AdRotator ID="AdRotator1" runat="server" Height="300" Width="500" AdvertisementFile="~/App_Data/AdRotator.xml" />
            <asp:Button ID="Button5" runat="server" Text="Banner" OnClick="Button5_Click" />

        </form>
        <img src="Image/pivo_dr.jpg" style="position: absolute; right: 300px; top: 0px"  width="200"/>
    </div>
    
</body>
</html>
