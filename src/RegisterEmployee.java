import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * RegisterEmployee.java
 * 
 * This class handles the registration of new employees.
 * Admin can register new employees with different roles (Admin or Cashier).
 * 
 * Purpose:
 * - Allow admin to register new employees
 * - Validate employee details
 * - Store employee information in the database
 * - Prevent duplicate usernames and employee IDs
 * 
 * Fields:
 * - Employee ID
 * - Name
 * - Mobile Number
 * - Username
 * - Password
 * - Role (Admin or Cashier)
 */

public class RegisterEmployee extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel employeeIdLabel;
    private JLabel nameLabel;
    private JLabel mobileLabel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;
    private JLabel roleLabel;
    private JTextField employeeIdField;
    private JTextField nameField;
    private JTextField mobileField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JButton registerButton;
    private JButton clearButton;
    private JButton backButton;
    
    /**
     * Constructor to initialize the employee registration screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public RegisterEmployee() {
        // Set frame properties
        setTitle("Register Employee - PharmaTrack");
        setSize(450, 500);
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
     * Creates labels, text fields, combo box, and buttons.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Register Employee");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create labels
        employeeIdLabel = new JLabel("Employee ID:");
        employeeIdLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        mobileLabel = new JLabel("Mobile:");
        mobileLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create text fields
        employeeIdField = new JTextField();
        employeeIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        mobileField = new JTextField();
        mobileField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setEchoChar('*');
        
        // Create role combo box with options
        roleComboBox = new JComboBox<>(new String[]{"Cashier", "Admin"});
        roleComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create buttons
        registerButton = new JButton("Register");
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setBackground(new Color(0, 150, 136));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.addActionListener(this);
        
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(255, 152, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(this);
        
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
        titleLabel.setBounds(120, 20, 200, 40);
        add(titleLabel);
        
        // Position labels and fields in two columns
        employeeIdLabel.setBounds(30, 80, 100, 30);
        add(employeeIdLabel);
        employeeIdField.setBounds(140, 80, 260, 30);
        add(employeeIdField);
        
        nameLabel.setBounds(30, 120, 100, 30);
        add(nameLabel);
        nameField.setBounds(140, 120, 260, 30);
        add(nameField);
        
        mobileLabel.setBounds(30, 160, 100, 30);
        add(mobileLabel);
        mobileField.setBounds(140, 160, 260, 30);
        add(mobileField);
        
        usernameLabel.setBounds(30, 200, 100, 30);
        add(usernameLabel);
        usernameField.setBounds(140, 200, 260, 30);
        add(usernameField);
        
        passwordLabel.setBounds(30, 240, 100, 30);
        add(passwordLabel);
        passwordField.setBounds(140, 240, 260, 30);
        add(passwordField);
        
        roleLabel.setBounds(30, 280, 100, 30);
        add(roleLabel);
        roleComboBox.setBounds(140, 280, 260, 30);
        add(roleComboBox);
        
        // Position buttons at bottom
        registerButton.setBounds(50, 340, 100, 40);
        add(registerButton);
        
        clearButton.setBounds(170, 340, 100, 40);
        add(clearButton);
        
        backButton.setBounds(290, 340, 100, 40);
        add(backButton);
    }
    
    /**
     * This method handles button click events.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            // Handle register button click
            handleRegister();
        } else if (e.getSource() == clearButton) {
            // Handle clear button click - clear all fields
            clearFields();
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to admin dashboard
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method handles the employee registration process.
     * Validates inputs and saves employee to database.
     */
    private void handleRegister() {
        // Get values from fields
        String employeeId = employeeIdField.getText().trim();
        String name = nameField.getText().trim();
        String mobile = mobileField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleComboBox.getSelectedItem();
        
        // Validate that all required fields are filled
        if (employeeId.isEmpty() || name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill all required fields!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate that employee ID is numeric
        if (!employeeId.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, 
                "Employee ID must be numeric!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate that mobile is numeric (if provided)
        if (!mobile.isEmpty() && !mobile.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, 
                "Mobile number must be numeric!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check for duplicate employee ID
        if (isEmployeeIdExists(employeeId)) {
            JOptionPane.showMessageDialog(this, 
                "Employee ID already exists!", 
                "Duplicate Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check for duplicate username
        if (isUsernameExists(username)) {
            JOptionPane.showMessageDialog(this, 
                "Username already exists!", 
                "Duplicate Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Save employee to database
        boolean success = saveEmployee(employeeId, name, mobile, username, password, role);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Employee registered successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to register employee!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method checks if an employee ID already exists in the database.
     * 
     * @param employeeId The employee ID to check
     * @return true if employee ID exists, false otherwise
     */
    private boolean isEmployeeIdExists(String employeeId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT * FROM Employee WHERE employeeId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, employeeId);
            resultSet = preparedStatement.executeQuery();
            
            return resultSet.next();
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * This method checks if a username already exists in the database.
     * 
     * @param username The username to check
     * @return true if username exists, false otherwise
     */
    private boolean isUsernameExists(String username) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT * FROM Employee WHERE username = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            resultSet = preparedStatement.executeQuery();
            
            return resultSet.next();
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * This method saves the employee information to the database.
     * 
     * @param employeeId The employee ID
     * @param name The employee name
     * @param mobile The mobile number
     * @param username The username
     * @param password The password
     * @param role The role (Admin or Cashier)
     * @return true if save successful, false otherwise
     */
    private boolean saveEmployee(String employeeId, String name, String mobile, 
                                 String username, String password, String role) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "INSERT INTO Employee (employeeId, name, mobile, username, password, role) VALUES (?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, employeeId);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, mobile);
            preparedStatement.setString(4, username);
            preparedStatement.setString(5, password);
            preparedStatement.setString(6, role);
            
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * This method clears all input fields.
     */
    private void clearFields() {
        employeeIdField.setText("");
        nameField.setText("");
        mobileField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        roleComboBox.setSelectedIndex(0);
    }
}
