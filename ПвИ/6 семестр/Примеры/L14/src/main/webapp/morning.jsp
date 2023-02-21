<%--
  Created by IntelliJ IDEA.
  User: genjk
  Date: 19.03.2022
  Time: 10:31
  To change this template use File | Settings | File Templates.
--%>
<% String pageNameMorning = "Morning page"; %>
<html>
    <head>
        <title><%=pageNameMorning%></title>
    </head>
    <body>
        <h1>
            <%
                out.print(pageNameMorning);
                System.out.println(pageNameMorning);
            %>
        </h1>
    </body>
</html>
