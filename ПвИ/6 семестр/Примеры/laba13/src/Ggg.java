import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;

public class Ggg extends HttpServlet implements Servlet{

    public Ggg(){
        super();
        System.out.println("Ggg:constructor");
    }

    public void init(ServletConfig sc) throws ServletException{
        super.init();
        System.out.println("Ggg:init");
    }

    public void destroy(){
        super.destroy();
        System.out.println("Ggg:destroy");
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {


//                rs.setContentType("text/html");
//
//        String firstname = rq.getParameter("firstname");
//        String lastname = rq.getParameter("lastname");
//        RequestDispatcher rd = null;
//
//        String parmstr = "firstname=" + firstname + "&"
//                + "lastname=" + lastname;
//
//
//           rd = rq.getRequestDispatcher("/html/newIndex.html");
//        rd.forward(rq, rs);


//
        PrintWriter pw = rs.getWriter();
        pw.println("<html>" +
                "<body>" +
                "Ggg:service: " +
                rq.getMethod() +
                "<br>Ggg:getRemoteHost: " +
                rq.getRemoteHost() +
                "<br>Ggg:getServerName: " +
                rq.getServerName() +
                "<br>" + rq.getParameter("firstname") +
                "<br>" + rq.getParameter("lastname") +
                "</body>" +
                "</html>");
        pw.flush();
   pw.close();
        System.out.println("Ggg:service:" + rq.getMethod());



        //HttpClient
//        PrintWriter pw = rs.getWriter();
//        pw.println("<html>" +
//                "<body>" +
//                "Ggg:service: " +
//                rq.getMethod() +
//                "<br>Ggg:getRemoteHost: " +
//                rq.getRemoteHost() +
//                "<br>Ggg:getServerName: " +
//                rq.getServerName() +
//                "<br>" + rq.getParameter("firstname") +
//                "<br>" + rq.getParameter("lastname") +
//                "</body>" +
//                "</html>");
//        pw.flush();



    }

    protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException,IOException{
        PrintWriter pw=rs.getWriter();
        pw.println("<html>" +
                "<body>" +
                "Ggg:service: "+
                rq.getMethod()+
                "<br>Ggg:getRemoteHost: " +
                rq.getRemoteHost() +
                "<br>Ggg:getServerName: " +
                rq.getServerName() +
                "<br>" + rq.getParameter("firstname") +
                "<br>" + rq.getParameter("lastname") +
                "</body>" +
                "</html>");

        System.out.println("Ggg:service:"+rq.getMethod());
        pw.flush();
        pw.close();



        //HttpClient
//        PrintWriter pw = rs.getWriter();
//        pw.println("<html>" +
//                "<body>" +
//                "Ggg:service: " +
//                rq.getMethod() +
//                "<br>Ggg:getRemoteHost: " +
//                rq.getRemoteHost() +
//                "<br>Ggg:getServerName: " +
//                rq.getServerName() +
//                "<br>" + rq.getParameter("firstname") +
//                "<br>" + rq.getParameter("lastname") +
//                "</body>" +
//                "</html>");
//        pw.flush();

    }

}
