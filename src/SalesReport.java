import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

/**
 * SalesReport.java
 * 
 * This class displays sales analytics and reports for admin users.
 * Only admin can access this feature to view business insights.
 * 
 * Purpose:
 * - Display total number of bills
 * - Display total revenue
 * - Show best selling medicines
 * - Show low stock medicines
 * - Provide business insights
 * 
 * Report Sections:
 * 1. Summary Statistics (Total Bills, Total Revenue)
 * 2. Best Selling Medicines (Top 5 by quantity sold)
 * 3. Low Stock Medicines (Stock below 10 units)
 */

public class SalesReport extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JLabel totalBillsLabel;
    private JLabel totalRevenueLabel;
    private JTextField totalBillsField;
    private JTextField totalRevenueField;
    private JTable bestSellingTable;
    private JScrollPane bestSellingScrollPane;
    private JTable lowStockTable;
    private JScrollPane lowStockScrollPane;
    private JButton refreshButton;
    private JButton backButton;
    
    // Table column names
    private static final String[] BEST_SELLING_COLUMNS = {
        "Medicine ID", "Medicine Name", "Total Sold"
    };
    
    private static final String[] LOW_STOCK_COLUMNS = {
        "Medicine ID", "Medicine Name", "Current Stock"
    };
    
    /**
     * Constructor to initialize the sales report screen.
     * Sets up the frame, adds components, and loads report data.
     */
    public SalesReport() {
        // Set frame properties
        setTitle("Sales Report - PharmaTrack");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null); // Center the window
        
        // Set background color
        getContentPane().setBackground(new Color(224, 242, 241));
        
        // Initialize components
        initializeComponents();
        
        // Add components to frame
        addComponents();
        
        // Load report data
        loadReportData();
        
        // Make frame visible
        setVisible(true);
    }
    
    /**
     * This method initializes all GUI components.
     * Creates labels, text fields, tables, and buttons.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("Sales Report");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create summary labels
        totalBillsLabel = new JLabel("Total Bills:");
        totalBillsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        totalRevenueLabel = new JLabel("Total Revenue:");
        totalRevenueLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Create summary fields
        totalBillsField = new JTextField();
        totalBillsField.setFont(new Font("Arial", Font.BOLD, 14));
        totalBillsField.setEditable(false);
        totalBillsField.setBackground(Color.WHITE);
        
        totalRevenueField = new JTextField();
        totalRevenueField.setFont(new Font("Arial", Font.BOLD, 14));
        totalRevenueField.setEditable(false);
        totalRevenueField.setBackground(Color.WHITE);
        
        // Create best selling medicines table
        bestSellingTable = new JTable();
        bestSellingTable.setFont(new Font("Arial", Font.PLAIN, 12));
        bestSellingTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        bestSellingTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        bestSellingScrollPane = new JScrollPane(bestSellingTable);
        bestSellingScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // Create low stock medicines table
        lowStockTable = new JTable();
        lowStockTable.setFont(new Font("Arial", Font.PLAIN, 12));
        lowStockTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        lowStockTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        lowStockScrollPane = new JScrollPane(lowStockTable);
        lowStockScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // Create buttons
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setBackground(new Color(0, 150, 136));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(this);
        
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
        titleLabel.setBounds(400, 20, 200, 40);
        add(titleLabel);
        
        // Position summary statistics
        totalBillsLabel.setBounds(50, 80, 120, 30);
        add(totalBillsLabel);
        totalBillsField.setBounds(180, 80, 200, 30);
        add(totalBillsField);
        
        totalRevenueLabel.setBounds(400, 80, 120, 30);
        add(totalRevenueLabel);
        totalRevenueField.setBounds(530, 80, 200, 30);
        add(totalRevenueField);
        
        // Position best selling medicines table
        JLabel bestSellingLabel = new JLabel("Best Selling Medicines (Top 5)");
        bestSellingLabel.setFont(new Font("Arial", Font.BOLD, 14));
        bestSellingLabel.setForeground(new Color(0, 96, 100));
        bestSellingLabel.setBounds(50, 130, 250, 30);
        add(bestSellingLabel);
        
        bestSellingScrollPane.setBounds(50, 170, 400, 250);
        add(bestSellingScrollPane);
        
        // Position low stock medicines table
        JLabel lowStockLabel = new JLabel("Low Stock Medicines (Below 10)");
        lowStockLabel.setFont(new Font("Arial", Font.BOLD, 14));
        lowStockLabel.setForeground(new Color(0, 96, 100));
        lowStockLabel.setBounds(500, 130, 250, 30);
        add(lowStockLabel);
        
        lowStockScrollPane.setBounds(500, 170, 400, 250);
        add(lowStockScrollPane);
        
        // Position buttons at bottom
        refreshButton.setBounds(400, 580, 120, 40);
        add(refreshButton);
        
        backButton.setBounds(540, 580, 120, 40);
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
            loadReportData();
            JOptionPane.showMessageDialog(this, 
                "Report refreshed successfully!", 
                "Refresh", 
                JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == backButton) {
            // Handle back button click - return to admin dashboard
            new AdminDashboard();
            dispose();
        }
    }
    
    /**
     * This method loads all report data from the database.
     * Loads summary statistics, best selling medicines, and low stock medicines.
     */
    private void loadReportData() {
        // Load summary statistics
        loadSummaryStatistics();
        
        // Load best selling medicines
        loadBestSellingMedicines();
        
        // Load low stock medicines
        loadLowStockMedicines();
    }
    
    /**
     * This method loads summary statistics (total bills and total revenue).
     */
    private void loadSummaryStatistics() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            
            // Get total number of bills
            String countSQL = "SELECT COUNT(*) as total FROM Bills";
            preparedStatement = connection.prepareStatement(countSQL);
            resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                totalBillsField.setText(String.valueOf(resultSet.getInt("total")));
            }
            
            // Get total revenue
            String revenueSQL = "SELECT SUM(totalAmount) as revenue FROM Bills";
            preparedStatement = connection.prepareStatement(revenueSQL);
            resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()) {
                double revenue = resultSet.getDouble("revenue");
                totalRevenueField.setText(String.format("%.2f", revenue));
            }
            
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error loading summary statistics: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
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
     * This method loads the best selling medicines (top 5 by quantity sold).
     */
    private void loadBestSellingMedicines() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            
            // SQL query to get top 5 best selling medicines
            String sql = "SELECT m.medicineId, m.medicineName, SUM(bi.quantity) as totalSold " +
                        "FROM BillItems bi " +
                        "JOIN Medicine m ON bi.medicineId = m.medicineId " +
                        "GROUP BY bi.medicineId " +
                        "ORDER BY totalSold DESC " +
                        "LIMIT 5";
            
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            
            // Create table model
            DefaultTableModel tableModel = new DefaultTableModel();
            
            // Add column names
            for (String columnName : BEST_SELLING_COLUMNS) {
                tableModel.addColumn(columnName);
            }
            
            // Add rows from result set
            while (resultSet.next()) {
                Object[] row = {
                    resultSet.getString("medicineId"),
                    resultSet.getString("medicineName"),
                    resultSet.getInt("totalSold")
                };
                tableModel.addRow(row);
            }
            
            // Set table model
            bestSellingTable.setModel(tableModel);
            
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error loading best selling medicines: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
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
     * This method loads medicines with low stock (below 10 units).
     */
    private void loadLowStockMedicines() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        
        try {
            connection = DBConnection.getConnection();
            
            // SQL query to get medicines with stock below 10
            String sql = "SELECT medicineId, medicineName, quantity FROM Medicine WHERE quantity < 10 ORDER BY quantity ASC";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            
            // Create table model
            DefaultTableModel tableModel = new DefaultTableModel();
            
            // Add column names
            for (String columnName : LOW_STOCK_COLUMNS) {
                tableModel.addColumn(columnName);
            }
            
            // Add rows from result set
            while (resultSet.next()) {
                Object[] row = {
                    resultSet.getString("medicineId"),
                    resultSet.getString("medicineName"),
                    resultSet.getInt("quantity")
                };
                tableModel.addRow(row);
            }
            
            // Set table model
            lowStockTable.setModel(tableModel);
            
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error loading low stock medicines: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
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
}
