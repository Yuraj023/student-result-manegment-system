package com.yuvi.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // Update with your DB credentials
    private static final String URL = "jdbc:mysql://localhost:3306/srms?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";            // your DB user
    private static final String PASS = "yuraj122";       // your DB password

    public static Connection getConnection() throws SQLException {
        try {
            // Explicitly load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found!", e);
        }

        return DriverManager.getConnection(URL, USER, PASS);
    }
}
