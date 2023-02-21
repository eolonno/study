package servlet;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.microsoft.sqlserver.jdbc.*;
@WebServlet(name = "Bbb", value = "/Bbb")
public class Bbb extends HttpServlet implements Servlet{
    protected static String GetCitiesWithPopulationGreaterThanSql = "{call dbo.GetUniversityCountWherePopulationGreaterThan(?,?)}";

    private Connection connection;
    private String URL = "jdbc:sqlserver://localhost;database=UniversityEF";


    protected void doGet(HttpServletRequest rq,
                         HttpServletResponse rs)
            throws ServletException, IOException {
        rs.setCharacterEncoding("CP1251");
        PrintWriter pw = rs.getWriter();

        try {
            DriverManager.registerDriver(new SQLServerDriver());
            Connection connection = DriverManager.getConnection(URL, "jdbcTest", "Pa$$w0rd");
            String population = null;
            if(rq.getParameter("population") != null)
                population =  rq.getParameter("population");
            CallableStatement stm =
                    connection.prepareCall(GetCitiesWithPopulationGreaterThanSql);
            stm.registerOutParameter(2, Types.INTEGER);
            stm.setString(1, population);
            stm.execute();
            pw.println("The number of cities with population greater than " + population + ": " + stm.getInt(2));
            connection.close();
        }catch (Exception e) {
            System.out.println("Bbb:doGet:SQLException:" + e);
        }
    }

}
