package com.moviebooking;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/moviebooking?useSSL=false", // ✅ correct DB name
                    "root",   // ✅ your username
                    ""        // ✅ your password (empty for XAMPP)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
