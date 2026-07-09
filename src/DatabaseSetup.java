import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 * DatabaseSetup.java
 * 
 * This class is responsible for setting up the database and creating all required tables.
 * It should be run once before starting the application for the first time.
 * 
 * Purpose:
 * - Create the PharmaTrackDB database if it doesn't exist
 * - Create all required tables (Admin, Employee, Medicine, Bills, BillItems)
 * - Insert default admin account
 * - Display success/error messages
 * 
 * Tables Created:
 * 1. Admin - Stores admin login credentials
 * 2. Employee - Stores employee information
 * 3. Medicine - Stores medicine inventory details
 * 4. Bills - Stores bill header information
 * 5. BillItems - Stores individual items in each bill
 */

public class DatabaseSetup {
    
    /**
     * Main method to run the database setup.
     * This method will:
     * 1. Create the database
     * 2. Create all tables
     * 3. Insert default admin
     */
    public static void main(String[] args) {
        try {
            // Step 1: Create the database
            createDatabase();
            
            // Step 2: Create all tables
            createTables();
            
            // Step 3: Insert default admin account
            insertDefaultAdmin();
            
            // Display success message
            JOptionPane.showMessageDialog(null, 
                "Database setup completed successfully!\n\n" +
                "Database: PharmaTrackDB\n" +
                "Default Admin Username: admin\n" +
                "Default Admin Password: admin123",
                "Setup Complete", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            // Display error message if setup fails
            JOptionPane.showMessageDialog(null, 
                "Database setup failed!\n\nError: " + e.getMessage(),
                "Setup Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * This method creates the PharmaTrackDB database if it doesn't exist.
     * It connects to MySQL server first, then creates the database.
     */
    private static void createDatabase() throws SQLException, ClassNotFoundException {
        Connection connection = null;
        Statement statement = null;
        
        try {
            // Get connection to MySQL server (without database)
            connection = DBConnection.getServerConnection();
            statement = connection.createStatement();
            
            // SQL query to create database if it doesn't exist
            String sql = "CREATE DATABASE IF NOT EXISTS PharmaTrackDB";
            statement.executeUpdate(sql);
            
            System.out.println("Database created or already exists.");
            
        } finally {
            // Close resources in finally block to ensure they are always closed
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        }
    }
    
    /**
     * This method creates all required tables in the database.
     * It creates tables in the correct order considering foreign key relationships.
     */
    private static void createTables() throws SQLException, ClassNotFoundException {
        Connection connection = null;
        Statement statement = null;
        
        try {
            // Get connection to the database
            connection = DBConnection.getConnection();
            statement = connection.createStatement();
            
            // Create Admin table
            String createAdminTable = "CREATE TABLE IF NOT EXISTS Admin (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "username VARCHAR(50) NOT NULL UNIQUE, " +
                "password VARCHAR(50) NOT NULL)";
            statement.executeUpdate(createAdminTable);
            System.out.println("Admin table created.");
            
            // Create Employee table
            String createEmployeeTable = "CREATE TABLE IF NOT EXISTS Employee (" +
                "employeeId VARCHAR(20) PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "mobile VARCHAR(15), " +
                "username VARCHAR(50) NOT NULL UNIQUE, " +
                "password VARCHAR(50) NOT NULL, " +
                "role VARCHAR(20) NOT NULL)";
            statement.executeUpdate(createEmployeeTable);
            System.out.println("Employee table created.");
            
            // Create Medicine table
            String createMedicineTable = "CREATE TABLE IF NOT EXISTS Medicine (" +
                "medicineId VARCHAR(20) PRIMARY KEY, " +
                "medicineName VARCHAR(100) NOT NULL, " +
                "company VARCHAR(100), " +
                "category VARCHAR(50), " +
                "batchNo VARCHAR(50), " +
                "expiryDate DATE, " +
                "purchasePrice DECIMAL(10,2), " +
                "sellingPrice DECIMAL(10,2), " +
                "quantity INT DEFAULT 0)";
            statement.executeUpdate(createMedicineTable);
            System.out.println("Medicine table created.");
            
            // Create Bills table
            String createBillsTable = "CREATE TABLE IF NOT EXISTS Bills (" +
                "billId INT PRIMARY KEY AUTO_INCREMENT, " +
                "customerName VARCHAR(100), " +
                "totalAmount DECIMAL(10,2), " +
                "billDate DATETIME DEFAULT CURRENT_TIMESTAMP)";
            statement.executeUpdate(createBillsTable);
            System.out.println("Bills table created.");
            
            // Create BillItems table
            String createBillItemsTable = "CREATE TABLE IF NOT EXISTS BillItems (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "billId INT, " +
                "medicineId VARCHAR(20), " +
                "quantity INT, " +
                "price DECIMAL(10,2), " +
                "FOREIGN KEY (billId) REFERENCES Bills(billId), " +
                "FOREIGN KEY (medicineId) REFERENCES Medicine(medicineId))";
            statement.executeUpdate(createBillItemsTable);
            System.out.println("BillItems table created.");
            
        } finally {
            // Close resources
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        }
    }
    
    /**
     * This method inserts the default admin account into the Admin table.
     * Default credentials: username = admin, password = admin123
     * It checks if admin already exists before inserting to avoid duplicates.
     */
    private static void insertDefaultAdmin() throws SQLException, ClassNotFoundException {
        Connection connection = null;
        PreparedStatement checkStatement = null;
        PreparedStatement insertStatement = null;
        ResultSet resultSet = null;
        
        try {
            // Get connection to the database
            connection = DBConnection.getConnection();
            
            // First, check if admin already exists
            String checkSQL = "SELECT * FROM Admin WHERE username = ?";
            checkStatement = connection.prepareStatement(checkSQL);
            checkStatement.setString(1, "admin");
            resultSet = checkStatement.executeQuery();
            
            // If admin doesn't exist, insert default admin
            if (!resultSet.next()) {
                String insertSQL = "INSERT INTO Admin (username, password) VALUES (?, ?)";
                insertStatement = connection.prepareStatement(insertSQL);
                insertStatement.setString(1, "admin");
                insertStatement.setString(2, "admin123");
                insertStatement.executeUpdate();
                System.out.println("Default admin account created.");
            } else {
                System.out.println("Admin account already exists.");
            }
            
        } finally {
            // Close all resources in reverse order of creation
            if (resultSet != null) {
                resultSet.close();
            }
            if (insertStatement != null) {
                insertStatement.close();
            }
            if (checkStatement != null) {
                checkStatement.close();
            }
            if (connection != null) {
                connection.close();
            }
        }
    }
}
