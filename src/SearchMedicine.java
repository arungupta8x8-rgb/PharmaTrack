import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * SearchMedicine.java
 * 
 * This class allows users to search for medicines by different criteria.
 * Both admin and cashier can search the medicine inventory.
 * 
 * Purpose:
 * - Search medicines by Medicine ID
 * - Search medicines by Medicine Name
 * - Search medicines by Company
 * - Display search results in a JTable
 * - Allow clearing search and navigation back
 * 
 * Search Options:
 * - Medicine ID (exact match)
 * - Medicine Name (partial match)
 * - Company (partial match)
 */

public class SearchMedicine extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel searchByLabel;
    private JLabel searchValueLabel;
    private JComboBox<String> searchByComboBox;
    private JTextField searchValueField;
    private JButton searchButton;
    private JButton clearButton;
    private JButton backButton;
    private JTable resultTable;
    private JScrollPane scrollPane;
    
    // Table column names
    private static final String[] COLUMN_NAMES = {
        "Medicine ID", "Medicine Name", "Company", "Category", 
        "Batch No", "Expiry Date", "Purchase Price", "Selling Price", "Quantity"
    };
    
    /**
     * Constructor to initialize the search medicine screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public SearchMedicine() {
        // Set frame properties
        setTitle("Search Medicine - PharmaTrack");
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
        
        // Make frame visible
        setVisible(true);
    }
    
    /**
     * This method initializes all GUI components.
     * Creates labels, combo box, text field, buttons, and table.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Search Medicine");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create search by label
        searchByLabel = new JLabel("Search By:");
        searchByLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create search value label
        searchValueLabel = new JLabel("Search Value:");
        searchValueLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create search by combo box with options
        searchByComboBox = new JComboBox<>(new String[]{"Medicine ID", "Medicine Name", "Company"});
        searchByComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create search value text field
        searchValueField = new JTextField();
        searchValueField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Create search button
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setBackground(new Color(0, 150, 136));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.addActionListener(this);
        
        // Create clear button
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(255, 152, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(this);
        
        // Create back button
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(183, 28, 28));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.addActionListener(this);
        
        // Create table for results
        resultTable = new JTable();
        resultTable.setFont(new Font("Arial", Font.PLAIN, 12));
        resultTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        resultTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        // Create scroll pane for table
        scrollPane = new JScrollPane(resultTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    }
    
    /**
     * This method adds all components to the frame with manual positioning.
     * Uses setBounds() to position each component.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(380, 20, 240, 40);
        add(titleLabel);
        
        // Position search controls
        searchByLabel.setBounds(50, 80, 100, 30);
        add(searchByLabel);
        
        searchByComboBox.setBounds(160, 80, 200, 30);
        add(searchByComboBox);
        
        searchValueLabel.setBounds(400, 80, 120, 30);
        add(searchValueLabel);
        
        searchValueField.setBounds(530, 80, 250, 30);
        add(searchValueField);
        
        searchButton.setBounds(800, 80, 100, 30);
        add(searchButton);
        
        // Position table with scroll pane
        scrollPane.setBounds(50, 130, 900, 350);
        add(scrollPane);
        
        // Position buttons at bottom
        clearButton.setBounds(350, 510, 120, 40);
        add(clearButton);
        
        backButton.setBounds(500, 510, 120, 40);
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
        } else if (e.getSource() == clearButton) {
            // Handle clear button click
            clearSearch();
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to respective dashboard
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method handles the search operation.
     * Validates input and searches the database based on selected criteria.
     */
    private void handleSearch() {
        // Get search criteria and value
        String searchBy = (String) searchByComboBox.getSelectedItem();
        String searchValue = searchValueField.getText().trim();
        
        // Validate that search value is not empty
        if (searchValue.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a search value!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Perform search based on criteria
        searchMedicine(searchBy, searchValue);
    }
    
    /**
     * This method performs the actual database search.
     * Constructs SQL query based on search criteria and executes it.
     * 
     * @param searchBy The search criteria (Medicine ID, Medicine Name, or Company)
     * @param searchValue The value to search for
     */
    private void searchMedicine(String searchBy, String searchValue) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            // Get database connection
            connection = DBConnection.getConnection();
            
            String sql;
            
            // Construct SQL query based on search criteria
            if (searchBy.equals("Medicine ID")) {
                // Exact match for Medicine ID
                sql = "SELECT * FROM Medicine WHERE medicineId = ?";
                preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, searchValue);
            } else if (searchBy.equals("Medicine Name")) {
                // Partial match for Medicine Name
                sql = "SELECT * FROM Medicine WHERE medicineName LIKE ?";
                preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, "%" + searchValue + "%");
            } else {
                // Partial match for Company
                sql = "SELECT * FROM Medicine WHERE company LIKE ?";
                preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, "%" + searchValue + "%");
            }
            
            // Execute query
            resultSet = preparedStatement.executeQuery();
            
            // Create table model
            DefaultTableModel tableModel = new DefaultTableModel();
            
            // Add column names to table model
            for (String columnName : COLUMN_NAMES) {
                tableModel.addColumn(columnName);
            }
            
            // Add rows from result set
            boolean hasResults = false;
            while (resultSet.next()) {
                hasResults = true;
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
            resultTable.setModel(tableModel);
            
            // Show message if no results found
            if (!hasResults) {
                JOptionPane.showMessageDialog(this, 
                    "No medicines found matching your search!", 
                    "No Results", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
        } catch (ClassNotFoundException | SQLException e) {
            // Handle database errors
            JOptionPane.showMessageDialog(this, 
                "Error searching medicine: " + e.getMessage(), 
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
    
    /**
     * This method clears the search field and table.
     */
    private void clearSearch() {
        searchValueField.setText("");
        
        // Clear table
        DefaultTableModel tableModel = (DefaultTableModel) resultTable.getModel();
        tableModel.setRowCount(0);
    }
}
