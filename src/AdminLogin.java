import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * AdminLogin.java
 * 
 * This class handles the admin login functionality.
 * It provides a login form where admins can enter their credentials.
 * 
 * Purpose:
 * - Authenticate admin users
 * - Validate username and password against database
 * - Redirect to Admin Dashboard on successful login
 * - Return to Main Page on cancel
 * 
 * Default Admin Credentials:
 * Username: admin
 * Password: admin123
 */

public class AdminLogin extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton backButton;
    
    /**
     * Constructor to initialize the admin login screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public AdminLogin() {
        // Set frame properties
        setTitle("Admin Login - PharmaTrack");
        setSize(400, 350);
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
     * Creates labels, text fields, and buttons with their properties.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create username label
        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create password label
        passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create username text field
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create password field
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setEchoChar('*'); // Hide password characters
        
        // Create login button
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 150, 136));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.addActionListener(this);
        
        // Create back button
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(183, 28, 28));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.addActionListener(this);
    }
    
    /**
     * This method adds all components to the frame with manual positioning.
     * Uses setBounds() to position each component.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(120, 30, 160, 40);
        add(titleLabel);
        
        // Position username label
        usernameLabel.setBounds(50, 100, 100, 30);
        add(usernameLabel);
        
        // Position username text field
        usernameField.setBounds(150, 100, 200, 30);
        add(usernameField);
        
        // Position password label
        passwordLabel.setBounds(50, 150, 100, 30);
        add(passwordLabel);
        
        // Position password field
        passwordField.setBounds(150, 150, 200, 30);
        add(passwordField);
        
        // Position login button
        loginButton.setBounds(100, 210, 200, 40);
        add(loginButton);
        
        // Position back button
        backButton.setBounds(100, 260, 200, 40);
        add(backButton);
    }
    
    /**
     * This method handles button click events.
     * Validates credentials and opens Admin Dashboard on successful login.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            // Handle login button click
            handleLogin();
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to main page
            new MainPage();
            dispose(); // Close current window
        }
    }
    
    /**
     * This method handles the login process.
     * It validates the input fields and checks credentials against the database.
     */
    private void handleLogin() {
        // Get username and password from text fields
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        // Validate that fields are not empty
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both username and password!", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check credentials in database
        boolean isValid = validateCredentials(username, password);
        
        if (isValid) {
            // Login successful - open admin dashboard
            JOptionPane.showMessageDialog(this, 
                "Login Successful!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            new AdminDashboard();
            dispose(); // Close login window
        } else {
            // Login failed - show error message
            JOptionPane.showMessageDialog(this, 
                "Invalid username or password!", 
                "Login Failed", 
                JOptionPane.ERROR_MESSAGE);
            // Clear password field for security
            passwordField.setText("");
        }
    }
    
    /**
     * This method validates the admin credentials against the database.
     * It uses PreparedStatement to prevent SQL injection.
     * 
     * @param username The username to validate
     * @param password The password to validate
     * @return true if credentials are valid, false otherwise
     */
    private boolean validateCredentials(String username, String password) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            // Get database connection
            connection = DBConnection.getConnection();
            
            // SQL query to check admin credentials
            String sql = "SELECT * FROM Admin WHERE username = ? AND password = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            
            // Execute query
            resultSet = preparedStatement.executeQuery();
            
            // Check if any record exists
            if (resultSet.next()) {
                return true; // Valid credentials
            } else {
                return false; // Invalid credentials
            }
            
        } catch (ClassNotFoundException | SQLException e) {
            // Handle database errors
            JOptionPane.showMessageDialog(this, 
                "Database Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return false;
        } finally {
            // Close all resources in finally block
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
