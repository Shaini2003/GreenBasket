// ==================== 5. FileManager.java (Utility Class) ====================
package com.greenbasket.util;

import com.greenbasket.model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String USERS_FILE = "users.dat";
    private static final String PRODUCTS_FILE = "products.dat";
    
    // Save users to file
    public static void saveUsers(List<User> users) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            System.err.println("Error saving users: " + e.getMessage());
        }
    }
    
    // Load users from file
    @SuppressWarnings("unchecked")
    public static List<User> loadUsers() {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return initializeDefaultUsers();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(USERS_FILE))) {
            return (List<User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading users: " + e.getMessage());
            return initializeDefaultUsers();
        }
    }
    
    // Save products to file
    public static void saveProducts(List<Product> products) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(PRODUCTS_FILE))) {
            oos.writeObject(products);
        } catch (IOException e) {
            System.err.println("Error saving products: " + e.getMessage());
        }
    }
    
    // Load products from file
    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts() {
        File file = new File(PRODUCTS_FILE);
        if (!file.exists()) {
            return initializeDefaultProducts();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(PRODUCTS_FILE))) {
            return (List<Product>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading products: " + e.getMessage());
            return initializeDefaultProducts();
        }
    }
    
    // Initialize default users
    private static List<User> initializeDefaultUsers() {
        List<User> users = new ArrayList<>();
        users.add(new StoreManager("MGR001", "manager", "manager123", 
                                   "John Smith", "Operations", 5));
        users.add(new SalesAssistant("SA001", "assistant", "assist123", 
                                     "Mary Johnson", "Fresh Produce"));
        return users;
    }
    
    // Initialize default products
    private static List<Product> initializeDefaultProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("P001", "Organic Apples", "Fresh Produce", 
                                "Green Farms", 350.00, 50, 10));
        products.add(new Product("P002", "Organic Milk", "Dairy", 
                                "Fresh Dairy Co", 420.00, 30, 8));
        products.add(new Product("P003", "Whole Grain Bread", "Bakery", 
                                "Healthy Bakehouse", 280.00, 25, 5));
        products.add(new Product("P004", "Herbal Tea", "Beverages", 
                                "Nature's Best", 650.00, 40, 10));
        products.add(new Product("P005", "Eco Cleaning Spray", "Cleaning Supplies", 
                                "Green Clean", 580.00, 20, 5));
        return products;
    }
}
