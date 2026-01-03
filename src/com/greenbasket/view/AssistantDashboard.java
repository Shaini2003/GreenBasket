// ==================== AssistantDashboard.java ====================
package com.greenbasket.view;

import com.greenbasket.controller.DataManager;
import com.greenbasket.model.Product;
import com.greenbasket.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AssistantDashboard extends JFrame {
    private DataManager dataManager;
    private User currentUser;
    private JTable productsTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbCategory;
    private JTextField txtSearch;
    private JButton btnSearch, btnReset, btnAddProduct, btnLogout;
    
    public AssistantDashboard() {
        dataManager = DataManager.getInstance();
        currentUser = dataManager.getCurrentUser();
        initComponents();
        loadProducts();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Sales Assistant Dashboard - Green Basket");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLayout(new BorderLayout(10, 10));
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(76, 175, 80));
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel lblWelcome = new JLabel("  🌿 Sales Assistant Dashboard");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 24));
        lblWelcome.setForeground(Color.WHITE);
        headerPanel.add(lblWelcome, BorderLayout.WEST);
        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);
        JLabel lblUser = new JLabel("Welcome, " + currentUser.getFullName() + "  ");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 14));
        lblUser.setForeground(Color.WHITE);
        userPanel.add(lblUser);
        
        btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(244, 67, 54));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> logout());
        userPanel.add(btnLogout);
        
        headerPanel.add(userPanel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);
        
        // Control Panel
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(Color.WHITE);
        controlPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10),
            BorderFactory.createTitledBorder("Product Controls")));
        controlPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(new Font("Arial", Font.BOLD, 12));
        controlPanel.add(lblCategory);
        
        cmbCategory = new JComboBox<>();
        cmbCategory.setPreferredSize(new Dimension(180, 30));
        cmbCategory.addItem("All Categories");
        for (String category : dataManager.getCategories()) {
            cmbCategory.addItem(category);
        }
        cmbCategory.addActionListener(e -> filterByCategory());
        controlPanel.add(cmbCategory);
        
        JLabel lblSearch = new JLabel("   Search:");
        lblSearch.setFont(new Font("Arial", Font.BOLD, 12));
        controlPanel.add(lblSearch);
        
        txtSearch = new JTextField(20);
        txtSearch.setPreferredSize(new Dimension(200, 30));
        controlPanel.add(txtSearch);
        
        btnSearch = createButton("Search", new Color(33, 150, 243));
        btnSearch.addActionListener(e -> searchProducts());
        controlPanel.add(btnSearch);
        
        btnReset = createButton("Reset", new Color(158, 158, 158));
        btnReset.addActionListener(e -> loadProducts());
        controlPanel.add(btnReset);
        
        btnAddProduct = createButton("+ Add Product", new Color(76, 175, 80));
        btnAddProduct.addActionListener(e -> openAddProductDialog());
        controlPanel.add(btnAddProduct);
        
        add(controlPanel, BorderLayout.CENTER);
        
        // Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        String[] columns = {"ID", "Product Name", "Category", "Supplier", 
                           "Price (Rs.)", "Stock", "Reorder Level", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        productsTable = new JTable(tableModel);
        productsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        productsTable.setRowHeight(25);
        productsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        productsTable.getTableHeader().setBackground(new Color(76, 175, 80));
        productsTable.getTableHeader().setForeground(Color.WHITE);
        productsTable.setSelectionBackground(new Color(200, 230, 201));
        
        JScrollPane scrollPane = new JScrollPane(productsTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Replace CENTER with this
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        footerPanel.setPreferredSize(new Dimension(1000, 30));
        JLabel lblFooter = new JLabel("© 2025 The Green Basket - Organic Grocery System");
        lblFooter.setFont(new Font("Arial", Font.PLAIN, 11));
        footerPanel.add(lblFooter);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 35));
        return btn;
    }
    
    private void loadProducts() {
        tableModel.setRowCount(0);
        List<Product> products = dataManager.getAllProducts();
        for (Product p : products) {
            String status = p.needsRestock() ? "⚠ Low Stock" : "✓ Available";
            tableModel.addRow(new Object[]{
                p.getProductId(),
                p.getItemName(),
                p.getCategory(),
                p.getSupplier(),
                String.format("%.2f", p.getPrice()),
                p.getStockQuantity(),
                p.getReorderLevel(),
                status
            });
        }
        cmbCategory.setSelectedIndex(0);
        txtSearch.setText("");
    }
    
    private void filterByCategory() {
        tableModel.setRowCount(0);
        String selectedCategory = (String) cmbCategory.getSelectedItem();
        
        List<Product> products;
        if (selectedCategory.equals("All Categories")) {
            products = dataManager.getAllProducts();
        } else {
            products = dataManager.searchProductsByCategory(selectedCategory);
        }
        
        for (Product p : products) {
            String status = p.needsRestock() ? "⚠ Low Stock" : "✓ Available";
            tableModel.addRow(new Object[]{
                p.getProductId(), p.getItemName(), p.getCategory(),
                p.getSupplier(), String.format("%.2f", p.getPrice()),
                p.getStockQuantity(), p.getReorderLevel(), status
            });
        }
    }
    
    private void searchProducts() {
        String searchText = txtSearch.getText().trim();
        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term",
                "Search", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        tableModel.setRowCount(0);
        List<Product> products = dataManager.searchProductsByName(searchText);
        
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No products found",
                "Search Results", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        for (Product p : products) {
            String status = p.needsRestock() ? "⚠ Low Stock" : "✓ Available";
            tableModel.addRow(new Object[]{
                p.getProductId(), p.getItemName(), p.getCategory(),
                p.getSupplier(), String.format("%.2f", p.getPrice()),
                p.getStockQuantity(), p.getReorderLevel(), status
            });
        }
    }
    
    private void openAddProductDialog() {
        JDialog dialog = new JDialog(this, "Add New Product", true);
        dialog.setSize(450, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblId = new JLabel("Product ID:");
        JTextField txtId = new JTextField(dataManager.generateNextProductId());
        txtId.setEditable(false);
        
        JLabel lblName = new JLabel("Product Name:");
        JTextField txtName = new JTextField();
        
        JLabel lblCategory = new JLabel("Category:");
        JComboBox<String> cmbCat = new JComboBox<>(new String[]{
            "Fresh Produce", "Dairy", "Beverages", "Snacks", 
            "Bakery", "Cleaning Supplies", "Other"
        });
        
        JLabel lblSupplier = new JLabel("Supplier:");
        JTextField txtSupplier = new JTextField();
        
        JLabel lblPrice = new JLabel("Price (Rs.):");
        JTextField txtPrice = new JTextField();
        
        JLabel lblStock = new JLabel("Stock Quantity:");
        JTextField txtStock = new JTextField();
        
        JLabel lblReorder = new JLabel("Reorder Level:");
        JTextField txtReorder = new JTextField();
        
        formPanel.add(lblId); formPanel.add(txtId);
        formPanel.add(lblName); formPanel.add(txtName);
        formPanel.add(lblCategory); formPanel.add(cmbCat);
        formPanel.add(lblSupplier); formPanel.add(txtSupplier);
        formPanel.add(lblPrice); formPanel.add(txtPrice);
        formPanel.add(lblStock); formPanel.add(txtStock);
        formPanel.add(lblReorder); formPanel.add(txtReorder);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnSave = createButton("Save", new Color(76, 175, 80));
        JButton btnCancel = createButton("Cancel", new Color(158, 158, 158));
        
        btnSave.addActionListener(e -> {
            try {
                String name = txtName.getText().trim();
                String supplier = txtSupplier.getText().trim();
                double price = Double.parseDouble(txtPrice.getText().trim());
                int stock = Integer.parseInt(txtStock.getText().trim());
                int reorder = Integer.parseInt(txtReorder.getText().trim());
                
                if (name.isEmpty() || supplier.isEmpty()) {
                    throw new IllegalArgumentException("All fields are required");
                }
                
                Product product = new Product(
                    txtId.getText(),
                    name,
                    (String) cmbCat.getSelectedItem(),
                    supplier,
                    price,
                    stock,
                    reorder
                );
                
                if (dataManager.addProduct(product)) {
                    JOptionPane.showMessageDialog(dialog, 
                        "Product added successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    loadProducts();
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, 
                        "Product ID already exists!", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, 
                    "Please enter valid numbers for price, stock, and reorder level", 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(dialog, 
                    ex.getMessage(), 
                    "Input Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Logout Confirmation",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginForm().setVisible(true);
        }
    }
}