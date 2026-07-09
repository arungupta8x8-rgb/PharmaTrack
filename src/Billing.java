import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Billing.java
 * 
 * This class handles the billing and bill generation functionality.
 * Both admin and cashier can create bills for customers.
 * 
 * Purpose:
 * - Add medicines to bill
 * - Calculate total amount
 * - Check stock availability before adding
 * - Decrease stock when bill is generated
 * - Save bill and bill items to database
 * - Display bill summary
 * 
 * Workflow:
 * 1. Enter customer name
 * 2. Search medicine by ID
 * 3. Enter quantity
 * 4. Add item to bill
 * 5. Repeat for multiple items
 * 6. Generate bill
 * 7. Display bill summary
 */

public class Billing extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel customerNameLabel;
    private JLabel medicineIdLabel;
    private JLabel quantityLabel;
    private JLabel totalLabel;
    private JTextField customerNameField;
    private JTextField medicineIdField;
    private JTextField quantityField;
    private JTextField totalField;
    private JButton addButton;
    private JButton generateBillButton;
    private JButton clearButton;
    private JButton backButton;
    private JTable billItemsTable;
    private JScrollPane scrollPane;
    
    // Table column names for bill items
    private static final String[] COLUMN_NAMES = {
        "Medicine ID", "Medicine Name", "Price", "Quantity", "Total"
    };
    
    // List to store bill items
    private List<BillItem> billItems = new ArrayList<>();
    
    /**
     * Inner class to represent a bill item
     */
    private class BillItem {
        String medicineId;
        String medicineName;
        double price;
        int quantity;
        double total;
        
        BillItem(String medicineId, String medicineName, double price, int quantity, double total) {
            this.medicineId = medicineId;
            this.medicineName = medicineName;
            this.price = price;
            this.quantity = quantity;
            this.total = total;
        }
    }
    
    /**
     * Constructor to initialize the billing screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public Billing() {
        // Set frame properties
        setTitle("Billing - PharmaTrack");
        setSize(900, 600);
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
     * Creates labels, text fields, buttons, and table.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Billing");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create labels
        customerNameLabel = new JLabel("Customer Name:");
        customerNameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        medicineIdLabel = new JLabel("Medicine ID:");
        medicineIdLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        quantityLabel = new JLabel("Quantity:");
        quantityLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        totalLabel = new JLabel("Total Amount:");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Create text fields
        customerNameField = new JTextField();
        customerNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        medicineIdField = new JTextField();
        medicineIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        quantityField = new JTextField();
        quantityField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        totalField = new JTextField();
        totalField.setFont(new Font("Arial", Font.BOLD, 14));
        totalField.setEditable(false); // Read-only field
        
        // Create buttons
        addButton = new JButton("Add Item");
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.setBackground(new Color(0, 150, 136));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(this);
        
        generateBillButton = new JButton("Generate Bill");
        generateBillButton.setFont(new Font("Arial", Font.BOLD, 14));
        generateBillButton.setBackground(new Color(76, 175, 80));
        generateBillButton.setForeground(Color.WHITE);
        generateBillButton.setFocusPainted(false);
        generateBillButton.addActionListener(this);
        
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
        
        // Create table for bill items
        billItemsTable = new JTable();
        billItemsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        billItemsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        billItemsTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        // Create scroll pane for table
        scrollPane = new JScrollPane(billItemsTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    }
    
    /**
     * This method adds all components to the frame with manual positioning.
     * Uses setBounds() to position each component.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(380, 20, 140, 40);
        add(titleLabel);
        
        // Position customer name field
        customerNameLabel.setBounds(50, 80, 120, 30);
        add(customerNameLabel);
        customerNameField.setBounds(180, 80, 200, 30);
        add(customerNameField);
        
        // Position medicine ID and quantity fields
        medicineIdLabel.setBounds(50, 130, 120, 30);
        add(medicineIdLabel);
        medicineIdField.setBounds(180, 130, 150, 30);
        add(medicineIdField);
        
        quantityLabel.setBounds(350, 130, 80, 30);
        add(quantityLabel);
        quantityField.setBounds(440, 130, 100, 30);
        add(quantityField);
        
        addButton.setBounds(560, 130, 100, 30);
        add(addButton);
        
        // Position table with scroll pane
        scrollPane.setBounds(50, 180, 800, 250);
        add(scrollPane);
        
        // Position total field and buttons at bottom
        totalLabel.setBounds(50, 450, 120, 30);
        add(totalLabel);
        totalField.setBounds(180, 450, 200, 30);
        add(totalField);
        
        generateBillButton.setBounds(400, 450, 130, 40);
        add(generateBillButton);
        
        clearButton.setBounds(550, 450, 100, 40);
        add(clearButton);
        
        backButton.setBounds(670, 450, 100, 40);
        add(backButton);
    }
    
    /**
     * This method handles button click events.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            // Handle add item button click
            handleAddItem();
        } else if (e.getSource() == generateBillButton) {
            // Handle generate bill button click
            handleGenerateBill();
        } else if (e.getSource() == clearButton) {
            // Handle clear button click
            clearAll();
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to respective dashboard
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method handles adding an item to the bill.
     * Validates input, checks stock, and adds to bill items list.
     */
    private void handleAddItem() {
        String medicineId = medicineIdField.getText().trim();
        String quantityStr = quantityField.getText().trim();
        
        // Validate that fields are not empty
        if (medicineId.isEmpty() || quantityStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter Medicine ID and Quantity!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate quantity is numeric
        int quantity;
        try {
            quantity = Integer.parseInt(quantityStr);
            if (quantity <= 0) {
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
        
        // Get medicine details from database
        MedicineDetails medicine = getMedicineDetails(medicineId);
        
        if (medicine == null) {
            JOptionPane.showMessageDialog(this, 
                "Medicine not found!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if sufficient stock is available
        if (medicine.quantity < quantity) {
            JOptionPane.showMessageDialog(this, 
                "Insufficient stock!\nAvailable: " + medicine.quantity, 
                "Stock Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Calculate item total
        double itemTotal = medicine.sellingPrice * quantity;
        
        // Add to bill items list
        billItems.add(new BillItem(medicineId, medicine.medicineName, 
                                   medicine.sellingPrice, quantity, itemTotal));
        
        // Update table
        updateBillItemsTable();
        
        // Update total
        updateTotal();
        
        // Clear input fields
        medicineIdField.setText("");
        quantityField.setText("");
        medicineIdField.requestFocus();
    }
    
    /**
     * This method handles generating the bill.
     * Saves bill and bill items to database, decreases stock.
     */
    private void handleGenerateBill() {
        // Validate that customer name is entered
        String customerName = customerNameField.getText().trim();
        if (customerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter Customer Name!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate that bill has items
        if (billItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please add items to the bill!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Calculate total amount
        double totalAmount = calculateTotal();
        
        // Save bill to database
        int billId = saveBill(customerName, totalAmount);
        
        if (billId > 0) {
            // Save bill items and decrease stock
            boolean itemsSaved = saveBillItems(billId);
            
            if (itemsSaved) {
                // Display bill summary
                displayBillSummary(billId, customerName, totalAmount);
                
                // Clear all fields
                clearAll();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to save bill items!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to generate bill!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * This method retrieves medicine details from the database.
     * 
     * @param medicineId The medicine ID to search for
     * @return MedicineDetails object or null if not found
     */
    private MedicineDetails getMedicineDetails(String medicineId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "SELECT medicineId, medicineName, sellingPrice, quantity FROM Medicine WHERE medicineId = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, medicineId);
            resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                return new MedicineDetails(
                    resultSet.getString("medicineId"),
                    resultSet.getString("medicineName"),
                    resultSet.getDouble("sellingPrice"),
                    resultSet.getInt("quantity")
                );
            } else {
                return null;
            }
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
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
     * Inner class to store medicine details
     */
    private class MedicineDetails {
        String medicineId;
        String medicineName;
        double sellingPrice;
        int quantity;
        
        MedicineDetails(String medicineId, String medicineName, double sellingPrice, int quantity) {
            this.medicineId = medicineId;
            this.medicineName = medicineName;
            this.sellingPrice = sellingPrice;
            this.quantity = quantity;
        }
    }
    
    /**
     * This method updates the bill items table.
     */
    private void updateBillItemsTable() {
        DefaultTableModel tableModel = new DefaultTableModel();
        
        // Add column names
        for (String columnName : COLUMN_NAMES) {
            tableModel.addColumn(columnName);
        }
        
        // Add rows from bill items list
        for (BillItem item : billItems) {
            Object[] row = {
                item.medicineId,
                item.medicineName,
                String.format("%.2f", item.price),
                item.quantity,
                String.format("%.2f", item.total)
            };
            tableModel.addRow(row);
        }
        
        billItemsTable.setModel(tableModel);
    }
    
    /**
     * This method updates the total amount field.
     */
    private void updateTotal() {
        double total = calculateTotal();
        totalField.setText(String.format("%.2f", total));
    }
    
    /**
     * This method calculates the total amount of the bill.
     * 
     * @return The total amount
     */
    private double calculateTotal() {
        double total = 0;
        for (BillItem item : billItems) {
            total += item.total;
        }
        return total;
    }
    
    /**
     * This method saves the bill to the database.
     * 
     * @param customerName The customer name
     * @param totalAmount The total amount
     * @return The generated bill ID, or -1 if failed
     */
    private int saveBill(String customerName, double totalAmount) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            String sql = "INSERT INTO Bills (customerName, totalAmount) VALUES (?, ?)";
            preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, customerName);
            preparedStatement.setDouble(2, totalAmount);
            
            int rowsAffected = preparedStatement.executeUpdate();
            
            if (rowsAffected > 0) {
                resultSet = preparedStatement.getGeneratedKeys();
                if (resultSet.next()) {
                    return resultSet.getInt(1); // Return generated bill ID
                }
            }
            return -1;
            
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
     * This method saves bill items to the database and decreases stock.
     * 
     * @param billId The bill ID
     * @return true if successful, false otherwise
     */
    private boolean saveBillItems(int billId) {
        Connection connection = null;
        PreparedStatement insertStatement = null;
        PreparedStatement updateStatement = null;
        
        try {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false); // Start transaction
            
            // Insert bill items
            String insertSQL = "INSERT INTO BillItems (billId, medicineId, quantity, price) VALUES (?, ?, ?, ?)";
            insertStatement = connection.prepareStatement(insertSQL);
            
            // Update stock
            String updateSQL = "UPDATE Medicine SET quantity = quantity - ? WHERE medicineId = ?";
            updateStatement = connection.prepareStatement(updateSQL);
            
            for (BillItem item : billItems) {
                // Insert bill item
                insertStatement.setInt(1, billId);
                insertStatement.setString(2, item.medicineId);
                insertStatement.setInt(3, item.quantity);
                insertStatement.setDouble(4, item.price);
                insertStatement.executeUpdate();
                
                // Update stock
                updateStatement.setInt(1, item.quantity);
                updateStatement.setString(2, item.medicineId);
                updateStatement.executeUpdate();
            }
            
            connection.commit(); // Commit transaction
            return true;
            
        } catch (ClassNotFoundException | SQLException e) {
            try {
                if (connection != null) {
                    connection.rollback(); // Rollback on error
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (insertStatement != null) insertStatement.close();
                if (updateStatement != null) updateStatement.close();
                if (connection != null) {
                    connection.setAutoCommit(true);
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * This method displays the bill summary.
     * 
     * @param billId The bill ID
     * @param customerName The customer name
     * @param totalAmount The total amount
     */
    private void displayBillSummary(int billId, String customerName, double totalAmount) {
        String summary = "Bill Generated Successfully!\n\n" +
                        "Bill ID: " + billId + "\n" +
                        "Customer: " + customerName + "\n" +
                        "Total Amount: Rs. " + String.format("%.2f", totalAmount) + "\n" +
                        "Items: " + billItems.size();
        
        JOptionPane.showMessageDialog(this, 
            summary, 
            "Bill Summary", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * This method clears all fields and resets the bill.
     */
    private void clearAll() {
        customerNameField.setText("");
        medicineIdField.setText("");
        quantityField.setText("");
        totalField.setText("");
        billItems.clear();
        
        // Clear table
        DefaultTableModel tableModel = (DefaultTableModel) billItemsTable.getModel();
        tableModel.setRowCount(0);
    }
}
