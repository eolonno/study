<%--
  Created by IntelliJ IDEA.
  User: genjk
  Date: 19.03.2022
  Time: 10:31
  To change this template use File | Settings | File Templates.
--%>
<% String pageNameEvening = "Evening page"; %>
<html>
    <head>
        <title><%=pageNameEvening%></title>
    </head>
    <body>
        <h1>
            <%
                out.print(pageNameEvening);
                System.out.println(pageNameEvening);
            %>
        </h1>
    </body>
</html>
