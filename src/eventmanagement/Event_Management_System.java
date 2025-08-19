package eventmanagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Event_Management_System extends JFrame {
	Event_Management_System() {
		setTitle("Event Management System");
        setBounds(0, 0, 1366, 768); 

        ImageIcon originalImage = new ImageIcon("D:\\EventManagementSystem\\EventManagementSystem\\src\\Images\\bunch-flowers-leaves-table_1304-4187.jpg");
        Image scaledImage = originalImage.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
        ImageIcon i1 = new ImageIcon(scaledImage);
        
        JLabel l1 = new JLabel(i1);
        l1.setBounds(0, 0, getWidth(), getHeight()); // Set the size of the JLabel to match the size of the JFrame
        add(l1);
        
        JLabel headingLabel = new JLabel("<html><span style=' color: white;'>Event Management System</span></html>");
        headingLabel.setFont(new Font("Calibri", Font.BOLD, 34));
        headingLabel.setBounds(770, 150, 600, 40);
        l1.add(headingLabel);


        JButton b1 = new JButton("Customer");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(800, 300, 150, 50);
        l1.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Login1("customer").setVisible(true);
            }
        });

        JButton b2 = new JButton("Admin");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(1000, 300, 150, 50);
        l1.add(b2);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Login1("admin").setVisible(true);
            }
        });

        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximize the JFrame

        setVisible(true);
    }

    public static void main(String[] args) {
        Event_Management_System m = new Event_Management_System();
        conn c = new conn();
    }
}
