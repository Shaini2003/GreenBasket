// ==================== 2. SalesAssistant.java (Inheritance) ====================
package com.greenbasket.model;

public class SalesAssistant extends User {
    private static final long serialVersionUID = 1L;
    private String assignedSection;
    
    public SalesAssistant(String userId, String username, String password, 
                          String fullName, String assignedSection) {
        super(userId, username, password, fullName, "Sales Assistant");
        this.assignedSection = assignedSection;
    }
    
    public String getAssignedSection() { return assignedSection; }
    public void setAssignedSection(String assignedSection) { 
        this.assignedSection = assignedSection; 
    }
    
    @Override
    public boolean hasPermission(String permission) {
        return permission.equals("VIEW_PRODUCTS") || 
               permission.equals("ADD_PRODUCTS") || 
               permission.equals("SEARCH_PRODUCTS");
    }
}