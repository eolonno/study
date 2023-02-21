import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;
import org.apache.commons.httpclient.*;
import org.apache.commons.httpclient.methods.*;

public class Sss extends HttpServlet implements Servlet {

    public Sss() {
        super();
        System.out.println("Sss:constructor");
    }

    public void init(ServletConfig sc) throws ServletException {
        super.init();
        System.out.println("Sss:init");
    }

    public void destroy() {
        super.destroy();
        System.out.println("Sss:destroy");
    }

    protected void service(HttpServletRequest rq, HttpServletResponse rs) throws ServletException, IOException {

        if (rq.getMethod().equals("POST")) {
            this.doPost(rq, rs);
        }
       else if (rq.getMethod().equals("GET")) {
            this.doGet(rq, rs);
        }
       else  {
            super.service(rq, rs);
        }
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {


        //2 redirect get
        String firstname = rq.getParameter("firstname");
         String lastname = rq.getParameter("lastname");
        String parmstr = "firstname=" + firstname + "&"
              + "lastname=" + lastname;
         rs.sendRedirect(rq.getContextPath()+"/Ggg");


        //  1 forward Get
//        String firstname = rq.getParameter("firstname");
//        String lastname = rq.getParameter("lastname");
//        RequestDispatcher rd = null;
//
//        String parmstr = "firstname=" + firstname + "&"
//                + "lastname=" + lastname;
//        rd = rq.getRequestDispatcher("/Ggg?" + parmstr);
//        rd.forward(rq, rs);


        //httpClient

//        HttpClient hc=new HttpClient();
//        String parmstr="firstname=" + rq.getParameter("firstname") +"&"+
//                "lastname="+rq.getParameter("lastname");
//
//        GetMethod getMethod=new GetMethod("http://localhost:48081"+rq.getContextPath()+"/Ggg?"+parmstr);
//        hc.executeMethod(getMethod);
//
//        if(getMethod.getStatusCode()== HttpStatus.SC_OK)
//        {
//            int buf;
//            while((buf=getMethod.getResponseBodyAsStream().read())>0)
//            {
//                rs.getOutputStream().write(buf);
//            }
//            rs.getOutputStream().flush();
//        }
    }

    protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
            throws SecurityException, IOException, ServletException {


//2 redirect post

//        String firstname = rq.getParameter("firstname");
//        String lastname = rq.getParameter("lastname");
//        String parmstr = "firstname=" + firstname + "&"
//                + "lastname=" + lastname;
//        rs.sendRedirect(rq.getContextPath()+"/Ggg");


//1 forward post
//                String firstname          =  rq.getParameter("firstname");
//        String lastname           =  rq.getParameter("lastname");
//        String press                 =  rq.getParameter("press");
//        RequestDispatcher rd =  null;
//        String parmstr = "firstname=" + firstname + "&"
//                + "lastname=" + lastname;
//        rd = rq.getRequestDispatcher("/Ggg?" + parmstr);
//        rd.forward(rq, rs);


        //HttpClient

//        HttpClient hc = new HttpClient();
//        PostMethod postMethod = new PostMethod("http://localhost:48081" + rq.getContextPath() + "/Ggg");
//        NameValuePair[] parms = {new NameValuePair("firstname", rq.getParameter("firstname")),
//                new NameValuePair("lastname", rq.getParameter("lastname"))};
//        postMethod.addParameters(parms);
//        hc.executeMethod(postMethod);
//        if (postMethod.getStatusCode() == HttpStatus.SC_OK) {
//            int buf;
//            while ((buf = postMethod.getResponseBodyAsStream().read()) > 0) {
//                rs.getOutputStream().write(buf);
//            }
//            rs.getOutputStream().flush();
//        }
    }
}
