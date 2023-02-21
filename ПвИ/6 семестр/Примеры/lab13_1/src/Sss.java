import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpState;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.methods.PostMethod;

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
            throws SecurityException, IOException, ServletException {
        System.out.println("Sss:doGet");

//        String parmstr="firstname=" + rq.getParameter("firstname") +"&"+
//                "lastname="+rq.getParameter("lastname");
//
//        RequestDispatcher rd=rq.getRequestDispatcher("/GoGgg?"+parmstr);
//        rd.forward(rq,rs);

        HttpClient hc=new HttpClient();
        String parmstr="firstname=" + rq.getParameter("firstname") +"&"+
                "lastname="+rq.getParameter("lastname");

        GetMethod getMethod=new GetMethod("http://localhost:8081"+rq.getContextPath()+"/GoGgg?"+parmstr);
        hc.executeMethod(getMethod);

        if(getMethod.getStatusCode()== HttpStatus.SC_OK)
        {
            int buf;
            while((buf=getMethod.getResponseBodyAsStream().read())>0)
            {
                rs.getOutputStream().write(buf);
            }
            rs.getOutputStream().flush();
        }
    }

    protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {
        System.out.println("Sss:doPost");

//        RequestDispatcher rd=rq.getRequestDispatcher("/GoGgg?"+"firstname="+rq.getParameter("firstname")+
//                "lastname"+rq.getParameter("lastname"));
//        rd.forward(rq,rs);
//        System.out.println("Sss:service:"+rq.getMethod());

        HttpClient hc=new HttpClient();
        PostMethod postMethod=new PostMethod("http://localhost:8081"+rq.getContextPath()+"/GoGgg");
        NameValuePair[] parms = { new NameValuePair("firstname", rq.getParameter("firstname")),
                new NameValuePair("lastname", rq.getParameter("lastname"))};
        postMethod.addParameters(parms);
        hc.executeMethod(postMethod);
        if(postMethod.getStatusCode()== HttpStatus.SC_OK)
        {
            int buf;
            while((buf=postMethod.getResponseBodyAsStream().read())>0)
            {
                rs.getOutputStream().write(buf);
            }
            rs.getOutputStream().flush();
        }
    }

}
