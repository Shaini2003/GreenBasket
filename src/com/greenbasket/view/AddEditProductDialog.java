// ==================== AddEditProductDialog.java ====================
package com.greenbasket.view;

import com.greenbasket.controller.DataManager;
import com.greenbasket.model.Product;
import javax.swing.*;
import java.awt.*;

public class AddEditProductDialog extends JDialog {
    private DataManager dataManager;
    private Product existingProduct;
    private boolean isEditMode;
    
    private JTextField txtId, txtName, txtSupplier, txtPrice, txtStock, txtReorder;
    private JComboBox<String> cmbCategory;
    private JButton btnSave, btnCancel;
    
    public AddEditProductDialog(Frame parent, Product product) {
        super(parent, product == null ? "Add New Product" : "Edit Product", true);
        this.dataManager = DataManager.getInstance();
        this.existingProduct = product;
        this.isEditMode = (product != null);
        
        initComponents();
        if (isEditMode) {
            populateFields();
        }
        
        setLocationRelativeTo(parent);
    }
    
    private void initComponents() {
        setSize(500, 550);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(76, 175, 80));
        headerPanel.setPreferredSize(new Dimension(500, 60));
        
        JLabel lblHeader = new JLabel(isEditMode ? "  Edit Product Details" : "  Add New Product");
        lblHeader.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeader.setForeground(Color.WHITE);
        headerPanel.add(lblHeader);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 15, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        
        // Product ID
        JLabel lblId = new JLabel("Product ID:");
        lblId.setFont(new Font("Arial", Font.BOLD, 13));
        txtId = new JTextField();
        txtId.setFont(new Font("Arial", Font.PLAIN, 13));
        if (!isEditMode) {
            txtId.setText(dataManager.generateNextProductId());
            txtId.setEditable(false);
            txtId.setBackground(new Color(240, 240, 240));
        } else {
            txtId.setEditable(false);
            txtId.setBackground(new Color(240, 240, 240));
        }
        
        // Product Name
        JLabel lblName = new JLabel("Product Name:");
        lblName.setFont(new Font("Arial", Font.BOLD, 13));
        txtName = new JTextField();
        txtName.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Category
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(new Font("Arial", Font.BOLD, 13));
        cmbCategory = new JComboBox<>(new String[]{
            "Fresh Produce", "Dairy", "Beverages", "Bakery",
            "Snacks", "Cleaning Supplies", "Grains", "Herbs & Spices", "Other"
        });
        cmbCategory.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Supplier
        JLabel lblSupplier = new JLabel("Supplier:");
        lblSupplier.setFont(new Font("Arial", Font.BOLD, 13));
        txtSupplier = new JTextField();
        txtSupplier.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Price
        JLabel lblPrice = new JLabel("Price (Rs.):");
        lblPrice.setFont(new Font("Arial", Font.BOLD, 13));
        txtPrice = new JTextField();
        txtPrice.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Stock Quantity
        JLabel lblStock = new JLabel("Stock Quantity:");
        lblStock.setFont(new Font("Arial", Font.BOLD, 13));
        txtStock = new JTextField();
        txtStock.setFont(new Font("Arial", Font.PLAIN, 13));
        
        // Reorder Level
        JLabel lblReorder = new JLabel("Reorder Level:");
        lblReorder.setFont(new Font("Arial", Font.BOLD, 13));
        txtReorder = new JTextField();
        txtReorder.setFont(new Font("Arial", Font.PLAIN, 13));
        
        formPanel.add(lblId); formPanel.add(txtId);
        formPanel.add(lblName); formPanel.add(txtName);
        formPanel.add(lblCategory); formPanel.add(cmbCategory);
        formPanel.add(lblSupplier); formPanel.add(txtSupplier);
        formPanel.add(lblPrice); formPanel.add(txtPrice);
        formPanel.add(lblStock); formPanel.add(txtStock);
        formPanel.add(lblReorder); formPanel.add(txtReorder);
        
        add(formPanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        
        btnSave = new JButton(isEditMode ? "Update" : "Save");
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        btnSave.setBackground(new Color(76, 175, 80));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSave.setPreferredSize(new Dimension(120, 40));
        btnSave.addActionListener(e -> saveProduct());
        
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
    
    private void populateFields() {
        txtId.setText(existingProduct.getProductId());
        txtName.setText(existingProduct.getItemName());
        cmbCategory.setSelectedItem(existingProduct.getCategory());
        txtSupplier.setText(existingProduct.getSupplier());
        txtPrice.setText(String.valueOf(existingProduct.getPrice()));
        txtStock.setText(String.valueOf(existingProduct.getStockQuantity()));
        txtReorder.setText(String.valueOf(existingProduct.getReorderLevel()));
    }
    
    private void saveProduct() {
        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            String category = (String) cmbCategory.getSelectedItem();
            String supplier = txtSupplier.getText().trim();
            String priceText = txtPrice.getText().trim();
            String stockText = txtStock.getText().trim();
            String reorderText = txtReorder.getText().trim();
            
            // Validation
            if (name.isEmpty() || supplier.isEmpty() || 
                priceText.isEmpty() || stockText.isEmpty() || reorderText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "All fields are required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double price = Double.parseDouble(priceText);
            int stock = Integer.parseInt(stockText);
            int reorder = Integer.parseInt(reorderText);
            
            if (price <= 0 || stock < 0 || reorder < 0) {
                JOptionPane.showMessageDialog(this,
                    "Price must be positive, stock and reorder level cannot be negative!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Product product = new Product(id, name, category, supplier, 
                                         price, stock, reorder);
            
            boolean success;
            if (isEditMode) {
                success = dataManager.updateProduct(product);
                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Product updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                success = dataManager.addProduct(product);
                if (success) {
                    JOptionPane.showMessageDialog(this,
                        "Product added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Product ID already exists!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            if (success) {
                dispose();
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid numbers for Price, Stock, and Reorder Level!",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}

