package eventmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChooseMenuPanel extends JPanel {
    public ChooseMenuPanel() {
    	setBounds(0, 0, 1366, 768);
        setBackground(Color.WHITE);
        setLayout(null);

        JLabel label = new JLabel("Choose Your Menu");
        label.setBounds(200, 50, 150, 30);
        add(label);

        JButton option1 = new JButton("Option 1");
        option1.setBounds(200, 100, 150, 30);
        option1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                JOptionPane.showMessageDialog(null, "Option 1 Selected");
            }
        });
        add(option1);

        JButton option2 = new JButton("Option 2");
        option2.setBounds(200, 150, 150, 30);
        option2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                JOptionPane.showMessageDialog(null, "Option 2 Selected");
            }
        });
        add(option2);

        JButton backButton = new JButton("Back");
        backButton.setBounds(200, 200, 150, 30);
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                setVisible(false);
                new Dashboard2().setVisible(true);
            }
        });
        add(backButton);
    }
}
