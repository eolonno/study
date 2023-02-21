
import java.io.IOException;              // исключения ввода/вывода
import javax.servlet.*;                        // интерфейсы и классы общего типа
import javax.servlet.http.*;                // расширение javax.servlet  для http


import java.io.PrintWriter;
import java.io.IOException;              // исключения ввода/вывода
                                          // расширение javax.servlet  для http

public class Sss extends HttpServlet implements Servlet {
    public Sss() {
        super();
        System.out.println("Sss:constructor");
    }
    public void init(ServletConfig sc) throws ServletException {
        // инициализация сервлета
        super.init();
        System.out.println("Sss:init");
    }
    public void destroy() {
        //  перед уничтожением сервлета
        super.destroy();
        System.out.println("Sss:destroy");
    }
    protected void service(HttpServletRequest rq, HttpServletResponse rs)
            throws ServletException,  IOException {

        // обработка http-запроса
        System.out.println("Sss:service:"+rq.getMethod());
    }

    protected void doGet(HttpServletRequest rq, HttpServletResponse rs)
            throws ServletException, IOException {
        String parm = rq.getParameter("page");                           //    1
        System.out.println("Sss:doGet:page=" + parm);             //    2
        rs.setContentType("text/html");                                          //    3
        PrintWriter pw = rs.getWriter();                                         //    4
        pw.println("<html> "                                                            //    5
                +"<body> "                                                             //    6
                +"Hello from Servlet"                                           //    7
                +"<br>Sss:doGet:page=" + parm                       //   8
                +"</body>"                                                             //    9
                +"</html>");                                                           //   10
        pw.close();                                                                                //   11
    }



}
