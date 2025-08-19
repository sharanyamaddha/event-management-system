
package eventmanagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login1 extends JFrame {
    JLabel l1, l2;
    JTextField t1;
    JPasswordField p1;
    JButton b1, b2;
    String type;

    Login1(String s1) {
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
                    @SuppressWarnings("deprecation")
                    String v = p1.getText();
                    ResultSet rs = null;

                    if (type == "admin") {
                        String q = "select * from user where name='" + u + "' and password='" + v + "' and type ='"
                                + "admin" + "'";
                        rs = c1.s.executeQuery(q);
                        System.out.print(q);
                    } else if (type == "customer") {
                        String q = "select * from user where name='" + u + "' and password='" + v + "' and type ='"
                                + "customer" + "'";
                        rs = c1.s.executeQuery(q);
                        System.out.print(q);
                    }

                    if (rs.next()) {
                        if (type == "admin")
                            new Dashboard().setVisible(true);
                        else if (type == "customer")
                            new Dashboard2(u).setVisible(true);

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
     // Inside the ActionListener for your "Login" button in Login1.java
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    conn c1 = new conn();
                    String u = t1.getText(); // username
                    String v = new String(p1.getPassword()); // password
                    
                    // Use PreparedStatement to prevent SQL Injection!
                    String q = "SELECT * FROM user WHERE name=? AND password=? AND type=?";
                    PreparedStatement ps = c1.connection.prepareStatement(q);
                    ps.setString(1, u);
                    ps.setString(2, v);
                    ps.setString(3, type);
                    
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        // Login successful
                        setVisible(false); // Hide the login window
                        
                        if ("admin".equals(type)) {
                            new Dashboard().setVisible(true);
                        } else if ("customer".equals(type)) {
                            // Pass the username to the dashboard!
                            new Dashboard2(u).setVisible(true); 
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid username or password");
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

        if (type == "customer") {
            Customer();
        }
    }

    void Customer() {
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
}