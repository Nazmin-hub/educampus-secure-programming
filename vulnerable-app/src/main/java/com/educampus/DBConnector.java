package com.educampus;
import java.sql.*;

public class DBConnector {
    // FLAW 6: Hardcoded plaintext credentials exposed via javap/strings
    private static final String URL = "jdbc:mysql://localhost:3306/educampus";
    private static final String USER = "db_admin";
    private static final String PASS = "SuperSecretAdminPass2026!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
