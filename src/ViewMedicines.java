import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * ViewMedicines.java
 * 
 * This class displays all medicines in a JTable.
 * Both admin and cashier can view the complete medicine inventory.
 * 
 * Purpose:
 * - Display all medicines from the database
 * - Show medicine details in a table format
 * - Allow refreshing the table
 * - Navigate back to respective dashboard
 * 
 * Table Columns:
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

public class ViewMedicines extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JTable medicineTable;
    private JScrollPane scrollPane;
    private JButton refreshButton;
    private JButton backButton;
    
    // Table column names
    private static final String[] COLUMN_NAMES = {
        "Medicine ID", "Medicine Name", "Company", "Category", 
        "Batch No", "Expiry Date", "Purchase Price", "Selling Price", "Quantity"
    };
    
    /**
     * Constructor to initialize the view medicines screen.
     * Sets up the frame, adds components, and loads medicine data.
     */
    public ViewMedicines() {
        // Set frame properties
        setTitle("View Medicines - PharmaTrack");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null); // Center the window
        
        // Set background color
        getContentPane().setBackground(new Color(224, 242, 241));
        
        // Initialize components
        initializeComponents();
        
        // Add components to frame
        addComponents();
        
        // Load medicine data into table
        loadMedicineData();
        
        // Make frame visible
        setVisible(true);
    }
    
    /**
     * This method initializes all GUI components.
     * Creates table, scroll pane, and buttons.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("View All Medicines");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create table with column names
        medicineTable = new JTable();
        medicineTable.setFont(new Font("Arial", Font.PLAIN, 12));
        medicineTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        medicineTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        // Create scroll pane for table
        scrollPane = new JScrollPane(medicineTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // Create refresh button
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setBackground(new Color(0, 150, 136));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(this);
        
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
        titleLabel.setBounds(350, 20, 300, 40);
        add(titleLabel);
        
        // Position table with scroll pane
        scrollPane.setBounds(50, 80, 900, 420);
        add(scrollPane);
        
        // Position buttons at bottom
        refreshButton.setBounds(350, 520, 120, 40);
        add(refreshButton);
        
        backButton.setBounds(500, 520, 120, 40);
        add(backButton);
    }
    
    /**
     * This method handles button click events.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == refreshButton) {
            // Handle refresh button click - reload data
            loadMedicineData();
            JOptionPane.showMessageDialog(this, 
                "Table refreshed successfully!", 
                "Refresh", 
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to respective dashboard
            // For simplicity, we'll return to admin dashboard
            // In a real application, you might track which dashboard to return to
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method loads medicine data from the database into the table.
     * It queries the Medicine table and populates the JTable.
     */
    private void loadMedicineData() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            // Get database connection
            connection = DBConnection.getConnection();
            
            // SQL query to select all medicines
            String sql = "SELECT * FROM Medicine ORDER BY medicineName";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            
            // Create table model
            DefaultTableModel tableModel = new DefaultTableModel();
            
            // Add column names to table model
            for (String columnName : COLUMN_NAMES) {
                tableModel.addColumn(columnName);
            }
            
            // Add rows from result set
            while (resultSet.next()) {
                Object[] row = {
                    resultSet.getString("medicineId"),
                    resultSet.getString("medicineName"),
                    resultSet.getString("company"),
                    resultSet.getString("category"),
                    resultSet.getString("batchNo"),
                    resultSet.getString("expiryDate"),
                    resultSet.getDouble("purchasePrice"),
                    resultSet.getDouble("sellingPrice"),
                    resultSet.getInt("quantity")
                };
                tableModel.addRow(row);
            }
            
            // Set table model to JTable
            medicineTable.setModel(tableModel);
            
        } catch (ClassNotFoundException | SQLException e) {
            // Handle database errors
            JOptionPane.showMessageDialog(this, 
                "Error loading medicine data: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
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
