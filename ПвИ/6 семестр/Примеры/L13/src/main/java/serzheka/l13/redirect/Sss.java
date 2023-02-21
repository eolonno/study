package serzheka.l13.redirect;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

@WebServlet(value = "/redirect_sss")
public class Sss extends HttpServlet {
    @Override
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        System.out.println("service: " + getClass());

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.print("<html><body><h2>Redirect sss</h2></body></html>");

        if (req.getMethod().equals("GET"))
            res.sendRedirect("redirect_ggg?firstname=evgeni");
        else {
            StringBuilder params = new StringBuilder();
            req.getParameterMap().forEach(
                    (x, y) -> params.append(
                            x.concat(":" + Arrays.stream(y)
                                    .collect(StringBuilder::new, StringBuilder::append, (x1, y1) -> x1.append(",").append(y1))
                                    + "\n"
                            )));
            System.out.println(params);

            res.setStatus(307);
            res.addHeader("location", "redirect_ggg");
//            res.sendRedirect("redirect_ggg");
        }
    }
}