<%@ page import="java.time.LocalDate" %>
<%@ page import="java.time.DayOfWeek" %>
<%@ page import="java.time.LocalTime" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Main</title>
    </head>
    <body>
        <h1>
            <%
                String pageOnPress;
                int hour = LocalTime.now().getHour();
                if (hour < 7) {
                    pageOnPress = "night";
                    out.println("Good night");
                } else if (hour < 12) {
                    pageOnPress = "morning";
                    out.println("Good morning");
                } else if (hour < 18) {
                    pageOnPress = "afternoon";
                    out.println("Good afternoon");
                } else {
                    pageOnPress = "evening";
                    out.println("Good evening");
                }
            %>
        </h1>
        <table>
            <%
                DayOfWeek dayOfWeek = LocalDate.now().getDayOfWeek();
                out.println(String.format("<tr><td>%s</td><td>%s</td></tr>", LocalDate.now(), dayOfWeek.name()));
                for (int i = 0; i < 6; i++) {
                    dayOfWeek = dayOfWeek.plus(1);
                    out.println(String.format("<tr><td>%s</td><td>%s</td></tr>", LocalDate.now().plusDays(i+1), dayOfWeek.name()));
                }
            %>
        </table>
        <form>
            <button type="submit" name="include" value="task5">Press @ include</button>
        </form>
        <%
            if (request.getParameter("include") != null && request.getParameter("include").equals("task5")) {
                switch (pageOnPress) {
                    case "morning":
        %>
        <%@ include file="/morning.jsp" %>
        <%
                break;
            case "afternoon":
        %>
        <%@ include file="/afternoon.jsp" %>
        <%
                break;
            case "evening":
        %>
        <%@ include file="/evening.jsp" %>
        <%
                break;
            case "night":
        %>
        <%@ include file="/night.jsp" %>
        <%
                }
            }
        %>
        <form>
            <button type="submit" name="include" value="task6">Press jsp:include</button>
        </form>
        <%
            if (request.getParameter("include") != null && request.getParameter("include").equals("task6")) {
                switch (pageOnPress) {
                    case "morning":
        %>
        <jsp:include page="morning.jsp"/>
        <%
                break;
            case "afternoon":
        %>
        <jsp:include page="afternoon.jsp"/>
        <%
                break;
            case "evening":
        %>
        <jsp:include page="evening.jsp"/>
        <%
                break;
            case "night":
        %>
        <jsp:include page="/night.jsp"/>
        <%
                }
            }
        %>
        <jsp:include page="/afternoon"/>
        <form>
            <button type="submit" name="include" value="task7">Press forward</button>
        </form>
        <%
            if (request.getParameter("include") != null && request.getParameter("include").equals("task7")) {
                switch (pageOnPress) {
                    case "morning":
        %>
        <jsp:forward page="morning.jsp"/>
        <%
                break;
            case "afternoon":
        %>
        <jsp:forward page="afternoon.jsp"/>
        <%
                break;
            case "evening":
        %>
        <jsp:forward page="evening.jsp"/>
        <%
                break;
            case "night":
        %>
        <jsp:forward page="night.jsp"/>
        <%
                }
            }
        %>
        <h2><a href="jjj">Jjj</a></h2>
        <h2><a href="jjj?method=client">Jjj client</a></h2>
        <form action="jjj" method="post">
            <input type="submit" value="Jjj">
        </form>
        <form action="jjj" method="post">
            <input type="hidden" name="method" value="client">
            <input type="submit" value="Jjj client">
        </form>
    </body>
</html>