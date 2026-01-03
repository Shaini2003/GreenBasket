// ==================== 3. StoreManager.java (Inheritance) ====================
package com.greenbasket.model;

public class StoreManager extends User {
    private static final long serialVersionUID = 1L;
    private String department;
    private int yearsOfExperience;
    
    public StoreManager(String userId, String username, String password, 
                        String fullName, String department, int yearsOfExperience) {
        super(userId, username, password, fullName, "Store Manager");
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public int getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(int years) { this.yearsOfExperience = years; }
    
    @Override
    public boolean hasPermission(String permission) {
        return true; // Manager has all permissions
    }
}
