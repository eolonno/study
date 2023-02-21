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
