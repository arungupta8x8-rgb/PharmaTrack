import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * About.java
 * 
 * This class displays information about the PharmaTrack project.
 * It provides details about the project, developer, and technology used.
 * 
 * Purpose:
 * - Display project name and description
 * - Show developer information
 * - List technologies used
 * - Display version number
 * - Provide close button to return
 * 
 * Information Displayed:
 * - Project Name
 * - Project Description
 * - Developer
 * - Technology Stack
 * - Version
 */

public class About extends JFrame implements ActionListener {
    
    // Declare GUI components
    private JLabel titleLabel;
    private JTextArea infoTextArea;
    private JButton closeButton;
    private JScrollPane scrollPane;
    
    /**
     * Constructor to initialize the about screen.
     * Sets up the frame, adds components, and configures the layout.
     */
    public About() {
        // Set frame properties
        setTitle("About - PharmaTrack");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Only close this window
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
     * Creates labels, text area, and button.
     */
    private void initializeComponents() {
        // Create title label
        titleLabel = new JLabel("About PharmaTrack");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 96, 100));
        
        // Create text area with project information
        infoTextArea = new JTextArea();
        infoTextArea.setFont(new Font("Arial", Font.PLAIN, 14));
        infoTextArea.setEditable(false); // Read-only
        infoTextArea.setBackground(new Color(224, 242, 241));
        
        // Set the information text
        String infoText = "Project Name: PharmaTrack\n" +
                         "              Smart Pharmacy Inventory & Billing System\n\n" +
                         "Description:\n" +
                         "PharmaTrack is a comprehensive pharmacy management system\n" +
                         "designed to streamline inventory management and billing\n" +
                         "operations for pharmacies of all sizes.\n\n" +
                         "Developer:\n" +
                         "B.Tech Student Project\n\n" +
                         "Technology Stack:\n" +
                         "- Core Java (Java SE)\n" +
                         "- Java Swing (GUI)\n" +
                         "- JDBC (Database Connectivity)\n" +
                         "- MySQL (Database)\n\n" +
                         "Version: 1.0\n\n" +
                         "Features:\n" +
                         "- Admin and Cashier Login\n" +
                         "- Medicine Inventory Management\n" +
                         "- Stock Management\n" +
                         "- Billing System\n" +
                         "- Sales Reports\n" +
                         "- Employee Registration\n\n" +
                         "© 2024 PharmaTrack. All Rights Reserved.";
        
        infoTextArea.setText(infoText);
        
        // Create scroll pane for text area
        scrollPane = new JScrollPane(infoTextArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        // Create close button
        closeButton = new JButton("Close");
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setBackground(new Color(183, 28, 28));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.addActionListener(this);
    }
    
    /**
     * This method adds all components to the frame with manual positioning.
     * Uses setBounds() to position each component.
     */
    private void addComponents() {
        // Position title label at top center
        titleLabel.setBounds(140, 20, 220, 40);
        add(titleLabel);
        
        // Position text area with scroll pane
        scrollPane.setBounds(50, 80, 400, 280);
        add(scrollPane);
        
        // Position close button at bottom center
        closeButton.setBounds(190, 380, 120, 40);
        add(closeButton);
    }
    
    /**
     * This method handles button click events.
     * 
     * @param e The ActionEvent object
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == closeButton) {
            // Handle close button click - dispose this window only
            dispose();
        }
    }
}
