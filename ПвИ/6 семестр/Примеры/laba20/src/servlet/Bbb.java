package servlet;
import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.microsoft.sqlserver.jdbc.*;

public class Bbb extends HttpServlet implements Servlet{
    protected static String SqlGetCars = "{call dbo.CountCar(?,?)}";

    private Connection connection;
    private String URL = "jdbc:sqlserver://localhost;database=CarShop";


    protected void doGet(HttpServletRequest rq,
                         HttpServletResponse rs)
            throws ServletException, IOException {
        rs.setCharacterEncoding("CP1251");
        PrintWriter pw = rs.getWriter();
        String car=rq.getParameter("car");
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(URL,"Ivan","6183");
            CallableStatement stm =
                    connection.prepareCall(SqlGetCars);
            stm.registerOutParameter(2,Types.INTEGER);
            stm.setString(1,car);
            stm.execute();
            pw.println("the number of cars is "+stm.getInt(2));
            connection.close();
        }catch (SQLException | ClassNotFoundException e) {
            System.out.println("Bbb:doGet:SQLException:" + e);
        }
    }

}
