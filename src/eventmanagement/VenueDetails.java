package eventmanagement;

import javax.swing.*;
import java.awt.*;
import java.net.MalformedURLException;
import java.net.URL;

public class VenueDetails extends JFrame {
    public VenueDetails(String venueName, String imageUrl, int price, int capacity, String facilities, String description) {
        setBounds(400, 200, 800, 600); // Set the size and position of the frame
        setLayout(null);

        JLabel nameLabel = new JLabel("Venue Name: " + venueName);
        nameLabel.setBounds(20, 20, 300, 20);
        add(nameLabel);

        JLabel priceLabel = new JLabel("Price: $" + price);
        priceLabel.setBounds(20, 50, 300, 20);
        add(priceLabel);

        JLabel capacityLabel = new JLabel("Capacity: " + capacity + " people");
        capacityLabel.setBounds(20, 80, 300, 20);
        add(capacityLabel);

        JLabel facilitiesLabel = new JLabel("Facilities:");
        facilitiesLabel.setBounds(20, 110, 100, 20);
        add(facilitiesLabel);

        JTextArea facilitiesTextArea = new JTextArea(facilities);
        JScrollPane facilitiesScrollPane = new JScrollPane(facilitiesTextArea);
        facilitiesScrollPane.setBounds(120, 110, 450, 60);
        add(facilitiesScrollPane);

        JLabel descriptionLabel = new JLabel("Description:");
        descriptionLabel.setBounds(20, 180, 100, 20);
        add(descriptionLabel);

        JTextArea descriptionTextArea = new JTextArea(description);
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionTextArea);
        descriptionScrollPane.setBounds(120, 180, 450, 100);
        add(descriptionScrollPane);

        JLabel imageLabel = new JLabel("Image:");
        imageLabel.setBounds(20, 290, 100, 20);
        add(imageLabel);

        JLabel imageDisplayLabel = new JLabel();
        imageDisplayLabel.setBounds(120, 290, 300, 200);
        add(imageDisplayLabel);

        try {
            // Load the image from the direct URL
            URL url = new URL(imageUrl);
            ImageIcon imageIcon = new ImageIcon(url);
            Image image = imageIcon.getImage().getScaledInstance(300, 200, Image.SCALE_DEFAULT);
            imageIcon = new ImageIcon(image);
            imageDisplayLabel.setIcon(imageIcon);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}
