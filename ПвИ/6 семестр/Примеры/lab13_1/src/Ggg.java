import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;

import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class Ggg extends HttpServlet implements Servlet {

    public Ggg()
    {
        super();
        System.out.println("Ggg:constructor");
    }

    public void init(ServletConfig sc) throws ServletException
    {
        init();
        System.out.println("Ggg:init");
    }

    public void destroy(){
        super.destroy();
        System.out.println("Ggg:destroy");
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {
        System.out.println("Ggg:doGet");
//        rs.setContentType("text/html");
//        PrintWriter pw = rs.getWriter();
//        pw.println("Ggg:doGet");
//        pw.println("<html>" +
//                "<body>" +
//                "<br>" + rq.getParameter("firstname") +
//                "<br>" + rq.getParameter("lastname") +
//                "</body>" +
//                "</html>");
//       pw.close();
        String firstname = rq.getParameter("firstname");
        String lastname = rq.getParameter("lastname");
        rs.setContentType("text/html");
        PrintWriter pw = rs.getWriter();
        pw.println("<html> <body> <br>Ggg:doGet:firstname=" + firstname
                + "<br>Ggg:doGet:lastname=" + lastname + "<body><html>");
        pw.flush();
        int buf = 45;
        {
            rs.getOutputStream().write(buf);
        }
        rs.getOutputStream().flush();
//        RequestDispatcher rd=rq.getRequestDispatcher("html/forward.html");
//        rd.forward(rq,rs);
    }

    protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {
        System.out.println("Ggg:doPost");
        rs.setContentType("text/html");
        PrintWriter pw = rs.getWriter();
        pw.println("Ggg:doPost");
        pw.println("<html>" +
                "<body>" +
                "<br>" + rq.getParameter("firstname") +
                "<br>" + rq.getParameter("lastname") +
                "</body>" +
                "</html>");
        pw.flush();
    }
}
