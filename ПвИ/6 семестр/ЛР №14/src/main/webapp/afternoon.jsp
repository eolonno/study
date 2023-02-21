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
