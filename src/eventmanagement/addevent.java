package eventmanagement;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
// It seems you have this import but aren't using it.
// You could replace the date JTextField with a JDatePicker for a better UI.
import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.UtilDateModel;

public class addevent extends JFrame {
    JButton b1, b2;
    private JPanel contentPane;
    private JTextField t1;
    // FIX #1: This ArrayList will now hold each unique JComboBox.
    ArrayList<JComboBox<String>> t = new ArrayList<>();
    private String customerName;

    addevent(String loggedInUsername) {
        this.customerName = loggedInUsername;
        conn c = new conn();
        setBounds(450, 200, 1000, 450);
        contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblReserveRoomNumber = new JLabel("Book The Event :");
        lblReserveRoomNumber.setBounds(50, 5, 140, 50);
        contentPane.add(lblReserveRoomNumber);

        ArrayList<ArrayList<String>> lab = new ArrayList<>();
        String[] sw = new String[]{"Event Type", "Venue", "Photographer", "Caterer", "Date"};

        ArrayList<String> aList = new ArrayList<>();
        aList.add("Marriage");
        aList.add("Birthday");
        aList.add("Anniversary");
        aList.add("Corporate Event");
        lab.add(aList);

        String v1 = "SELECT Name FROM venue";
        String v2 = "SELECT name FROM photographer";
        String v3 = "SELECT caterer FROM catering";
        String[] queries = new String[]{v1, v2, v3};

        for (int i = 0; i < 3; i++) {
            try {
                ArrayList<String> ob = new ArrayList<>();
                ResultSet rs = c.s.executeQuery(queries[i]);
                while (rs.next()) {
                    ob.add(rs.getString(1));
                }
                lab.add(ob);
            } catch (SQLException ex) {
                Logger.getLogger(addevent.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        int j = 0;
        Iterator<ArrayList<String>> itr = lab.iterator();
        for (int i = 0; i < 5; i++) {
            JLabel l1 = new JLabel(sw[i]);
            l1.setForeground(new Color(25, 25, 112));
            l1.setFont(new Font("Tahoma", Font.BOLD, 14));
            l1.setBounds(64, 70 + j, 102, 22);
            contentPane.add(l1);

            if (i == 4) {
                t1 = new JTextField();
                t1.setBounds(170, 70 + j, 156, 20);
                contentPane.add(t1);
            } else {
                ArrayList<String> r = itr.next();
                // FIX #1: Create a NEW JComboBox for each iteration.
                JComboBox<String> newComboBox = new JComboBox<>(r.toArray(new String[0]));
                newComboBox.setBounds(170, 70 + j, 154, 20);
                newComboBox.setBackground(Color.BLACK);
                newComboBox.setForeground(Color.WHITE);
                contentPane.add(newComboBox);
                // FIX #1: Add the unique ComboBox to the list.
                t.add(newComboBox);
            }
            j += 40;
        }

        b1 = new JButton("Add Event");
        b1.setBounds(64, 70 + j, 111, 33);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        contentPane.add(b1);
        b1.addActionListener(new ActionListener() {
            // FIX #2: REMOVED the extra "private String customerName;" declaration from here.
            
            public void actionPerformed(ActionEvent ae) {
                try {
                    String type = (String) t.get(0).getSelectedItem();
                    String venue = (String) t.get(1).getSelectedItem();
                    String photographer = (String) t.get(2).getSelectedItem();
                    String caterer = (String) t.get(3).getSelectedItem();
                    String date = t1.getText();

                    conn c = new conn();
                    String query = "INSERT INTO event (type, venue, caterer, photographer, date, customer_name) VALUES (?, ?, ?, ?, ?, ?)";
                    
                    PreparedStatement ps = c.connection.prepareStatement(query);
                    ps.setString(1, type);
                    ps.setString(2, venue);
                    ps.setString(3, caterer);
                    ps.setString(4, photographer);
                    ps.setString(5, date);
                    // FIX #2: Now this correctly refers to the customerName from the outer class.
                    ps.setString(6, addevent.this.customerName); 
                    
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Event Successfully Added!");
                    setVisible(false);

                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error while adding event.");
                }
            }
        });

        b2 = new JButton("Back");
        b2.setBounds(198, 70 + j, 111, 33);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        contentPane.add(b2);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                setVisible(false);
                // Go back to dashboard, passing the username back if needed.
                // new Dashboard2(customerName).setVisible(true); 
            }
        });
        
        contentPane.setBackground(Color.WHITE);
        setVisible(true);
    }
    
    // FIX #3: The main method now provides a test username to prevent compilation errors.
    public static void main(String args[]) {
        new addevent("testuser");
    }
}