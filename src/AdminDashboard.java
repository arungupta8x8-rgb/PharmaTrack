import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * AdminDashboard.java
 * 
 * This class represents the main dashboard for admin users.
 * It provides access to all admin features through buttons.
 * 
 * Purpose:
 * - Serve as the central hub for admin operations
 * - Provide navigation to all admin features
 * - Allow logout to return to main page
 * 
 * Admin Features Available:
 * - Add Medicine
 * - View Medicines
 * - Search Medicine
 * - Update Stock
 * - Billing
 * - View Bills
 * - Sales Report
 * - Register Employee
 * - Logout
 */

public class AdminDashboard extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JButton addMedicineButton;
    private JButton viewMedicinesButton;
    private JButton searchMedicineButton;
    private JButton updateStockButton;
    private JButton billingButton;
    private JButton viewBillsButton;
    private JButton salesReportButton;
    private JButton registerEmployeeButton;
    private JButton logoutButton;
    
    /**
     * Constructor to initialize the admin dashboard.
     * Sets up the frame, adds components, and configures the layout.
     */
    public AdminDashboard() {
        // Set frame properties
        setTitle("Admin Dashboard - PharmaTrack");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null); // Center the window
        
        // Set background color
        getContentPane().setBackground(new Color(224, 242, 241));
        
        // Initialize components
        initializeComponents();
        
        // Add components to frame
        addComponents();
        
        // Make frame visible
        setVisible(true);
    }
    
    /**
     * This method initializes all GUI components.
     * Creates buttons for all admin features with consistent styling.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create Add Medicine button
        addMedicineButton = new JButton("Add Medicine");
        addMedicineButton.setFont(new Font("Arial", Font.BOLD, 14));
        addMedicineButton.setBackground(new Color(0, 150, 136));
        addMedicineButton.setForeground(Color.WHITE);
        addMedicineButton.setFocusPainted(false);
        addMedicineButton.addActionListener(this);
        
        // Create View Medicines button
        viewMedicinesButton = new JButton("View Medicines");
        viewMedicinesButton.setFont(new Font("Arial", Font.BOLD, 14));
        viewMedicinesButton.setBackground(new Color(0, 150, 136));
        viewMedicinesButton.setForeground(Color.WHITE);
        viewMedicinesButton.setFocusPainted(false);
        viewMedicinesButton.addActionListener(this);
        
        // Create Search Medicine button
        searchMedicineButton = new JButton("Search Medicine");
        searchMedicineButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchMedicineButton.setBackground(new Color(0, 150, 136));
        searchMedicineButton.setForeground(Color.WHITE);
        searchMedicineButton.setFocusPainted(false);
        searchMedicineButton.addActionListener(this);
        
        // Create Update Stock button
        updateStockButton = new JButton("Update Stock");
        updateStockButton.setFont(new Font("Arial", Font.BOLD, 14));
        updateStockButton.setBackground(new Color(0, 150, 136));
        updateStockButton.setForeground(Color.WHITE);
        updateStockButton.setFocusPainted(false);
        updateStockButton.addActionListener(this);
        
        // Create Billing button
        billingButton = new JButton("Billing");
        billingButton.setFont(new Font("Arial", Font.BOLD, 14));
        billingButton.setBackground(new Color(0, 150, 136));
        billingButton.setForeground(Color.WHITE);
        billingButton.setFocusPainted(false);
        billingButton.addActionListener(this);
        
        // Create View Bills button
        viewBillsButton = new JButton("View Bills");
        viewBillsButton.setFont(new Font("Arial", Font.BOLD, 14));
        viewBillsButton.setBackground(new Color(0, 150, 136));
        viewBillsButton.setForeground(Color.WHITE);
        viewBillsButton.setFocusPainted(false);
        viewBillsButton.addActionListener(this);
        
        // Create Sales Report button
        salesReportButton = new JButton("Sales Report");
        salesReportButton.setFont(new Font("Arial", Font.BOLD, 14));
        salesReportButton.setBackground(new Color(0, 150, 136));
        salesReportButton.setForeground(Color.WHITE);
        salesReportButton.setFocusPainted(false);
        salesReportButton.addActionListener(this);
        
        // Create Register Employee button
        registerEmployeeButton = new JButton("Register Employee");
        registerEmployeeButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerEmployeeButton.setBackground(new Color(0, 150, 136));
        registerEmployeeButton.setForeground(Color.WHITE);
        registerEmployeeButton.setFocusPainted(false);
        registerEmployeeButton.addActionListener(this);
        
        // Create Logout button
        logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setBackground(new Color(183, 28, 28));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(this);
    }
    
    /**
     * This method adds all components to the frame with manual positioning.
     * Uses setBounds() to position each component in a grid-like layout.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(130, 30, 240, 40);
        add(titleLabel);
        
        // Position buttons in two columns
        // First column
        addMedicineButton.setBounds(50, 100, 180, 40);
        add(addMedicineButton);
        
        viewMedicinesButton.setBounds(50, 150, 180, 40);
        add(viewMedicinesButton);
        
        searchMedicineButton.setBounds(50, 200, 180, 40);
        add(searchMedicineButton);
        
        updateStockButton.setBounds(50, 250, 180, 40);
        add(updateStockButton);
        
        // Second column
        billingButton.setBounds(270, 100, 180, 40);
        add(billingButton);
        
        viewBillsButton.setBounds(270, 150, 180, 40);
        add(viewBillsButton);
        
        salesReportButton.setBounds(270, 200, 180, 40);
        add(salesReportButton);
        
        registerEmployeeButton.setBounds(270, 250, 180, 40);
        add(registerEmployeeButton);
        
        // Position logout button at bottom center
        logoutButton.setBounds(150, 350, 200, 40);
        add(logoutButton);
    }
    
    /**
     * This method handles button click events.
     * Opens respective screens based on which button is clicked.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addMedicineButton) {
            // Open Add Medicine screen
            new AddMedicine();
        } else if (e.getSource() == viewMedicinesButton) {
            // Open View Medicines screen
            new ViewMedicines();
        } else if (e.getSource() == searchMedicineButton) {
            // Open Search Medicine screen
            new SearchMedicine();
        } else if (e.getSource() == updateStockButton) {
            // Open Update Stock screen
            new UpdateStock();
        } else if (e.getSource() == billingButton) {
            // Open Billing screen
            new Billing();
        } else if (e.getSource() == viewBillsButton) {
            // Open View Bills screen
            new ViewBills();
        } else if (e.getSource() == salesReportButton) {
            // Open Sales Report screen
            new SalesReport();
        } else if (e.getSource() == registerEmployeeButton) {
            // Open Register Employee screen
            new RegisterEmployee();
        } else if (e.getSource() == logoutButton) {
            // Logout and return to main page
            new MainPage();
            dispose(); // Close current window
        }
    }
}
