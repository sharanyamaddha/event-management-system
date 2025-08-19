
// MyEvents.java
package eventmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MyEvents extends JFrame {
    
    private JTable table;
    private DefaultTableModel model;
    private String username;

    public MyEvents(String loggedInUsername) {
        this.username = loggedInUsername;
        setTitle("My Booked Events");
        setBounds(300, 150, 900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table setup
        String[] columnNames = {"Event Type", "Venue", "Caterer", "Photographer", "Date"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        loadEvents();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Panel for the button
        JPanel buttonPanel = new JPanel();
        JButton cancelButton = new JButton("Cancel Selected Event");
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        cancelButton.addActionListener(e -> cancelSelectedEvent());
        
        setVisible(true);
    }

    private void loadEvents() {
        try {
            conn c = new conn();
            String query = "SELECT type, venue, caterer, photographer, date FROM event WHERE customer_name = ?";
            PreparedStatement ps = c.connection.prepareStatement(query);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("type"),
                    rs.getString("venue"),
                    rs.getString("caterer"),
                    rs.getString("photographer"),
                    rs.getString("date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void cancelSelectedEvent() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an event to cancel.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Get unique data from the selected row to identify it in the database
        String eventType = (String) model.getValueAt(selectedRow, 0);
        String eventDate = (String) model.getValueAt(selectedRow, 4);

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this event?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                conn c = new conn();
                String query = "DELETE FROM event WHERE customer_name = ? AND type = ? AND date = ?";
                PreparedStatement ps = c.connection.prepareStatement(query);
                ps.setString(1, username);
                ps.setString(2, eventType);
                ps.setString(3, eventDate);

                int rowsAffected = ps.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Event cancelled successfully!");
                    model.removeRow(selectedRow); // Remove from table view
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error cancelling event.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}