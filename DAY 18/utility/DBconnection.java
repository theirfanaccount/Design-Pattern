package com.irfan.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    private static final String URL = "jdbc:mysql://localhost:3306/my_restaurant";
    private static final String USERNAME = "root";

    // Runs once, when the class is first used
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DBconnection() {}

    // Returns a NEW open connection every time. The caller must close it.
    public static Connection getConnection() throws SQLException {
        String password = System.getenv("DB_PASSWORD");
        if (password == null) {
            throw new SQLException("Set the DB_PASSWORD environment variable first.");
        }
        return DriverManager.getConnection(URL, USERNAME, password);
    }
}
