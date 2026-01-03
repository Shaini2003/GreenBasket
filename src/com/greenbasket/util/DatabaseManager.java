// ==================== 5. DatabaseManager.java (Database Connection) ====================
package com.greenbasket.util;

import java.sql.*;

public class DatabaseManager {
    // ⚠️ IMPORTANT: Change these settings to match YOUR MySQL installation
    private static final String URL = "jdbc:mysql://localhost:3306/green_basket";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // ⚠️ PUT YOUR MYSQL PASSWORD HERE!
    
    private static Connection connection = null;
    
    // Get database connection (Singleton pattern)
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC Driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Establish connection
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database connected successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found!");
            System.err.println("Please add mysql-connector-java.jar to your project!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed!");
            System.err.println("Check: 1) MySQL is running, 2) Database exists, 3) Password is correct");
            e.printStackTrace();
        }
        return connection;
    }
    
    // Close connection
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Test connection
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Connection test successful!");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("❌ Connection test failed!");
            e.printStackTrace();
        }
        return false;
    }
    
    // Initialize database with tables (call this once)
    public static void initializeDatabase() {
        String createUsersTable = 
            "CREATE TABLE IF NOT EXISTS users (" +
            "user_id VARCHAR(20) PRIMARY KEY, " +
            "username VARCHAR(50) UNIQUE NOT NULL, " +
            "password VARCHAR(100) NOT NULL, " +
            "full_name VARCHAR(100) NOT NULL, " +
            "user_type VARCHAR(30) NOT NULL, " +
            "dept_section VARCHAR(100), " +
            "years_experience INT DEFAULT 0, " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
        
        String createProductsTable = 
            "CREATE TABLE IF NOT EXISTS products (" +
            "product_id VARCHAR(20) PRIMARY KEY, " +
            "item_name VARCHAR(100) NOT NULL, " +
            "category VARCHAR(50) NOT NULL, " +
            "supplier VARCHAR(100) NOT NULL, " +
            "price DECIMAL(10,2) NOT NULL, " +
            "stock_quantity INT NOT NULL DEFAULT 0, " +
            "reorder_level INT NOT NULL DEFAULT 0, " +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
            "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP)";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.executeUpdate(createUsersTable);
            stmt.executeUpdate(createProductsTable);
            System.out.println("✅ Database tables initialized!");
            
        } catch (SQLException e) {
            System.err.println("❌ Error initializing database tables!");
            e.printStackTrace();
        }
    }
}
