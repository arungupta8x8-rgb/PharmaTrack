import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * AddMedicine.java
 * 
 * This class handles the medicine management operations.
 * Admin can add, update, and delete medicines from the inventory.
 * 
 * Purpose:
 * - Add new medicines to the inventory
 * - Update existing medicine details
 * - Delete medicines from inventory
 * - Validate all medicine details
 * 
 * Fields:
 * - Medicine ID
 * - Medicine Name
 * - Company
 * - Category
 * - Batch Number
 * - Expiry Date
 * - Purchase Price
 * - Selling Price
 * - Quantity
 */

public class AddMedicine extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel medicineIdLabel;
    private JLabel medicineNameLabel;
    private JLabel companyLabel;
    private JLabel categoryLabel;
    private JLabel batchNoLabel;
    private JLabel expiryDateLabel;
    private JLabel purchasePriceLabel;
    private JLabel sellingPriceLabel;
    private JLabel quantityLabel;
    private JTextField medicineIdField;
    private JTextField medicineNameField;
    private JTextField companyField;
    private JTextField categoryField;
    private JTextField batchNoField;
    private JTextField expiryDateField;
    private JTextField purchasePriceField;
    private JTextField sellingPriceField;
    private JTextField quantityField;
    private JButton saveButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton backButton;
    
    /**
     * Constructor to initialize the add medicine screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public AddMedicine() {
        // Set frame properties
        setTitle("Add Medicine - PharmaTrack");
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
     * Creates labels, text fields, and buttons.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Add Medicine");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create labels
        medicineIdLabel = new JLabel("Medicine ID:");
        medicineIdLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        medicineNameLabel = new JLabel("Medicine Name:");
        medicineNameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        companyLabel = new JLabel("Company:");
        companyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        batchNoLabel = new JLabel("Batch No:");
        batchNoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        expiryDateLabel = new JLabel("Expiry Date (YYYY-MM-DD):");
        expiryDateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        purchasePriceLabel = new JLabel("Purchase Price:");
        purchasePriceLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        sellingPriceLabel = new JLabel("Selling Price:");
        sellingPriceLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create text fields
        medicineIdField = new JTextField();
        medicineIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        medicineNameField = new JTextField();
        medicineNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        companyField = new JTextField();
        companyField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        categoryField = new JTextField();
        categoryField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        batchNoField = new JTextField();
        batchNoField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        expiryDateField = new JTextField();
        expiryDateField.setFont(new Font("Arial", Font.PLAIN, 14));
        expiryDateField.setToolTipText("Format: YYYY-MM-DD");
        
        purchasePriceField = new JTextField();
        purchasePriceField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        sellingPriceField = new JTextField();
        sellingPriceField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        quantityField = new JTextField();
        quantityField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create buttons
        saveButton = new JButton("Save");
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.setBackground(new Color(0, 150, 136));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.addActionListener(this);
        
        updateButton = new JButton("Update");
        updateButton.setFont(new Font("Arial", Font.BOLD, 14));
        updateButton.setBackground(new Color(33, 150, 243));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFocusPainted(false);
        updateButton.addActionListener(this);
        
        deleteButton = new JButton("Delete");
        deleteButton.setFont(new Font("Arial", Font.BOLD, 14));
        deleteButton.setBackground(new Color(244, 67, 54));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(this);
        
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
        titleLabel.setBounds(180, 20, 140, 40);
        add(titleLabel);
        
        // Position labels and fields in two columns
        medicineIdLabel.setBounds(30, 70, 120, 30);
        add(medicineIdLabel);
        medicineIdField.setBounds(160, 70, 280, 30);
        add(medicineIdField);
        
        medicineNameLabel.setBounds(30, 110, 120, 30);
        add(medicineNameLabel);
        medicineNameField.setBounds(160, 110, 280, 30);
        add(medicineNameField);
        
        companyLabel.setBounds(30, 150, 120, 30);
        add(companyLabel);
        companyField.setBounds(160, 150, 280, 30);
        add(companyField);
        
        categoryLabel.setBounds(30, 190, 120, 30);
        add(categoryLabel);
        categoryField.setBounds(160, 190, 280, 30);
        add(categoryField);
        
        batchNoLabel.setBounds(30, 230, 120, 30);
        add(batchNoLabel);
        batchNoField.setBounds(160, 230, 280, 30);
        add(batchNoField);
        
        expiryDateLabel.setBounds(30, 270, 180, 30);
        add(expiryDateLabel);
        expiryDateField.setBounds(220, 270, 220, 30);
        add(expiryDateField);
        
        purchasePriceLabel.setBounds(30, 310, 120, 30);
        add(purchasePriceLabel);
        purchasePriceField.setBounds(160, 310, 280, 30);
        add(purchasePriceField);
        
        sellingPriceLabel.setBounds(30, 350, 120, 30);
        add(sellingPriceLabel);
        sellingPriceField.setBounds(160, 350, 280, 30);
        add(sellingPriceField);
        
        quantityLabel.setBounds(30, 390, 120, 30);
        add(quantityLabel);
        quantityField.setBounds(160, 390, 280, 30);
        add(quantityField);
        
        // Position buttons at bottom
        saveButton.setBounds(30, 440, 80, 40);
        add(saveButton);
        
        updateButton.setBounds(120, 440, 80, 40);
        add(updateButton);
        
        deleteButton.setBounds(210, 440, 80, 40);
        add(deleteButton);
        
        clearButton.setBounds(300, 440, 80, 40);
        add(clearButton);
        
        backButton.setBounds(390, 440, 80, 40);
        add(backButton);
    }
    
    /**
     * This method handles button click events.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == saveButton) {
            // Handle save button click
            handleSave();
        } else if (e.getSource() == updateButton) {
            // Handle update button click
            handleUpdate();
        } else if (e.getSource() == deleteButton) {
            // Handle delete button click
            handleDelete();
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
     * This method handles saving a new medicine.
     * Validates inputs and saves to database.
     */
    private void handleSave() {
        // Get values from fields
        String medicineId = medicineIdField.getText().trim();
        String medicineName = medicineNameField.getText().trim();
        String company = companyField.getText().trim();
        String category = categoryField.getText().trim();
        String batchNo = batchNoField.getText().trim();
        String expiryDate = expiryDateField.getText().trim();
        String purchasePriceStr = purchasePriceField.getText().trim();
        String sellingPriceStr = sellingPriceField.getText().trim();
        String quantityStr = quantityField.getText().trim();
        
        // Validate required fields
        if (medicineId.isEmpty() || medicineName.isEmpty() || purchasePriceStr.isEmpty() 
            || sellingPriceStr.isEmpty() || quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill all required fields!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate numeric fields
        try {
            double purchasePrice = Double.parseDouble(purchasePriceStr);
            double sellingPrice = Double.parseDouble(sellingPriceStr);
            int quantity = Integer.parseInt(quantityStr);
            
            if (purchasePrice <= 0 || sellingPrice <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "Prices must be greater than 0!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, 
                    "Quantity cannot be negative!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Price and Quantity must be numeric!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check for duplicate medicine ID
        if (isMedicineExists(medicineId)) {
            JOptionPane.showMessageDialog(this, 
                "Medicine ID already exists!", 
                "Duplicate Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Save medicine to database
        boolean success = saveMedicine(medicineId, medicineName, company, category, 
                                       batchNo, expiryDate, purchasePriceStr, 
                                       sellingPriceStr, quantityStr);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Medicine saved successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to save medicine!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method handles updating an existing medicine.
     */
    private void handleUpdate() {
        String medicineId = medicineIdField.getText().trim();
        
        if (medicineId.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter Medicine ID to update!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if medicine exists
        if (!isMedicineExists(medicineId)) {
            JOptionPane.showMessageDialog(this, 
                "Medicine ID does not exist!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Get values from fields
        String medicineName = medicineNameField.getText().trim();
        String company = companyField.getText().trim();
        String category = categoryField.getText().trim();
        String batchNo = batchNoField.getText().trim();
        String expiryDate = expiryDateField.getText().trim();
        String purchasePriceStr = purchasePriceField.getText().trim();
        String sellingPriceStr = sellingPriceField.getText().trim();
        String quantityStr = quantityField.getText().trim();
        
        // Validate numeric fields if provided
        if (!purchasePriceStr.isEmpty()) {
            try {
                double purchasePrice = Double.parseDouble(purchasePriceStr);
                if (purchasePrice <= 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Purchase Price must be greater than 0!", 
                        "Validation Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Purchase Price must be numeric!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        if (!sellingPriceStr.isEmpty()) {
            try {
                double sellingPrice = Double.parseDouble(sellingPriceStr);
                if (sellingPrice <= 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Selling Price must be greater than 0!", 
                        "Validation Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Selling Price must be numeric!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        if (!quantityStr.isEmpty()) {
            try {
                int quantity = Integer.parseInt(quantityStr);
                if (quantity < 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Quantity cannot be negative!", 
                        "Validation Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Quantity must be numeric!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        // Update medicine in database
        boolean success = updateMedicine(medicineId, medicineName, company, category, 
                                        batchNo, expiryDate, purchasePriceStr, 
                                        sellingPriceStr, quantityStr);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Medicine updated successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to update medicine!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method handles deleting a medicine.
     */
    private void handleDelete() {
        String medicineId = medicineIdField.getText().trim();
        
        if (medicineId.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter Medicine ID to delete!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Confirm deletion
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this medicine?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = deleteMedicine(medicineId);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Medicine deleted successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to delete medicine!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * This method checks if a medicine ID already exists.
     */
    private boolean isMedicineExists(String medicineId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT * FROM Medicine WHERE medicineId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, medicineId);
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
     * This method saves a new medicine to the database.
     */
    private boolean saveMedicine(String medicineId, String medicineName, String company, 
                                 String category, String batchNo, String expiryDate, 
                                 String purchasePrice, String sellingPrice, String quantity) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "INSERT INTO Medicine (medicineId, medicineName, company, category, batchNo, expiryDate, purchasePrice, sellingPrice, quantity) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, medicineId);
            preparedStatement.setString(2, medicineName);
            preparedStatement.setString(3, company);
            preparedStatement.setString(4, category);
            preparedStatement.setString(5, batchNo);
            preparedStatement.setString(6, expiryDate);
            preparedStatement.setString(7, purchasePrice);
            preparedStatement.setString(8, sellingPrice);
            preparedStatement.setString(9, quantity);
            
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
     * This method updates an existing medicine in the database.
     */
    private boolean updateMedicine(String medicineId, String medicineName, String company, 
                                  String category, String batchNo, String expiryDate, 
                                  String purchasePrice, String sellingPrice, String quantity) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "UPDATE Medicine SET medicineName = ?, company = ?, category = ?, batchNo = ?, expiryDate = ?, purchasePrice = ?, sellingPrice = ?, quantity = ? WHERE medicineId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, medicineName);
            preparedStatement.setString(2, company);
            preparedStatement.setString(3, category);
            preparedStatement.setString(4, batchNo);
            preparedStatement.setString(5, expiryDate);
            preparedStatement.setString(6, purchasePrice);
            preparedStatement.setString(7, sellingPrice);
            preparedStatement.setString(8, quantity);
            preparedStatement.setString(9, medicineId);
            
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
     * This method deletes a medicine from the database.
     */
    private boolean deleteMedicine(String medicineId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "DELETE FROM Medicine WHERE medicineId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, medicineId);
            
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
        medicineNameField.setText("");
        companyField.setText("");
        categoryField.setText("");
        batchNoField.setText("");
        expiryDateField.setText("");
        purchasePriceField.setText("");
        sellingPriceField.setText("");
        quantityField.setText("");
    }
}
