import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class Aaa extends HttpServlet implements Servlet {

    public Aaa()
    {
        super();
        System.out.println("Aaa:constructor");
    }

    public void init(ServletConfig sc) throws ServletException
    {
        init();
        System.out.println("Aaa:init");
    }

    public void destroy(){
        super.destroy();
        System.out.println("Aaa:destroy");
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {
        System.out.println("Aaa:doGet");
        RequestDispatcher rd=rq.getRequestDispatcher("html/forward.html");
        rd.forward(rq,rs);
    }
}
