import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;

public class Sss extends HttpServlet implements Servlet{

    public Sss(){
        super();
        System.out.println("Sss:constructor");
    }

    public void init(ServletConfig sc) throws ServletException{
        super.init();
        System.out.println("Sss:init");
    }

    public void destroy(){
        super.destroy();
        System.out.println("Sss:destroy");
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException,IOException {
        rs.setContentType("text/html");
        PrintWriter pw = rs.getWriter();
        pw.println("<html>" +
                "<body>" +
                "Sss:service: " +
                rq.getMethod() +
                "<br>Sss:getRemoteHost: " +
                rq.getRemoteHost() +
                "<br>Sss:getServerName: " +
                rq.getServerName() +
                "<br>" + rq.getParameter("firstname") +
                "<br>" + rq.getParameter("lastname") +
                "</body>" +
                "</html>");
        pw.close();
        System.out.println("Sss:service:" + rq.getMethod());
    }

    protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException,IOException{
        PrintWriter pw=rs.getWriter();
        pw.println("<html>" +
                "<body>" +
                "Sss:service: "+
                rq.getMethod()+
                "<br>Sss:getRemoteHost: " +
                rq.getRemoteHost() +
                "<br>Sss:getServerName: " +
                rq.getServerName() +
                "<br>" + rq.getParameter("firstname") +
                "<br>" + rq.getParameter("lastname") +
                "</body>" +
                "</html>");
        pw.close();
        System.out.println("Sss:service:"+rq.getMethod());
    }

}
