package org.example.SneakerNT.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    public static Connection getConnection()  {
        Connection c = null;
        String username = "sa";
        String password = "240906";
        String url = "jdbc:sqlserver://localhost:1433;databaseName=SneakerNT;user=sa;encrypt=false;trustServerCertificate=true;";
        try {
            c = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return c;
    }
    public static void closeConnection(Connection c)  {
        if (c != null) {
            try {
                c.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
