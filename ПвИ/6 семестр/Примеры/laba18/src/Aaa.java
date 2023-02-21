import java.io.*;        // исключения ввода/вывода   
import javax.servlet.*;            // интерфейсы и классы общего типа  
import javax.servlet.http.*;       // расширение javax.servlet для http 
import org.apache.commons.httpclient.*; 
import org.apache.commons.httpclient.methods.*;
import java.util.*;

public class Aaa extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest rq, HttpServletResponse rs)    
  	 throws ServletException, IOException { 
		System.out.println("Sss:doPost"); 
		HttpClient hc = new HttpClient();
		PostMethod pm = new PostMethod("http://localhost:48081" + rq.getContextPath() + "/Bbb");
		pm.addRequestHeader("AAAheader", "Value1");
		pm.addRequestHeader("AAAheader", "Value2");
		pm.addRequestHeader("AAAheader", "Value3");
		NameValuePair[] parms = { new NameValuePair("name", "Value4"),
								  new NameValuePair("name", "Value5"),
								  new NameValuePair("name", "Value6")};
		pm.addParameters(parms); 
		hc.executeMethod(pm);   
		
		rs.setContentType("text/html");   
		PrintWriter pw = rs.getWriter(); 
		pw.println("</br><hr></br><html><body><h3>headers from BBB in AAA</h3>");

		Header[] enhl = pm.getResponseHeaders();
		for(int i=0;i<enhl.length;i++) {
			pw.println("<br>" + enhl[i].getName() + ": " + enhl[i].getValue());
		}
		pw.println(pm.getResponseBodyAsString()); 
		pw.println("</body></html>");
		pw.close();
	}
}