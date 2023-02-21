import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class Aaa1 extends HttpServlet implements Servlet {

    public Aaa1()
    {
        super();
        System.out.println("Aaa1:constructor");
    }

    public void init(ServletConfig sc) throws ServletException
    {
        init();
        System.out.println("Aaa1:init");
    }

    public void destroy(){
        super.destroy();
        System.out.println("Aaa1:destroy");
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {
        System.out.println("Aaa1:doGet");
        rs.setContentType("text/html");
//        PrintWriter pw = rs.getWriter();
//        pw.println("Ggg:doGet");
//        pw.println("<html>" +
//                "<body>" +
//                "<br>" + rq.getParameter("firstname") +
//                "<br>" + rq.getParameter("lastname") +
//                "</body>" +
//                "</html>");
//       pw.close();
        rs.sendRedirect("html/forward.html");
    }
}
