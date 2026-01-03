// ==================== ManagerDashboard.java ====================
package com.greenbasket.view;

import com.greenbasket.controller.DataManager;
import com.greenbasket.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ManagerDashboard extends JFrame {
    private DataManager dataManager;
    private User currentUser;
    private JTabbedPane tabbedPane;
    
    // Products Tab Components
    private JTable productsTable;
    private DefaultTableModel productsTableModel;
    
    // Users Tab Components
    private JTable usersTable;
    private DefaultTableModel usersTableModel;
    
    // Inventory Tab Components
    private JTable inventoryTable;
    private DefaultTableModel inventoryTableModel;
    
    public ManagerDashboard() {
        dataManager = DataManager.getInstance();
        currentUser = dataManager.getCurrentUser();
        initComponents();
        loadAllData();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Store Manager Dashboard - Green Basket");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLayout(new BorderLayout(10, 10));
        
        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Tabbed Pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 13));
        
        tabbedPane.addTab("📦 Products Management", createProductsPanel());
        tabbedPane.addTab("👥 User Management", createUsersPanel());
        tabbedPane.addTab("📊 Inventory Alerts", createInventoryPanel());
        tabbedPane.addTab("📈 Dashboard", createDashboardPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(240, 240, 240));
        footerPanel.setPreferredSize(new Dimension(1100, 30));
        JLabel lblFooter = new JLabel("© 2025 The Green Basket - Store Manager Portal");
        lblFooter.setFont(new Font("Arial", Font.PLAIN, 11));
        footerPanel.add(lblFooter);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(76, 175, 80));
        headerPanel.setPreferredSize(new Dimension(1100, 80));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel lblWelcome = new JLabel("  🌿 Store Manager Dashboard");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 26));
        lblWelcome.setForeground(Color.WHITE);
        headerPanel.add(lblWelcome, BorderLayout.WEST);
        
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 25));
        userPanel.setOpaque(false);
        
        JLabel lblUser = new JLabel("Manager: " + currentUser.getFullName());
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        lblUser.setForeground(Color.WHITE);
        userPanel.add(lblUser);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(244, 67, 54));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> logout());
        userPanel.add(btnLogout);
        
        headerPanel.add(userPanel, BorderLayout.EAST);
        return headerPanel;
    }
    
    // ==================== PRODUCTS PANEL ====================
    private JPanel createProductsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlPanel.setBackground(Color.WHITE);
        controlPanel.setBorder(BorderFactory.createTitledBorder("Product Actions"));
        
        JButton btnAdd = createButton("+ Add Product", new Color(76, 175, 80));
        btnAdd.addActionListener(e -> openAddProductDialog());
        
        JButton btnEdit = createButton("✏ Edit Product", new Color(33, 150, 243));
        btnEdit.addActionListener(e -> openEditProductDialog());
        
        JButton btnDelete = createButton("🗑 Delete Product", new Color(244, 67, 54));
        btnDelete.addActionListener(e -> deleteProduct());
        
        JButton btnRefresh = createButton("🔄 Refresh", new Color(158, 158, 158));
        btnRefresh.addActionListener(e -> loadProducts());
        
        controlPanel.add(btnAdd);
        controlPanel.add(btnEdit);
        controlPanel.add(btnDelete);
        controlPanel.add(btnRefresh);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Product Name", "Category", "Supplier", 
                           "Price (Rs.)", "Stock", "Reorder Level", "Status"};
        productsTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        productsTable = new JTable(productsTableModel);
        productsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        productsTable.setRowHeight(28);
        productsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        productsTable.getTableHeader().setBackground(new Color(76, 175, 80));
        productsTable.getTableHeader().setForeground(Color.WHITE);
        productsTable.setSelectionBackground(new Color(200, 230, 201));
        
        JScrollPane scrollPane = new JScrollPane(productsTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ==================== USERS PANEL ====================
    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlPanel.setBackground(Color.WHITE);
        controlPanel.setBorder(BorderFactory.createTitledBorder("User Actions"));
        
        JButton btnAddUser = createButton("+ Add Sales Assistant", new Color(76, 175, 80));
        btnAddUser.addActionListener(e -> openAddUserDialog());
        
        JButton btnRefresh = createButton("🔄 Refresh", new Color(158, 158, 158));
        btnRefresh.addActionListener(e -> loadUsers());
        
        controlPanel.add(btnAddUser);
        controlPanel.add(btnRefresh);
        
        panel.add(controlPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"User ID", "Username", "Full Name", "User Type", "Department/Section"};
        usersTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        usersTable = new JTable(usersTableModel);
        usersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        usersTable.setRowHeight(28);
        usersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        usersTable.getTableHeader().setBackground(new Color(33, 150, 243));
        usersTable.getTableHeader().setForeground(Color.WHITE);
        usersTable.setSelectionBackground(new Color(187, 222, 251));
        
        JScrollPane scrollPane = new JScrollPane(usersTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ==================== INVENTORY PANEL ====================
    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Alert Panel
        JPanel alertPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        alertPanel.setBackground(new Color(255, 235, 59));
        alertPanel.setBorder(BorderFactory.createLineBorder(new Color(255, 193, 7), 2));
        
        JLabel lblAlert = new JLabel("⚠ Products below reorder level - Immediate attention required!");
        lblAlert.setFont(new Font("Arial", Font.BOLD, 14));
        alertPanel.add(lblAlert);
        
        panel.add(alertPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Product ID", "Product Name", "Category", 
                           "Current Stock", "Reorder Level", "Deficit", "Supplier"};
        inventoryTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        inventoryTable = new JTable(inventoryTableModel);
        inventoryTable.setFont(new Font("Arial", Font.PLAIN, 12));
        inventoryTable.setRowHeight(28);
        inventoryTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        inventoryTable.getTableHeader().setBackground(new Color(255, 152, 0));
        inventoryTable.getTableHeader().setForeground(Color.WHITE);
        inventoryTable.setSelectionBackground(new Color(255, 224, 178));
        
        JScrollPane scrollPane = new JScrollPane(inventoryTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    // ==================== DASHBOARD PANEL ====================
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(245, 245, 245));
        
        panel.add(createStatCard("📦 Total Products", 
            String.valueOf(dataManager.getAllProducts().size()), 
            new Color(76, 175, 80)));
        
        panel.add(createStatCard("⚠ Low Stock Items", 
            String.valueOf(dataManager.getProductsNeedingRestock().size()), 
            new Color(255, 152, 0)));
        
        panel.add(createStatCard("👥 Total Users", 
            String.valueOf(dataManager.getAllUsers().size()), 
            new Color(33, 150, 243)));
        
        panel.add(createStatCard("📂 Categories", 
            String.valueOf(dataManager.getCategories().size()), 
            new Color(156, 39, 176)));
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 3),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(color);
        
        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Arial", Font.BOLD, 48));
        lblValue.setForeground(color);
        lblValue.setHorizontalAlignment(SwingConstants.CENTER);
        
        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        
        return card;
    }
    
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 38));
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        return btn;
    }
    
    // ==================== DATA LOADING ====================
    private void loadAllData() {
        loadProducts();
        loadUsers();
        loadInventoryAlerts();
    }
    
    private void loadProducts() {
        productsTableModel.setRowCount(0);
        List<Product> products = dataManager.getAllProducts();
        for (Product p : products) {
            String status = p.needsRestock() ? "⚠ Low Stock" : "✓ Available";
            productsTableModel.addRow(new Object[]{
                p.getProductId(), p.getItemName(), p.getCategory(),
                p.getSupplier(), String.format("%.2f", p.getPrice()),
                p.getStockQuantity(), p.getReorderLevel(), status
            });
        }
    }
    
    private void loadUsers() {
        usersTableModel.setRowCount(0);
        List<User> users = dataManager.getAllUsers();
        for (User u : users) {
            String deptSection = "";
            if (u instanceof StoreManager) {
                deptSection = ((StoreManager) u).getDepartment();
            } else if (u instanceof SalesAssistant) {
                deptSection = ((SalesAssistant) u).getAssignedSection();
            }
            usersTableModel.addRow(new Object[]{
                u.getUserId(), u.getUsername(), u.getFullName(),
                u.getUserType(), deptSection
            });
        }
    }
    
    private void loadInventoryAlerts() {
        inventoryTableModel.setRowCount(0);
        List<Product> lowStockProducts = dataManager.getProductsNeedingRestock();
        for (Product p : lowStockProducts) {
            int deficit = p.getReorderLevel() - p.getStockQuantity();
            inventoryTableModel.addRow(new Object[]{
                p.getProductId(), p.getItemName(), p.getCategory(),
                p.getStockQuantity(), p.getReorderLevel(), deficit, p.getSupplier()
            });
        }
    }
    
    // ==================== DIALOG METHODS ====================
    private void openAddProductDialog() {
        new AddEditProductDialog(this, null).setVisible(true);
        loadProducts();
        loadInventoryAlerts();
    }
    
    private void openEditProductDialog() {
        int selectedRow = productsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to edit",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String productId = (String) productsTableModel.getValueAt(selectedRow, 0);
        Product product = dataManager.getAllProducts().stream()
            .filter(p -> p.getProductId().equals(productId))
            .findFirst().orElse(null);
        
        if (product != null) {
            new AddEditProductDialog(this, product).setVisible(true);
            loadProducts();
            loadInventoryAlerts();
        }
    }
    
    private void deleteProduct() {
        int selectedRow = productsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String productId = (String) productsTableModel.getValueAt(selectedRow, 0);
        String productName = (String) productsTableModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete: " + productName + "?",
            "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (dataManager.deleteProduct(productId)) {
                JOptionPane.showMessageDialog(this, "Product deleted successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                loadProducts();
                loadInventoryAlerts();
            }
        }
    }
    
    private void openAddUserDialog() {
        new AddUserDialog(this).setVisible(true);
        loadUsers();
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Logout Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginForm().setVisible(true);
        }
    }
}