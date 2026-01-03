// ==================== 4. Product.java (Model) ====================
package com.greenbasket.model;

import java.io.Serializable;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String productId;
    private String itemName;
    private String category;
    private String supplier;
    private double price;
    private int stockQuantity;
    private int reorderLevel;
    
    public Product(String productId, String itemName, String category, 
                   String supplier, double price, int stockQuantity, int reorderLevel) {
        this.productId = productId;
        this.itemName = itemName;
        this.category = category;
        this.supplier = supplier;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.reorderLevel = reorderLevel;
    }
    
    // Getters and Setters
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { 
        this.stockQuantity = stockQuantity; 
    }
    
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { 
        this.reorderLevel = reorderLevel; 
    }
    
    public boolean needsRestock() {
        return stockQuantity <= reorderLevel;
    }
    
    public void updateStock(int quantity) {
        this.stockQuantity += quantity;
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (Rs. %.2f) [Stock: %d]", 
                           productId, itemName, price, stockQuantity);
    }
}
