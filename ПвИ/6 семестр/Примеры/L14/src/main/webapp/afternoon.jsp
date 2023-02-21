<%--
  Created by IntelliJ IDEA.
  User: genjk
  Date: 19.03.2022
  Time: 10:31
  To change this template use File | Settings | File Templates.
--%>
<% String pageNameAfternoon = "Afternoon page"; %>
<html>
    <head>
        <title><%=pageNameAfternoon%></title>
    </head>
    <body>
        <h1>
            <%
                out.print(pageNameAfternoon);
                System.out.println(pageNameAfternoon);
            %>
        </h1>
    </body>
</html>
