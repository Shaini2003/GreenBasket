// ==================== AddUserDialog.java ====================
package com.greenbasket.view;

import com.greenbasket.controller.DataManager;
import com.greenbasket.model.SalesAssistant;
import com.greenbasket.model.StoreManager;
import javax.swing.*;
import java.awt.*;

public class AddUserDialog extends JDialog {
    private DataManager dataManager;
    
    private JTextField txtUserId, txtUsername, txtPassword, txtFullName, txtDeptSection;
    private JComboBox<String> cmbUserType;
    private JButton btnSave, btnCancel;
    private JLabel lblDeptSection;
    
    public AddUserDialog(Frame parent) {
        super(parent, "Add New User", true);
        this.dataManager = DataManager.getInstance();
        
        initComponents();
        setLocationRelativeTo(parent);
    }
    
    private void initComponents() {
        setSize(500, 500);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(33, 150, 243));
        headerPanel.setPreferredSize(new Dimension(500, 60));
        
        JLabel lblHeader = new JLabel("  Create New User Account");
        lblHeader.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeader.setForeground(Color.WHITE);
        headerPanel.add(lblHeader);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 15, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        
        // User Type
        JLabel lblUserType = new JLabel("User Type:");
        lblUserType.setFont(new Font("Arial", Font.BOLD, 13));
        cmbUserType = new JComboBox<>(new String[]{"Sales Assistant", "Store Manager"});
        cmbUserType.setFont(new Font("Arial", Font.PLAIN, 13));
        cmbUserType.addActionListener(e -> updateUserIdAndLabel());
        
        // User ID
        JLabel lblUserId = new JLabel("User ID:");
        lblUserId.setFont(new Font("Arial", Font.BOLD, 13));
        txtUserId = new JTextField();
        txtUserId.setFont(new Font("Arial", Font.PLAIN, 13));
        txtUserId.setEditable(false);
        txtUserId.setBackground(new Color(240, 240, 240));
        txtUserId.setText(dataManager.generateNextUserId("Sales Assistant"));
        
        // Username
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.BOLD, 13));
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.BOLD, 13));
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Full Name
        JLabel lblFullName = new JLabel("Full Name:");
        lblFullName.setFont(new Font("Arial", Font.BOLD, 13));
        txtFullName = new JTextField();
        txtFullName.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Department/Section
        lblDeptSection = new JLabel("Assigned Section:");
        lblDeptSection.setFont(new Font("Arial", Font.BOLD, 13));
        txtDeptSection = new JTextField();
        txtDeptSection.setFont(new Font("Arial", Font.PLAIN, 13));
        
        formPanel.add(lblUserType); formPanel.add(cmbUserType);
        formPanel.add(lblUserId); formPanel.add(txtUserId);
        formPanel.add(lblUsername); formPanel.add(txtUsername);
        formPanel.add(lblPassword); formPanel.add(txtPassword);
        formPanel.add(lblFullName); formPanel.add(txtFullName);
        formPanel.add(lblDeptSection); formPanel.add(txtDeptSection);
        
        add(formPanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        
        btnSave = new JButton("Create User");
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.setBackground(new Color(33, 150, 243));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSave.setPreferredSize(new Dimension(140, 40));
        btnSave.addActionListener(e -> saveUser());
        
        btnCancel = new JButton("Cancel");
        btnCancel.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancel.setBackground(new Color(158, 158, 158));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancel.setPreferredSize(new Dimension(120, 40));
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void updateUserIdAndLabel() {
        String userType = (String) cmbUserType.getSelectedItem();
        txtUserId.setText(dataManager.generateNextUserId(userType));
        
        if (userType.equals("Store Manager")) {
            lblDeptSection.setText("Department:");
        } else {
            lblDeptSection.setText("Assigned Section:");
        }
    }
    
    private void saveUser() {
        try {
            String userType = (String) cmbUserType.getSelectedItem();
            String userId = txtUserId.getText().trim();
            String username = txtUsername.getText().trim();
            String password = txtPassword.getText().trim();
            String fullName = txtFullName.getText().trim();
            String deptSection = txtDeptSection.getText().trim();
            
            // Validation
            if (username.isEmpty() || password.isEmpty() || 
                fullName.isEmpty() || deptSection.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "All fields are required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (username.length() < 4) {
                JOptionPane.showMessageDialog(this,
                    "Username must be at least 4 characters!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (password.length() < 6) {
                JOptionPane.showMessageDialog(this,
                    "Password must be at least 6 characters!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            boolean success;
            if (userType.equals("Store Manager")) {
                StoreManager manager = new StoreManager(userId, username, password,
                    fullName, deptSection, 0);
                success = dataManager.addUser(manager);
            } else {
                SalesAssistant assistant = new SalesAssistant(userId, username,
                    password, fullName, deptSection);
                success = dataManager.addUser(assistant);
            }
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "User created successfully!\n" +
                    "Username: " + username + "\n" +
                    "Password: " + password + "\n\n" +
                    "Please save these credentials!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Username already exists! Please choose a different username.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Error creating user: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}