import java.io.*;        // исключения ввода/вывода   
import javax.servlet.*;            // интерфейсы и классы общего типа  
import javax.servlet.http.*;       // расширение javax.servlet для http 
import java.util.*;

public class Bbb extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest rq, HttpServletResponse rs)    
  	 throws ServletException, IOException { 
		String s;
		rs.setContentType("text/html");
		rs.addHeader("BBBheader", "Value7");
		rs.addHeader("BBBheader", "Value8");
		PrintWriter pw = rs.getWriter();
		Enumeration enh = rq.getHeaderNames();  
		pw.println("</br><hr></br><h3>headers from AAA</h3>");
		while (enh.hasMoreElements()) {    
			s = (String)enh.nextElement();
			pw.println("<br>" + s + " = ");
			Enumeration enhel = rq.getHeaders(s); 
			while (enhel.hasMoreElements())
				pw.print((String)enhel.nextElement() + " ");
		}
		enh = rq.getParameterNames();
		pw.println("</br><hr></br><h3>parameters from AAA<h3></br>");
		while (enh.hasMoreElements()) { 
			s = (String)enh.nextElement();
			pw.println("<br>" + s + " = ");
			String[] enhel = rq.getParameterValues(s);
			for(int i =0; i< enhel.length;i++)
				pw.print(enhel[i] + " ");
		}
		pw.close();   
	}
}