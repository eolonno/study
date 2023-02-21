package project.l15;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;

@WebServlet(name = "Ttt", value = "/Ttt")
public class Ttt extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        StringBuilder params = new StringBuilder();
        request.getParameterMap().forEach(
                (x, y) -> params.append(
                        x.concat(": " + Arrays.stream(y)
                                .collect(StringBuilder::new, StringBuilder::append, (x1, y1) -> x1.append(",").append(y1))
                                + "<br>"
                        )));

        response.setContentType("text/html");
        response.getWriter().printf("<html><body>" +
                        "<h2>%s</h2>" +
                        "</body></html>",
                params);
    }
}
