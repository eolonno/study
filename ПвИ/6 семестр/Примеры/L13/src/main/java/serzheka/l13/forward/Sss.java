package serzheka.l13.forward;

import java.io.*;
import java.util.Arrays;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "Sss", value = "/sss")
public class Sss extends HttpServlet {
    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        System.out.println("service: " + getClass());

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.print("<html><body><h2>Sss</h2></body></html>");

        if (((HttpServletRequest) req).getMethod().equals("GET"))
            req.getRequestDispatcher("/ggg?firstname=evgeni")
                    .forward(req, res);
        else {
            StringBuilder params = new StringBuilder();
            req.getParameterMap().forEach(
                    (x, y) -> params.append(
                            x.concat(":" + Arrays.stream(y)
                                    .collect(StringBuilder::new, StringBuilder::append, (x1, y1) -> x1.append(",").append(y1))
                                    + "\n"
                            )));
            System.out.println(params);

            req.getRequestDispatcher("/ggg")
                    .forward(req, res);
        }
    }
}