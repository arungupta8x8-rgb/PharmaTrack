import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * CashierDashboard.java
 * 
 * This class represents the main dashboard for cashier users.
 * It provides access to cashier-specific features through buttons.
 * 
 * Purpose:
 * - Serve as the central hub for cashier operations
 * - Provide navigation to cashier features only
 * - Allow logout to return to main page
 * 
 * Cashier Features Available:
 * - View Medicines
 * - Search Medicine
 * - Billing
 * - View Bills
 * - Logout
 * 
 * Note: Cashiers cannot access:
 * - Add Medicine
 * - Update Stock
 * - Sales Report
 * - Register Employee
 */

public class CashierDashboard extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JButton viewMedicinesButton;
    private JButton searchMedicineButton;
    private JButton billingButton;
    private JButton viewBillsButton;
    private JButton logoutButton;
    
    /**
     * Constructor to initialize the cashier dashboard.
     * Sets up the frame, adds components, and configures the layout.
     */
    public CashierDashboard() {
        // Set frame properties
        setTitle("Cashier Dashboard - PharmaTrack");
        setSize(400, 450);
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
     * Creates buttons for cashier features with consistent styling.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Cashier Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 96, 100));
        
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
     * Uses setBounds() to position each component.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(100, 30, 200, 40);
        add(titleLabel);
        
        // Position buttons vertically
        viewMedicinesButton.setBounds(100, 100, 200, 40);
        add(viewMedicinesButton);
        
        searchMedicineButton.setBounds(100, 150, 200, 40);
        add(searchMedicineButton);
        
        billingButton.setBounds(100, 200, 200, 40);
        add(billingButton);
        
        viewBillsButton.setBounds(100, 250, 200, 40);
        add(viewBillsButton);
        
        // Position logout button at bottom center
        logoutButton.setBounds(100, 320, 200, 40);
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
        if (e.getSource() == viewMedicinesButton) {
            // Open View Medicines screen
            new ViewMedicines();
        } else if (e.getSource() == searchMedicineButton) {
            // Open Search Medicine screen
            new SearchMedicine();
        } else if (e.getSource() == billingButton) {
            // Open Billing screen
            new Billing();
        } else if (e.getSource() == viewBillsButton) {
            // Open View Bills screen
            new ViewBills();
        } else if (e.getSource() == logoutButton) {
            // Logout and return to main page
            new MainPage();
            dispose(); // Close current window
        }
    }
}
