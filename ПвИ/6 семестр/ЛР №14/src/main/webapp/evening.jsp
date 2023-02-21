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
