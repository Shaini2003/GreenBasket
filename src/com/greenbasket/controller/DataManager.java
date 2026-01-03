// ==================== 6. DataManager.java (Singleton Pattern) ====================
package com.greenbasket.controller;

import com.greenbasket.model.*;
import com.greenbasket.util.FileManager;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DataManager {
    private static DataManager instance;
    private List<User> users;
    private List<Product> products;
    private User currentUser;
    
    private DataManager() {
        users = FileManager.loadUsers();
        products = FileManager.loadProducts();
    }
    
    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }
    
    // User Management
    public User authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && 
                user.validateLogin(password)) {
                currentUser = user;
                return user;
            }
        }
        return null;
    }
    
    public boolean addUser(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                return false; // Username already exists
            }
        }
        users.add(user);
        FileManager.saveUsers(users);
        return true;
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    // Product Management
    public boolean addProduct(Product product) {
        for (Product p : products) {
            if (p.getProductId().equals(product.getProductId())) {
                return false; // Product ID already exists
            }
        }
        products.add(product);
        FileManager.saveProducts(products);
        return true;
    }
    
    public boolean updateProduct(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(updatedProduct.getProductId())) {
                products.set(i, updatedProduct);
                FileManager.saveProducts(products);
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteProduct(String productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        if (removed) {
            FileManager.saveProducts(products);
        }
        return removed;
    }
    
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
    
    public List<Product> searchProductsByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    
    public List<Product> searchProductsByName(String name) {
        return products.stream()
                .filter(p -> p.getItemName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<Product> getProductsNeedingRestock() {
        return products.stream()
                .filter(Product::needsRestock)
                .collect(Collectors.toList());
    }
    
    public List<String> getCategories() {
        return products.stream()
                .map(Product::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
    
    public String generateNextProductId() {
        int maxId = 0;
        for (Product p : products) {
            String id = p.getProductId().substring(1); // Remove 'P'
            try {
                int num = Integer.parseInt(id);
                if (num > maxId) maxId = num;
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("P%03d", maxId + 1);
    }
    
    public String generateNextUserId(String userType) {
        String prefix = userType.equals("Store Manager") ? "MGR" : "SA";
        int maxId = 0;
        for (User u : users) {
            if (u.getUserId().startsWith(prefix)) {
                String id = u.getUserId().substring(prefix.length());
                try {
                    int num = Integer.parseInt(id);
                    if (num > maxId) maxId = num;
                } catch (NumberFormatException e) {
                    // Skip invalid IDs
                }
            }
        }
        return String.format("%s%03d", prefix, maxId + 1);
    }
}