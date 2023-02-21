<%--
  Created by IntelliJ IDEA.
  User: genjk
  Date: 19.03.2022
  Time: 10:30
  To change this template use File | Settings | File Templates.
--%>
<% String pageNameNight = "Night page"; %>
<html>
    <head>
        <title><%=pageNameNight%></title>
    </head>
    <body>
        <h1>
            <%
                out.print(pageNameNight);
                System.out.println(pageNameNight);
            %>
        </h1>
    </body>
</html>
