package servlet;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import com.microsoft.sqlserver.jdbc.SQLServerDriver;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.microsoft.sqlserver.jdbc.*;

@WebServlet(name = "Aaa", value = "/Aaa")
public class Aaa extends HttpServlet implements Servlet{
    protected static String UniversityQuery = "SELECT [UniversityId], [Name], [Address] FROM [UniversityEF].[dbo].[University]";

    private String URL = "jdbc:sqlserver://localhost;database=UniversityEF";


    protected void doGet(HttpServletRequest rq,
                         HttpServletResponse rs)
            throws ServletException, IOException {
        rs.setCharacterEncoding("CP1251");
        PrintWriter pw = rs.getWriter();

        try {
            DriverManager.registerDriver(new SQLServerDriver());
            Connection connection = DriverManager.getConnection(URL, "jdbcTest", "Pa$$w0rd");
            String id = null;
            if(rq.getParameter("id") != null)
                id =  rq.getParameter("id");
            PreparedStatement stm =
                    connection.prepareStatement(UniversityQuery);
            //stm.setString(1, id != null ? id : "20");
            ResultSet rss = stm.executeQuery();

            pw.println("<table>");
            while (rss.next()) {
                pw.println("<tr>"+"<td>"+rss.getString(1)+"</td>"
                        +"<td>"+rss.getString(2)+"</td>"
                        +"<td>"+ rss.getString(3)+"</td>"
                        +"</tr>");

            }
            pw.println("</table>");
            connection.close();
        }catch (Exception e) {
            System.out.println("Aaa:doGet:SQLException:" + e);
        }
    }

}
