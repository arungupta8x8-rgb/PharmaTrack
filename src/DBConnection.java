import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * 
 * This class handles the database connection for the PharmaTrack system.
 * It provides a static method to get a connection to the MySQL database.
 * 
 * Purpose:
 * - Establish connection to MySQL database
 * - Provide connection object to other classes
 * - Handle connection parameters (URL, username, password)
 * 
 * Database: PharmaTrackDB
 * MySQL Port: 3306 (default)
 */

public class DBConnection {
    
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/PharmaTrackDB";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Ram972ar@"; // Change this to your MySQL password
    
    /**
     * This method creates and returns a connection to the database.
     * 
     * @return Connection object to the database
     * @throws SQLException if connection fails
     * @throws ClassNotFoundException if MySQL driver is not found
     */
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load the MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Establish and return the connection
        Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return connection;
    }
    
    /**
     * This method creates and returns a connection to MySQL server (without database).
     * Used for creating the database initially.
     * 
     * @return Connection object to MySQL server
     * @throws SQLException if connection fails
     * @throws ClassNotFoundException if MySQL driver is not found
     */
    public static Connection getServerConnection() throws SQLException, ClassNotFoundException {
        // Load the MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Connect to MySQL server (without specifying database)
        String serverURL = "jdbc:mysql://localhost:3306/";
        Connection connection = DriverManager.getConnection(serverURL, USERNAME, PASSWORD);
        return connection;
    }
}
