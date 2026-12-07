
package com.irfan.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    private static final String URL = "jdbc:mysql://localhost:3306/my_restaurant";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Your_pass";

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
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}









//package com.irfan.utility;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class DBconnection {
//	 private static String URL = "jdbc:mysql://localhost:3306/my_restaurant";
//	 private static String USERNAME = "root";
//	 private static String PASSWORD = "Root@1234";
//	 private static Connection connection;
//	
//	public static Connection getConnection() {
//		
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
//		} 
//		catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		}
//		catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return connection;
//
//	}
//}
