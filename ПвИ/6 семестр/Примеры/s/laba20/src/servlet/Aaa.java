package servlet;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
//import com.microsoft.sqlserver.jdbc.*;


public class Aaa extends HttpServlet implements Servlet{
    protected static String SqlPersonBrw = "select id, brand, cost from Car where brand=?";

    protected void doGet(HttpServletRequest rq,
                         HttpServletResponse rs)
            throws ServletException, IOException {
        rs.setCharacterEncoding("CP1251");
        PrintWriter pw = rs.getWriter();
        try {
            SQLServerDataSource ods = new SQLServerDataSource();
            ods.setServerName("localhost");
            ods.setDatabaseName("CarShop");
          //  ods.setPortNumber(1433);
            ods.setUser("Vanya");
            ods.setPassword("6183");
            Connection conn = ods.getConnection();
            PreparedStatement stm =
                    conn.prepareStatement(SqlPersonBrw);
            stm.setString(1, "audi");
            ResultSet rss = stm.executeQuery( );
            pw.println("<table>");
            while (rss.next()) {
                pw.println("<tr>"+"<td>"+rss.getString(0)+"</td>"
                        +"<td>"+rss.getString(1)+"</td>"
                        +"<td>"+ rss.getString(2)+"</td>"
                        +"</tr>");
            }
            pw.println("</table>");
            conn.close();
        }catch (SQLException e) {
            System.out.println("Aaa:doGet:SQLException:" + e);
        }
    }

}
