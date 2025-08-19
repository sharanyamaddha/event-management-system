
// viewAll.java
package eventmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class viewAll extends JFrame {

    public viewAll(String title, String tableName) {
        super(title);
        setBounds(300, 150, 900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window

        JTable table = new JTable();
        
        try {
            conn c = new conn();
            String query = "SELECT * FROM " + tableName;
            ResultSet rs = c.s.executeQuery(query);

            // Create a table model from the ResultSet
            table.setModel(buildTableModel(rs));

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching data: " + e.getMessage());
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
        setVisible(true);
    }

    // A utility method to convert a ResultSet into a TableModel
    public static DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();

        // Get column names
        int columnCount = metaData.getColumnCount();
        String[] columnNames = new String[columnCount];
        for (int i = 1; i <= columnCount; i++) {
            columnNames[i - 1] = metaData.getColumnName(i);
        }

        // Get row data
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                row[i - 1] = rs.getObject(i);
            }
            model.addRow(row);
        }
        return model;
    }

    // How to use this from your Dashboard.java
    /*
    venue.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae) {
            new viewAll("All Venues", "venue");
        }
    });
    */
}