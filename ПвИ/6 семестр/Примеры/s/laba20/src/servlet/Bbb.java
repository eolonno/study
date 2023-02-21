package servlet;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.microsoft.sqlserver.jdbc.*;

public class Bbb extends HttpServlet implements Servlet{
    protected static String SqlPersonName = "{call dbo.TestProc(?,?)}";

    protected void doGet(HttpServletRequest rq,
                         HttpServletResponse rs)
            throws ServletException, IOException {
        rs.setCharacterEncoding("CP1251");
        PrintWriter pw = rs.getWriter();
        String sample=rq.getParameter("sample");
        try {
            SQLServerDataSource ods = new SQLServerDataSource();
            ods.setServerName("localhost");
            ods.setDatabaseName("CarShop");
           // ods.setPortNumber(1433);
            ods.setUser("Vanya");
            ods.setPassword("6183");
            Connection conn = ods.getConnection();

            CallableStatement stm =
                    conn.prepareCall(SqlPersonName);
            stm.registerOutParameter(2,Types.INTEGER);
            stm.setString(1,sample);
            stm.execute();
            pw.println("name= "+stm.getInt(2));
            conn.close();
        }catch (SQLException e) {
            System.out.println("Bbb:doGet:SQLException:" + e);
        }
    }

}
