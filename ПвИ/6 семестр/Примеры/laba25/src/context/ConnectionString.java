package context;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import com.microsoft.sqlserver.jdbc.SQLServerException;

import java.sql.Connection;

public class ConnectionString {
    protected static Connection init() throws SQLServerException {
        SQLServerDataSource dataSource = new SQLServerDataSource();
        dataSource.setServerName("localhost");
        dataSource.setDatabaseName("JavaLast");
        dataSource.setPortNumber(1433);
        dataSource.setUser("Vanya");
        dataSource.setPassword("6183");
        return dataSource.getConnection();
    }
}
