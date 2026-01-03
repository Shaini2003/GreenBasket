// ==================== LoginForm.java ====================
package com.greenbasket.view;

import com.greenbasket.controller.DataManager;
import com.greenbasket.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;
    private JLabel lblTitle;
    private JLabel lblUsername;
    private JLabel lblPassword;
    
    public LoginForm() {
        initComponents();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Green Basket - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setResizable(false);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, 
                                    RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(76, 175, 80),
                    0, h, new Color(139, 195, 74));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(null);
        
        // Title
        lblTitle = new JLabel("🌿 THE GREEN BASKET");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(70, 30, 350, 40);
        mainPanel.add(lblTitle);
        
        JLabel lblSubtitle = new JLabel("Organic Grocery Management System");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.WHITE);
        lblSubtitle.setBounds(100, 70, 280, 20);
        mainPanel.add(lblSubtitle);
        
        // Login panel
        JPanel loginPanel = new JPanel();
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(76, 175, 80), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        loginPanel.setLayout(null);
        loginPanel.setBounds(50, 110, 350, 180);
        
        // Username
        lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        lblUsername.setBounds(20, 20, 100, 25);
        loginPanel.add(lblUsername);
        
        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 14));
        txtUsername.setBounds(20, 45, 310, 35);
        loginPanel.add(txtUsername);
        
        // Password
        lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        lblPassword.setBounds(20, 85, 100, 25);
        loginPanel.add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPassword.setBounds(20, 110, 310, 35);
        loginPanel.add(txtPassword);
        
        // Login button
        btnLogin = new JButton("LOGIN");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBackground(new Color(76, 175, 80));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBounds(160, 155, 90, 40);
        btnLogin.addActionListener(e -> performLogin());
        loginPanel.add(btnLogin);
        
        // Exit button
        btnExit = new JButton("EXIT");
        btnExit.setFont(new Font("Arial", Font.BOLD, 14));
        btnExit.setBackground(new Color(244, 67, 54));
        btnExit.setForeground(Color.WHITE);
        btnExit.setFocusPainted(false);
        btnExit.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnExit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnExit.setBounds(260, 155, 70, 40);
        btnExit.addActionListener(e -> System.exit(0));
        loginPanel.add(btnExit);
        
        mainPanel.add(loginPanel);
        
        // Enter key listener
        txtPassword.addActionListener(e -> performLogin());
        
        add(mainPanel);
    }
    
    private void performLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter both username and password",
                "Login Error",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DataManager dataManager = DataManager.getInstance();
        User user = dataManager.authenticateUser(username, password);
        
        if (user != null) {
            this.dispose();
            if (user.getUserType().equals("Store Manager")) {
                new ManagerDashboard().setVisible(true);
            } else {
                new AssistantDashboard().setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "Invalid username or password",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
        }
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}
