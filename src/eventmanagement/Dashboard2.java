
package eventmanagement;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Dashboard2 extends JFrame {
    private String username;

    Dashboard2(String loggedInUsername) {
        this.username = loggedInUsername;

        // --- Frame Setup ---
        setTitle("Customer Dashboard - Event Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // --- Main Panel with BorderLayout ---
        JPanel mainPanel = new JPanel(new BorderLayout());
        setContentPane(mainPanel);

        // --- WEST: Navigation Sidebar ---
        JPanel sidebar = new JPanel();
        // Use GridLayout for a neat vertical stack of buttons
        sidebar.setLayout(new GridLayout(6, 1, 10, 10)); // (rows, cols, h-gap, v-gap)
        sidebar.setBorder(new EmptyBorder(20, 10, 20, 10)); // Padding
        sidebar.setPreferredSize(new Dimension(220, 0)); // Set preferred width
        sidebar.setBackground(new Color(235, 235, 235)); // A light grey background
        
        // Create JButtons instead of JMenuItems
        JButton addEventButton = new JButton("Add a New Event");
        JButton myEventsButton = new JButton("My Booked Events");
        JButton logoutButton = new JButton("Logout");

        // Style the buttons for a cleaner look
        styleNavButton(addEventButton);
        styleNavButton(myEventsButton);
        styleNavButton(logoutButton);

        // Add ActionListeners
        addEventButton.addActionListener(ae -> new addevent(username).setVisible(true));
        myEventsButton.addActionListener(ae -> new MyEvents(username));
        logoutButton.addActionListener(ae -> {
            setVisible(false);
            new Event_Management_System().setVisible(true);
        });

        // Add buttons to the sidebar
        sidebar.add(addEventButton);
        sidebar.add(myEventsButton);
        sidebar.add(new JLabel()); // An empty label for spacing
        sidebar.add(new JLabel()); // An empty label for spacing
        sidebar.add(new JLabel()); // An empty label for spacing
        sidebar.add(logoutButton);
        
        // Add the sidebar to the WEST region of the main panel
        mainPanel.add(sidebar, BorderLayout.WEST);


        // --- NORTH: Welcome Message ---
        JLabel welcomeLabel = new JLabel("Welcome, " + username);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        welcomeLabel.setBorder(new EmptyBorder(10, 10, 10, 10)); // Padding
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);

        // --- CENTER: Background Image ---
        ImageIcon i1 = new ImageIcon("D:\\EventManagementSystem\\EventManagementSystem\\src\\Images\\abstract-blur-wedding-hall_1203-8779.jpg");
        Image i2 = i1.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        JLabel backgroundLabel = new JLabel(new ImageIcon(i2));
        mainPanel.add(backgroundLabel, BorderLayout.CENTER);

        setVisible(true);
    }
    
    // A helper method to style our navigation buttons consistently
    private void styleNavButton(JButton button) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(50, 50, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }


    public static void main(String args[]) {
        new Dashboard2("testcustomer");
    }
}