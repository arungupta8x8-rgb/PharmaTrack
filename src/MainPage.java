import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * MainPage.java
 * 
 * This is the main entry point of the PharmaTrack application.
 * It displays the home screen with navigation options for different users.
 * 
 * Purpose:
 * - Serve as the starting point of the application
 * - Provide navigation to Admin Login, Cashier Login, Employee Registration, and About
 * - Display a professional welcome screen
 * 
 * Features:
 * - Admin Login button - Opens admin login screen
 * - Cashier Login button - Opens cashier login screen
 * - Employee Registration button - Opens employee registration screen
 * - About button - Shows project information
 * - Exit button - Closes the application
 */

public class MainPage extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JButton adminLoginButton;
    private JButton cashierLoginButton;
    private JButton registerEmployeeButton;
    private JButton aboutButton;
    private JButton exitButton;
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    
    /**
     * Constructor to initialize the main page.
     * Sets up the frame, adds components, and configures the layout.
     */
    public MainPage() {
        // Set frame properties
        setTitle("PharmaTrack - Smart Pharmacy Inventory & Billing System");
        setSize(600, 500);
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
     * Creates buttons, labels, and sets their properties.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("PharmaTrack");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create subtitle label
        subtitleLabel = new JLabel("Smart Pharmacy Inventory & Billing System");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(0, 96, 100));
        
        // Create Admin Login button
        adminLoginButton = new JButton("Admin Login");
        adminLoginButton.setFont(new Font("Arial", Font.BOLD, 14));
        adminLoginButton.setBackground(new Color(0, 150, 136));
        adminLoginButton.setForeground(Color.WHITE);
        adminLoginButton.setFocusPainted(false);
        adminLoginButton.addActionListener(this);
        
        // Create Cashier Login button
        cashierLoginButton = new JButton("Cashier Login");
        cashierLoginButton.setFont(new Font("Arial", Font.BOLD, 14));
        cashierLoginButton.setBackground(new Color(0, 150, 136));
        cashierLoginButton.setForeground(Color.WHITE);
        cashierLoginButton.setFocusPainted(false);
        cashierLoginButton.addActionListener(this);
        
        // Create Register Employee button
        registerEmployeeButton = new JButton("Employee Registration");
        registerEmployeeButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerEmployeeButton.setBackground(new Color(0, 150, 136));
        registerEmployeeButton.setForeground(Color.WHITE);
        registerEmployeeButton.setFocusPainted(false);
        registerEmployeeButton.addActionListener(this);
        
        // Create About button
        aboutButton = new JButton("About");
        aboutButton.setFont(new Font("Arial", Font.BOLD, 14));
        aboutButton.setBackground(new Color(0, 150, 136));
        aboutButton.setForeground(Color.WHITE);
        aboutButton.setFocusPainted(false);
        aboutButton.addActionListener(this);
        
        // Create Exit button
        exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 14));
        exitButton.setBackground(new Color(183, 28, 28));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.addActionListener(this);
    }
    
    /**
     * This method adds all components to the frame with manual positioning.
     * Uses setBounds() to position each component.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(150, 50, 300, 50);
        add(titleLabel);
        
        // Position subtitle label below title
        subtitleLabel.setBounds(100, 100, 400, 30);
        add(subtitleLabel);
        
        // Position Admin Login button
        adminLoginButton.setBounds(150, 160, 300, 40);
        add(adminLoginButton);
        
        // Position Cashier Login button
        cashierLoginButton.setBounds(150, 210, 300, 40);
        add(cashierLoginButton);
        
        // Position Register Employee button
        registerEmployeeButton.setBounds(150, 260, 300, 40);
        add(registerEmployeeButton);
        
        // Position About button
        aboutButton.setBounds(150, 310, 300, 40);
        add(aboutButton);
        
        // Position Exit button at bottom
        exitButton.setBounds(150, 360, 300, 40);
        add(exitButton);
    }
    
    /**
     * This method handles button click events.
     * Opens respective screens based on which button is clicked.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == adminLoginButton) {
            // Open Admin Login screen
            new AdminLogin();
            dispose(); // Close current window
        } else if (e.getSource() == cashierLoginButton) {
            // Open Cashier Login screen
            new CashierLogin();
            dispose(); // Close current window
        } else if (e.getSource() == registerEmployeeButton) {
            // Open Employee Registration screen
            new RegisterEmployee();
            dispose(); // Close current window
        } else if (e.getSource() == aboutButton) {
            // Open About screen
            new About();
        } else if (e.getSource() == exitButton) {
            // Exit the application
            System.exit(0);
        }
    }
    
    /**
     * Main method to start the application.
     * Creates and displays the main page.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Run the application on Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainPage();
            }
        });
    }
}
