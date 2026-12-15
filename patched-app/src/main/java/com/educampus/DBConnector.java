package com.educampus;
import java.sql.*;

public class DBConnector {
    public static Connection getConnection() throws SQLException {
        String url = System.getenv("EDUCAMPUS_DB_URL");
        String user = System.getenv("EDUCAMPUS_DB_USER");
        String pass = System.getenv("EDUCAMPUS_DB_PASS");

        if (url == null || user == null || pass == null) {
            throw new IllegalStateException("Missing required DB environment variables.");
        }
        return DriverManager.getConnection(url, user, pass);
    }
}
