import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * UpdateStock.java
 * 
 * This class allows admin to update medicine stock quantities.
 * Admin can increase or decrease stock for any medicine.
 * 
 * Purpose:
 * - Search for a medicine by ID
 * - Display current stock
 * - Increase stock quantity
 * - Decrease stock quantity
 * - Prevent negative stock quantities
 * 
 * Features:
 * - Search medicine by ID
 * - Show current stock
 * - Add stock (increase quantity)
 * - Remove stock (decrease quantity)
 * - Validation to prevent negative quantities
 */

public class UpdateStock extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel medicineIdLabel;
    private JLabel currentStockLabel;
    private JLabel quantityLabel;
    private JTextField medicineIdField;
    private JTextField currentStockField;
    private JTextField quantityField;
    private JButton searchButton;
    private JButton increaseButton;
    private JButton decreaseButton;
    private JButton clearButton;
    private JButton backButton;
    
    private String currentMedicineId = "";
    private int currentStock = 0;
    
    /**
     * Constructor to initialize the update stock screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public UpdateStock() {
        // Set frame properties
        setTitle("Update Stock - PharmaTrack");
        setSize(450, 450);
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
     * Creates labels, text fields, and buttons.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Update Stock");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create labels
        medicineIdLabel = new JLabel("Medicine ID:");
        medicineIdLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        currentStockLabel = new JLabel("Current Stock:");
        currentStockLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create text fields
        medicineIdField = new JTextField();
        medicineIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        currentStockField = new JTextField();
        currentStockField.setFont(new Font("Arial", Font.PLAIN, 14));
        currentStockField.setEditable(false); // Read-only field
        
        quantityField = new JTextField();
        quantityField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create buttons
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setBackground(new Color(0, 150, 136));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.addActionListener(this);
        
        increaseButton = new JButton("Increase Stock");
        increaseButton.setFont(new Font("Arial", Font.BOLD, 14));
        increaseButton.setBackground(new Color(76, 175, 80));
        increaseButton.setForeground(Color.WHITE);
        increaseButton.setFocusPainted(false);
        increaseButton.addActionListener(this);
        
        decreaseButton = new JButton("Decrease Stock");
        decreaseButton.setFont(new Font("Arial", Font.BOLD, 14));
        decreaseButton.setBackground(new Color(244, 67, 54));
        decreaseButton.setForeground(Color.WHITE);
        decreaseButton.setFocusPainted(false);
        decreaseButton.addActionListener(this);
        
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
        titleLabel.setBounds(150, 20, 150, 40);
        add(titleLabel);
        
        // Position labels and fields
        medicineIdLabel.setBounds(50, 80, 120, 30);
        add(medicineIdLabel);
        medicineIdField.setBounds(180, 80, 200, 30);
        add(medicineIdField);
        
        searchButton.setBounds(180, 120, 200, 30);
        add(searchButton);
        
        currentStockLabel.setBounds(50, 170, 120, 30);
        add(currentStockLabel);
        currentStockField.setBounds(180, 170, 200, 30);
        add(currentStockField);
        
        quantityLabel.setBounds(50, 210, 120, 30);
        add(quantityLabel);
        quantityField.setBounds(180, 210, 200, 30);
        add(quantityField);
        
        // Position buttons at bottom
        increaseButton.setBounds(50, 270, 130, 40);
        add(increaseButton);
        
        decreaseButton.setBounds(190, 270, 130, 40);
        add(decreaseButton);
        
        clearButton.setBounds(50, 320, 130, 40);
        add(clearButton);
        
        backButton.setBounds(190, 320, 130, 40);
        add(backButton);
    }
    
    /**
     * This method handles button click events.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            // Handle search button click
            handleSearch();
        } else if (e.getSource() == increaseButton) {
            // Handle increase stock button click
            handleIncreaseStock();
        } else if (e.getSource() == decreaseButton) {
            // Handle decrease stock button click
            handleDecreaseStock();
        } else if (e.getSource() == clearButton) {
            // Handle clear button click
            clearFields();
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to admin dashboard
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method handles searching for a medicine.
     * Retrieves the current stock for the specified medicine ID.
     */
    private void handleSearch() {
        String medicineId = medicineIdField.getText().trim();
        
        // Validate that medicine ID is not empty
        if (medicineId.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter Medicine ID!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Search for medicine and get current stock
        int stock = getMedicineStock(medicineId);
        
        if (stock >= 0) {
            // Medicine found - display current stock
            currentMedicineId = medicineId;
            currentStock = stock;
            currentStockField.setText(String.valueOf(stock));
            quantityField.requestFocus();
        } else {
            // Medicine not found
            JOptionPane.showMessageDialog(this, 
                "Medicine not found!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            currentStockField.setText("");
            currentMedicineId = "";
            currentStock = 0;
        }
    }
    
    /**
     * This method handles increasing the stock quantity.
     */
    private void handleIncreaseStock() {
        // Validate that medicine is selected
        if (currentMedicineId.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please search for a medicine first!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String quantityStr = quantityField.getText().trim();
        
        // Validate that quantity is not empty
        if (quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter quantity to add!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate that quantity is numeric
        int quantityToAdd;
        try {
            quantityToAdd = Integer.parseInt(quantityStr);
            if (quantityToAdd <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "Quantity must be greater than 0!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Quantity must be a number!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Update stock in database
        int newStock = currentStock + quantityToAdd;
        boolean success = updateStock(currentMedicineId, newStock);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Stock updated successfully!\nNew Stock: " + newStock, 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            currentStock = newStock;
            currentStockField.setText(String.valueOf(newStock));
            quantityField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to update stock!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method handles decreasing the stock quantity.
     */
    private void handleDecreaseStock() {
        // Validate that medicine is selected
        if (currentMedicineId.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please search for a medicine first!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String quantityStr = quantityField.getText().trim();
        
        // Validate that quantity is not empty
        if (quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter quantity to remove!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate that quantity is numeric
        int quantityToRemove;
        try {
            quantityToRemove = Integer.parseInt(quantityStr);
            if (quantityToRemove <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "Quantity must be greater than 0!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Quantity must be a number!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if removing quantity would make stock negative
        if (quantityToRemove > currentStock) {
            JOptionPane.showMessageDialog(this, 
                "Cannot remove more than current stock!\nCurrent Stock: " + currentStock, 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Update stock in database
        int newStock = currentStock - quantityToRemove;
        boolean success = updateStock(currentMedicineId, newStock);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Stock updated successfully!\nNew Stock: " + newStock, 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            currentStock = newStock;
            currentStockField.setText(String.valueOf(newStock));
            quantityField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to update stock!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method retrieves the current stock for a medicine.
     * 
     * @param medicineId The medicine ID to search for
     * @return The current stock quantity, or -1 if medicine not found
     */
    private int getMedicineStock(String medicineId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT quantity FROM Medicine WHERE medicineId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, medicineId);
            resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return resultSet.getInt("quantity");
            } else {
                return -1; // Medicine not found
            }
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return -1;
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
     * This method updates the stock quantity in the database.
     * 
     * @param medicineId The medicine ID to update
     * @param newStock The new stock quantity
     * @return true if update successful, false otherwise
     */
    private boolean updateStock(String medicineId, int newStock) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "UPDATE Medicine SET quantity = ? WHERE medicineId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, newStock);
            preparedStatement.setString(2, medicineId);
            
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
        medicineIdField.setText("");
        currentStockField.setText("");
        quantityField.setText("");
        currentMedicineId = "";
        currentStock = 0;
    }
}
