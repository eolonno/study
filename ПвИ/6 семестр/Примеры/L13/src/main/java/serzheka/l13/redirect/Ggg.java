package serzheka.l13.redirect;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

@WebServlet(value = "/redirect_ggg")
public class Ggg extends HttpServlet {
    @Override
    public void service(ServletRequest req, ServletResponse res) throws IOException {
        System.out.println("service: " + getClass());

        StringBuilder params = new StringBuilder();
        req.getParameterMap().forEach(
                (x, y) -> params.append(
                        x.concat(":" + Arrays.stream(y)
                                .collect(StringBuilder::new, StringBuilder::append, (x1, y1) -> x1.append(",").append(y1))
                                + "<br>"
                        )));

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.printf("<html><body>" +
                        "<h2>params: %s</h2>" +
                        "</body></html>", params);

    }
}
