import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * ViewBills.java
 * 
 * This class displays all bills in a JTable.
 * Both admin and cashier can view the complete billing history.
 * 
 * Purpose:
 * - Display all bills from the database
 * - Show bill details in a table format
 * - Allow refreshing the table
 * - Navigate back to respective dashboard
 * 
 * Table Columns:
 * - Bill ID
 * - Customer Name
 * - Total Amount
 * - Bill Date
 */

public class ViewBills extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JTable billsTable;
    private JScrollPane scrollPane;
    private JButton refreshButton;
    private JButton backButton;
    
    // Table column names
    private static final String[] COLUMN_NAMES = {
        "Bill ID", "Customer Name", "Total Amount", "Bill Date"
    };
    
    /**
     * Constructor to initialize the view bills screen.
     * Sets up the frame, adds components, and loads bill data.
     */
    public ViewBills() {
        // Set frame properties
        setTitle("View Bills - PharmaTrack");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null); // Center the window
        
        // Set background color
        getContentPane().setBackground(new Color(224, 242, 241));
        
        // Initialize components
        initializeComponents();
        
        // Add components to frame
        addComponents();
        
        // Load bill data into table
        loadBillData();
        
        // Make frame visible
        setVisible(true);
    }
    
    /**
     * This method initializes all GUI components.
     * Creates table, scroll pane, and buttons.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("View All Bills");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create table with column names
        billsTable = new JTable();
        billsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        billsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        billsTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        // Create scroll pane for table
        scrollPane = new JScrollPane(billsTable);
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
        titleLabel.setBounds(300, 20, 200, 40);
        add(titleLabel);
        
        // Position table with scroll pane
        scrollPane.setBounds(50, 80, 700, 320);
        add(scrollPane);
        
        // Position buttons at bottom
        refreshButton.setBounds(280, 420, 120, 40);
        add(refreshButton);
        
        backButton.setBounds(420, 420, 120, 40);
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
            loadBillData();
            JOptionPane.showMessageDialog(this, 
                "Table refreshed successfully!", 
                "Refresh", 
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to respective dashboard
            // For simplicity, we'll return to admin dashboard
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method loads bill data from the database into the table.
     * It queries the Bills table and populates the JTable.
     */
    private void loadBillData() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            // Get database connection
            connection = DBConnection.getConnection();
            
            // SQL query to select all bills ordered by date (newest first)
            String sql = "SELECT * FROM Bills ORDER BY billDate DESC";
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
                    resultSet.getInt("billId"),
                    resultSet.getString("customerName"),
                    String.format("%.2f", resultSet.getDouble("totalAmount")),
                    resultSet.getString("billDate")
                };
                tableModel.addRow(row);
            }
            
            // Set table model to JTable
            billsTable.setModel(tableModel);
            
        } catch (ClassNotFoundException | SQLException e) {
            // Handle database errors
            JOptionPane.showMessageDialog(this, 
                "Error loading bill data: " + e.getMessage(), 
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
