import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;


public class Sss1 extends HttpServlet implements Servlet{

    public Sss1(){
        super();
        System.out.println("Sss1:constructor");
    }

    public void init(ServletConfig sc) throws ServletException{
        super.init();
        System.out.println("Sss1:init");
    }

    public void destroy(){
        super.destroy();
        System.out.println("Sss1:destroy");
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {
        System.out.println("Sss1:doGet");

        String parmstr="firstname=" + rq.getParameter("firstname") +"&"+
                "lastname="+rq.getParameter("lastname");

        rs.sendRedirect(rq.getContextPath()+"/GoGgg1?"+parmstr);

    }

    protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException,IOException{
        System.out.println("Sss1:doPost");

        String parmstr="firstname=" + rq.getParameter("firstname") +"&"+
                "lastname="+rq.getParameter("lastname");

        rs.sendRedirect(rq.getContextPath()+"/GoGgg1?"+parmstr);
    }

}
