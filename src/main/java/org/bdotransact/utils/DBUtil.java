package org.bdotransact.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String DB_URL = "jdbc:oracle:thin:@18.219.29.63:1522:orcl19";
    private static final String DB_USERNAME = "EQUITABLE";
    private static final String DB_PASSWORD = "EQUITABLE";

    private static Connection connection = null;

    // Establishes DB connection
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load Oracle JDBC Driver
                Class.forName("oracle.jdbc.driver.OracleDriver");
                connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                System.out.println("Connected to Oracle Database successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Oracle JDBC Driver not found. Include it in your library path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Connection to Oracle DB failed.");
            e.printStackTrace();
        }
        return connection;
    }

    // Close DB connection
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Failed to close database connection.");
            e.printStackTrace();
        }
    }
}
