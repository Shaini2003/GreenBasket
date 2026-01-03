// ==================== 6. DatabaseDataManager.java (CRUD Operations) ====================
package com.greenbasket.controller;

import com.greenbasket.model.*;
import com.greenbasket.util.DatabaseManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseDataManager {
    private static DatabaseDataManager instance;
    private User currentUser;
    
    private DatabaseDataManager() {
        // Test connection on startup
        if (DatabaseManager.testConnection()) {
            System.out.println("✅ DatabaseDataManager initialized successfully!");
        } else {
            System.err.println("⚠️ Warning: Database connection failed!");
        }
    }
    
    public static DatabaseDataManager getInstance() {
        if (instance == null) {
            instance = new DatabaseDataManager();
        }
        return instance;
    }
    
    // ========== USER AUTHENTICATION ==========
    
    public User authenticateUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String userType = rs.getString("user_type");
                
                if (userType.equals("Store Manager")) {
                    currentUser = new StoreManager(
                        rs.getString("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("dept_section"),
                        rs.getInt("years_experience")
                    );
                } else {
                    currentUser = new SalesAssistant(
                        rs.getString("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("dept_section")
                    );
                }
                System.out.println("✅ User authenticated: " + currentUser.getFullName());
                return currentUser;
            }
        } catch (SQLException e) {
            System.err.println("❌ Authentication error!");
            e.printStackTrace();
        }
        return null;
    }
    
    // ========== USER MANAGEMENT ==========
    
    public boolean addUser(User user) {
        String sql = "INSERT INTO users (user_id, username, password, full_name, " +
                    "user_type, dept_section, years_experience) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getUserId());
            pstmt.setString(2, user.getUsername());
            pstmt.setString(3, user.getPassword());
            pstmt.setString(4, user.getFullName());
            pstmt.setString(5, user.getUserType());
            
            if (user instanceof StoreManager) {
                StoreManager manager = (StoreManager) user;
                pstmt.setString(6, manager.getDepartment());
                pstmt.setInt(7, manager.getYearsOfExperience());
            } else if (user instanceof SalesAssistant) {
                SalesAssistant assistant = (SalesAssistant) user;
                pstmt.setString(6, assistant.getAssignedSection());
                pstmt.setInt(7, 0);
            }
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ User added: " + user.getUsername());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error adding user!");
            e.printStackTrace();
        }
        return false;
    }
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY user_type, full_name";
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String userType = rs.getString("user_type");
                User user;
                
                if (userType.equals("Store Manager")) {
                    user = new StoreManager(
                        rs.getString("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("dept_section"),
                        rs.getInt("years_experience")
                    );
                } else {
                    user = new SalesAssistant(
                        rs.getString("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("dept_section")
                    );
                }
                users.add(user);
            }
            System.out.println("✅ Loaded " + users.size() + " users");
        } catch (SQLException e) {
            System.err.println("❌ Error loading users!");
            e.printStackTrace();
        }
        return users;
    }
    
    // ========== PRODUCT MANAGEMENT ==========
    
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO products (product_id, item_name, category, supplier, " +
                    "price, stock_quantity, reorder_level) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, product.getProductId());
            pstmt.setString(2, product.getItemName());
            pstmt.setString(3, product.getCategory());
            pstmt.setString(4, product.getSupplier());
            pstmt.setDouble(5, product.getPrice());
            pstmt.setInt(6, product.getStockQuantity());
            pstmt.setInt(7, product.getReorderLevel());
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Product added: " + product.getItemName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error adding product!");
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean updateProduct(Product product) {
        String sql = "UPDATE products SET item_name = ?, category = ?, supplier = ?, " +
                    "price = ?, stock_quantity = ?, reorder_level = ? WHERE product_id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, product.getItemName());
            pstmt.setString(2, product.getCategory());
            pstmt.setString(3, product.getSupplier());
            pstmt.setDouble(4, product.getPrice());
            pstmt.setInt(5, product.getStockQuantity());
            pstmt.setInt(6, product.getReorderLevel());
            pstmt.setString(7, product.getProductId());
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Product updated: " + product.getItemName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error updating product!");
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean deleteProduct(String productId) {
        String sql = "DELETE FROM products WHERE product_id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, productId);
            int result = pstmt.executeUpdate();
            if (result > 0) {
                System.out.println("✅ Product deleted: " + productId);
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Error deleting product!");
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY category, item_name";
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getString("product_id"),
                    rs.getString("item_name"),
                    rs.getString("category"),
                    rs.getString("supplier"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"),
                    rs.getInt("reorder_level")
                );
                products.add(product);
            }
            System.out.println("✅ Loaded " + products.size() + " products");
        } catch (SQLException e) {
            System.err.println("❌ Error loading products!");
            e.printStackTrace();
        }
        return products;
    }
    
    public List<Product> searchProductsByCategory(String category) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE category = ? ORDER BY item_name";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, category);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getString("product_id"),
                    rs.getString("item_name"),
                    rs.getString("category"),
                    rs.getString("supplier"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"),
                    rs.getInt("reorder_level")
                );
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error searching products by category!");
            e.printStackTrace();
        }
        return products;
    }
    
    public List<Product> searchProductsByName(String name) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE item_name LIKE ? ORDER BY item_name";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getString("product_id"),
                    rs.getString("item_name"),
                    rs.getString("category"),
                    rs.getString("supplier"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"),
                    rs.getInt("reorder_level")
                );
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error searching products by name!");
            e.printStackTrace();
        }
        return products;
    }
    
    public List<Product> getProductsNeedingRestock() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE stock_quantity <= reorder_level ORDER BY stock_quantity";
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getString("product_id"),
                    rs.getString("item_name"),
                    rs.getString("category"),
                    rs.getString("supplier"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"),
                    rs.getInt("reorder_level")
                );
                products.add(product);
            }
            System.out.println("⚠️ " + products.size() + " products need restocking");
        } catch (SQLException e) {
            System.err.println("❌ Error getting restock alerts!");
            e.printStackTrace();
        }
        return products;
    }
    
    public List<String> getCategories() {
        List<String> categories = new ArrayList<>();
        String sql = "SELECT DISTINCT category FROM products ORDER BY category";
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
        } catch (SQLException e) {
            System.err.println("❌ Error getting categories!");
            e.printStackTrace();
        }
        return categories;
    }
    
    // ========== ID GENERATION ==========
    
    public String generateNextProductId() {
        String sql = "SELECT product_id FROM products ORDER BY product_id DESC LIMIT 1";
        
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                String lastId = rs.getString("product_id");
                int num = Integer.parseInt(lastId.substring(1)) + 1;
                return String.format("P%03d", num);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error generating product ID!");
            e.printStackTrace();
        }
        return "P001";
    }
    
    public String generateNextUserId(String userType) {
        String prefix = userType.equals("Store Manager") ? "MGR" : "SA";
        String sql = "SELECT user_id FROM users WHERE user_id LIKE ? ORDER BY user_id DESC LIMIT 1";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, prefix + "%");
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String lastId = rs.getString("user_id");
                int num = Integer.parseInt(lastId.substring(prefix.length())) + 1;
                return String.format("%s%03d", prefix, num);
            }
        } catch (SQLException e) {
            System.err.println("❌ Error generating user ID!");
            e.printStackTrace();
        }
        return prefix + "001";
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
}
