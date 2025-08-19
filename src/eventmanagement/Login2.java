package eventmanagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class Login2 extends JFrame {
    JLabel l1, l2;
    JTextField t1;
    JPasswordField p1;
    JButton b1, b2, b3;
    String type;

    // Define the 'conn' class here
    class conn {
        Connection c;
        Statement s;

        public conn() {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                c = DriverManager.getConnection("jdbc:mysql://localhost:3306/sqlconnection", "root", "Abhi@2005");
                s = c.createStatement();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    Login2(String s1) {
        this.type = s1;
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Set to full-screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.WHITE);
        l1 = new JLabel("Username");
        l2 = new JLabel("Password");
        l1.setBounds(40, 20, 100, 30);
        l2.setBounds(40, 70, 100, 30);
        add(l1);
        add(l2);

        t1 = new JTextField();
        t1.setBounds(150, 20, 150, 30);
        add(t1);

        p1 = new JPasswordField();
        p1.setBounds(150, 70, 150, 30);
        add(p1);

        b1 = new JButton("Login");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(40, 120, 100, 30);
        add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    conn c1 = new conn();
                    String u = t1.getText();
                    String v = new String(p1.getPassword());
                    ResultSet rs = null;

                    String query = "select * from user where name=? and password=? and type=?";
                    PreparedStatement pst = c1.c.prepareStatement(query);
                    pst.setString(1, u);
                    pst.setString(2, v);
                    pst.setString(3, type);

                    rs = pst.executeQuery();

                    if (rs.next()) {
                        if ("admin".equals(type)) {
                            displayAllAppointments(c1);
                        } else if ("customer".equals(type)) {
                            new BookAppointment().setVisible(true);
                        }

                        setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid login");
                        new Event_Management_System().setVisible(true);
                        setVisible(false);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        b2 = new JButton("Cancel");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(150, 120, 100, 30);
        add(b2);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

        setLayout(null);
        setVisible(true);

        if ("customer".equals(type)) {
            customerButton();
        }
    }

    void customerButton() {
        JButton b3 = new JButton("Register");
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.setBounds(260, 120, 100, 30);
        add(b3);
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Register().setVisible(true);
            }
        });
    }
//
//    void displayAllAppointments(conn c1) {
//        JFrame frame = new JFrame("All Appointments");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        // Create columns header
//        String[] columns = {"Hospital", "Specialization", "Patient Name", "Mobile No", "Appointment Date"};
//
//        // Create a DefaultTableModel to store the data
//        DefaultTableModel model = new DefaultTableModel(columns, 0);
//
//        // Create a JTable with the model
//        JTable table = new JTable(model);
//
//        // Create a scroll pane to hold the table
//        JScrollPane scrollPane = new JScrollPane(table);
//
//        // Create delete button
//        b3 = new JButton("Delete");
//        b3.setBackground(Color.RED);
//        b3.setForeground(Color.WHITE);
//        b3.setBounds(40, 170, 100, 30);
//        frame.add(b3);
//
//        b3.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                int selectedRow = table.getSelectedRow();
//                if (selectedRow != -1) {
//                    deleteAppointment(c1, model, selectedRow);
//                } else {
//                    JOptionPane.showMessageDialog(null, "Please select an appointment to delete");
//                }
//            }
//        });
//
//        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
//
//        try {
//            // SQL query to retrieve all appointments
//            String query = "SELECT * FROM appointmentdetails";
//
//            // Create a PreparedStatement
//            PreparedStatement preparedStatement = c1.c.prepareStatement(query);
//
//            // Execute the query
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            // Populate the table with appointment details
//            while (resultSet.next()) {
//                String patientname = resultSet.getString("patientname");
//                String date = resultSet.getString("date");
//                String hospitalname = resultSet.getString("Hospital");
//                String Specialization = resultSet.getString("Specialization");
//                String mobileNo = resultSet.getString("mobileNo");
//                // Add a new row to the model
//                model.addRow(new Object[]{hospitalname, Specialization, patientname, mobileNo, date});
//            }
//
//            // Close resources
//            resultSet.close();
//            preparedStatement.close();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        frame.setSize(400, 300);
//        frame.setLocationRelativeTo(null);
//        frame.setVisible(true);
//    }
//
//    void deleteAppointment(conn c1, DefaultTableModel model, int selectedRow) {
//        try {
//            String patientName = (String) model.getValueAt(selectedRow, 2);
//            String date = (String) model.getValueAt(selectedRow, 4);
//
//            String deleteQuery = "DELETE FROM appointmentdetails WHERE patientname=? AND date=?";
//            PreparedStatement deleteStatement = c1.c.prepareStatement(deleteQuery);
//            deleteStatement.setString(1, patientName);
//            deleteStatement.setString(2, date);
//
//            int rowsAffected = deleteStatement.executeUpdate();
//
//            if (rowsAffected > 0) {
//                JOptionPane.showMessageDialog(null, "Appointment deleted successfully!");
//                model.removeRow(selectedRow);
//            } else {
//                JOptionPane.showMessageDialog(null, "Error deleting appointment.");
//            }
//
//            deleteStatement.close();
//        } catch (SQLException ex) {
//            ex.printStackTrace();
//        }
//    }

    public static void main(String[] args) {
        new Login2("admin");
    }
}
