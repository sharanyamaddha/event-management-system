
// Dashboard.java
package eventmanagement;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame {
    Dashboard() {
        super("EVENT MANAGEMENT SYSTEM");
        setBounds(0, 0, 1366, 768);

        ImageIcon scaledImage = new ImageIcon("D:\\EventManagementSystem\\EventManagementSystem\\src\\Images\\elegant-wedding-reception-area_160672-6143.jpg");

        Image originalImage = scaledImage.getImage().getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
        ImageIcon i1 = new ImageIcon(originalImage);
        JLabel NewLabel = new JLabel(i1);
        NewLabel.setBounds(0, 0, getWidth(), getHeight());
        add(NewLabel);

        JLabel AirlineManagementSystem = new JLabel("Origami Crane Wedding Planners Welcomes You");
        AirlineManagementSystem.setBackground(Color.WHITE);
        AirlineManagementSystem.setForeground(Color.BLACK);
        AirlineManagementSystem.setFont(new Font("Tahoma", Font.PLAIN, 46));
        AirlineManagementSystem.setBounds(200, 60, 1000, 85);
        NewLabel.add(AirlineManagementSystem);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu jm1 = new JMenu("Reception");
        jm1.setForeground(Color.RED);
        menuBar.add(jm1);

        JMenuItem a1 = new JMenuItem("Admin");
        jm1.add(a1);

        JMenuItem a2 = new JMenuItem("Add Venue");
        jm1.add(a2);
        a2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String s[] = new String[]{"id", "name", "image_url", "price", "capacity", "facilities", "description"};
                    setVisible(false);
                    new addtodb(s, "venue").setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        JMenuItem a3 = new JMenuItem("Add Photographer");
        jm1.add(a3);
        a3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String s[] = new String[]{"id", "name", "contact_id", "price", "duration"};
                    setVisible(false);
                    new addtodb(s, "photographer").setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        JMenuItem a4 = new JMenuItem("Add Caterer");
        jm1.add(a4);
        a4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String s[] = new String[]{"id", "Caterer", "Menu", "Budget/Plate"};
                    setVisible(false);
                    new addtodb(s, "caterer").setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        JMenuItem b2 = new JMenuItem("Back");
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    setVisible(false);
                    new Event_Management_System().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        jm1.add(b2);

        JMenu jm2 = new JMenu("EVENT MANAGEMENT");
        jm2.setForeground(Color.BLUE);
        menuBar.add(jm2);

     // Inside Dashboard.java
        JMenuItem venue = new JMenuItem("Venue");
        jm2.add(venue);
        venue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                // This opens the ViewAll window with a specific title and table name
                new viewAll("All Available Venues", "venue"); 
            }
        });

     // Inside Dashboard.java
        JMenuItem photographer = new JMenuItem("Photographer");
        jm2.add(photographer);
        photographer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                // We reuse ViewAll, just with a different title and table name
                new viewAll("All Available Photographers", "photographer");
            }
        });

     // Inside Dashboard.java
        JMenuItem caterer = new JMenuItem("Caterer");
        jm2.add(caterer);
        caterer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                // Reusing it one more time
                new viewAll("All Available Caterers", "catering");
            }
        });

        setLayout(null);
        setVisible(true);
    }

    public static void main(String args[]) {
        Dashboard d = new Dashboard();
    }
}