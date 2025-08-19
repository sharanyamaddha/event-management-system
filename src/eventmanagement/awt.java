package eventmanagement;

import java.awt.*;
import java.awt.event.*;

public class awt extends Frame {
private static final long serialVersionUID = 1L;
	//     private static final long serialVersionUID = 1L;
	 Label nameLabel, addressLabel, sexLabel, ageLabel, emailLabel, contactLabel;
     TextField nameText, addressText, ageText, emailText, contactText;
     CheckboxGroup sexGroup;
     Checkbox maleCheckbox, femaleCheckbox, otherCheckbox;
     Button submitButton;
     public awt() {
    	 nameLabel = new Label("Name:");
    	 addressLabel = new Label("Address:");
    	 sexLabel = new Label("Sex:");
    	 ageLabel = new Label("Age:");
    	 emailLabel = new Label("Email:");
    	 contactLabel = new Label("Contact Number:");
    	 nameText = new TextField(20);
    	 addressText = new TextField(20);
    	 ageText = new TextField(20);
    	 emailText = new TextField(20);
    	 contactText = new TextField(20);
    	 sexGroup = new CheckboxGroup();
    	 maleCheckbox = new Checkbox("Male", sexGroup, false);
    	 femaleCheckbox = new Checkbox("Female", sexGroup, false);
    	 otherCheckbox = new Checkbox("Other", sexGroup, false);
    	 submitButton = new Button("Submit");
    	 setLayout(new FlowLayout());
    	 add(nameLabel);
    	 add(nameText);
    	 add(addressLabel);
    	 add(addressText);
    	 add(sexLabel);
    	 add(maleCheckbox);
    	 add(femaleCheckbox);
    	 add(otherCheckbox);
    	 add(ageLabel);
    	 add(ageText);
    	 add(emailLabel);
    	 add(emailText);
    	 add(contactLabel);
    	 add(contactText);
    	 add(submitButton);
    	 setTitle("Email Registration Form");
    	 setSize(250, 400);
    	 setVisible(true);
         addWindowListener(new WindowAdapter() {
             public void windowClosing(WindowEvent windowEvent) {
                  System.exit(0);
             }});
       }
       public static void main(String[] args) {
    	   new awt();
       }}