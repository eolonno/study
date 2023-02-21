package context;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import com.microsoft.sqlserver.jdbc.SQLServerDriver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionCreation {
    protected static Connection init() throws SQLException {
        DriverManager.registerDriver(new SQLServerDriver());
        SQLServerDataSource dataSource = new SQLServerDataSource();
        dataSource.setServerName("localhost");
        dataSource.setDatabaseName("lab25");
        dataSource.setUser("jdbcTest");
        dataSource.setPassword("Pa$$w0rd");
        return dataSource.getConnection();
    }
}
