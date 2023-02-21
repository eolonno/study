import java.io.IOException; // ���������� �����/������
import java.io.PrintWriter;
import javax.servlet.*; // ���������� � ������ ������ ����
import javax.servlet.http.*; // ���������� javax.servlet ��� http

public class Sss extends HttpServlet implements Servlet {
	protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
			throws ServletException, IOException {
		String parm1 = rq.getParameter("name");
		String parm2 = rq.getParameter("surname"); 
		System.out.println("Sss:service:"+rq.getMethod());
		rs.setContentType("text/html"); 
		PrintWriter pw = rs.getWriter();
		pw.println("<html> "
			+"<body> "
			+"Hello from Servlet"
			+"<br>Sss:doGet: name=" + parm1
			+"<br>Sss:doGet: surname=" + parm2
			+"<br>Sss: service"
			+"<br>Sss:getMethod(): "+rq.getMethod()
			+"<br>Sss:getRemoteHost: "+rq.getRemoteHost() // 11
			+"<br>Sss:getServletPath: "+rq.getServletPath() // 12
			+"<br>Sss:getServerName: "+rq.getServerName() // 13
			+"<br>Sss:getServerPort: "+rq.getServerPort()
			+"<br>Sss:getContextPath: "+rq.getContextPath() // 14
			+"<br>Sss:getQueryString: "+rq.getQueryString()
			+"<br>Sss:URL: "+rq.getServerName()+rq.getServerPort()+rq.getContextPath()+rq.getServletPath()+"?"+rq.getQueryString()
			+"</body>"
			+"</html>");
		pw.close();
	} 
	
	protected void doPost(HttpServletRequest rq, HttpServletResponse rs)
			throws ServletException, IOException {
		String parm1 = rq.getParameter("name");
		String parm2 = rq.getParameter("surname"); 
		System.out.println("Sss:service:"+rq.getMethod());
		rs.setContentType("text/html"); 
		PrintWriter pw = rs.getWriter();
		pw.println("<html> "
			+"<body> "
			+"Hello from Servlet"
			+"<br>Sss:doGet: name=" + parm1
			+"<br>Sss:doGet: surname=" + parm2
			+"<br>Sss: service"
			+"<br>Sss:getMethod(): "+rq.getMethod()
			+"<br>Sss:getRemoteHost: "+rq.getRemoteHost() // 11
			+"<br>Sss:getServletPath: "+rq.getServletPath() // 12
			+"<br>Sss:getServerName: "+rq.getServerName() // 13
			+"<br>Sss:getServerPort: "+rq.getServerPort()
			+"<br>Sss:getContextPath: "+rq.getContextPath() // 14
			+"<br>Sss:URL: "+rq.getServerName()+rq.getServerPort()+rq.getContextPath()+rq.getServletPath()
			+"</body>"
			+"</html>");
		pw.close();
	}
	
}