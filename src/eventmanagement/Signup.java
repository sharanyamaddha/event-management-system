//package saisrihitha;
//
//import java.awt.*;
//import java.awt.event.*;
//import javax.swing.*;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.Statement;
//import javax.swing.GroupLayout.Alignment;
//import javax.swing.LayoutStyle.ComponentPlacement;
//
//public class Signup extends javax.swing.JFrame {
//    public static String username1;
//    public static String password1;
//    public static String password2;
//    public static int t = 0, z = 1, y = 0;
//    public static String pass = null;
//    public static int pp = 1;
//    public static String contact1;
//    public static String city1;
//
//    public Signup() {
//        initComponents(); // Adjust the size as needed
//    }
//
//    @SuppressWarnings("unchecked")
//    private void initComponents() {
//
//            jPanel1 = new javax.swing.JPanel();
//            jLabel9 = new javax.swing.JLabel();
//            jLabel10 = new javax.swing.JLabel();
//            jButton1 = new javax.swing.JButton();
//            jLabel4 = new javax.swing.JLabel();
//            jPanel2 = new javax.swing.JPanel();
//            jPanel3 = new javax.swing.JPanel();
//            jLabel1 = new javax.swing.JLabel();
//            username = new javax.swing.JTextField();
//            jLabel2 = new javax.swing.JLabel();
//            password = new javax.swing.JPasswordField();
//            jLabel3 = new javax.swing.JLabel();
//            repassword = new javax.swing.JPasswordField();
//            jLabel6 = new javax.swing.JLabel();
//            city = new javax.swing.JTextField();
//            jLabel5 = new javax.swing.JLabel();
//            jLabel8 = new javax.swing.JLabel();
//            jLabel7 = new javax.swing.JLabel();
//            Contact = new javax.swing.JTextField();
//            jToggleButton1 = new javax.swing.JToggleButton();
//
//            setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
//
//        jPanel1.setBackground(java.awt.Color.lightGray);
//
//        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/saisrihitha/icon.png"))); // NOI18N
//
//        jLabel10.setFont(new java.awt.Font("Ubuntu", 3, 48)); // NOI18N
//        jLabel10.setForeground(java.awt.Color.white);
//        jLabel10.setText("            Amrita Hospital ");
//
//        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
//        jPanel1.setLayout(jPanel1Layout);
//        jPanel1Layout.setHorizontalGroup(
//                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                        .addGroup(jPanel1Layout.createSequentialGroup()
//                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addGap(143)
//                                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
//                                .addGap(357))
//        );
//        jPanel1Layout.setVerticalGroup(
//                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                        .addGroup(jPanel1Layout.createSequentialGroup()
//                                .addContainerGap()
//                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                        .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING, 0, 0, Short.MAX_VALUE)
//                                        .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                .addGap(93))
//        );
//        jPanel1.setLayout(jPanel1Layout);
//
//        jButton1.setFont(new java.awt.Font("Ubuntu", 1, 19)); // NOI18N
//        jButton1.setText("Back");
//        jButton1.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                jButton1ActionPerformed(evt);
//            }
//        });
//
//        jLabel4.setFont(new java.awt.Font("Ubuntu", 3, 24)); // NOI18N
//        jLabel4.setForeground(java.awt.Color.black);
//        jLabel4.setText("Sign Up Form");
//
//        jPanel2.setBackground(java.awt.Color.orange);
//
//        jPanel3.setBackground(java.awt.Color.lightGray);
//
//        jLabel1.setFont(new java.awt.Font("Ubuntu", 1, 20)); // NOI18N
//        jLabel1.setText("Username                      :   ");
//
//        username.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                usernameActionPerformed(evt);
//            }
//        });
//
//        jLabel2.setFont(new java.awt.Font("Ubuntu", 1, 20)); // NOI18N
//        jLabel2.setText("Password                      : ");
//
//        password.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                passwordActionPerformed(evt);
//            }
//        });
//
//        jLabel3.setFont(new java.awt.Font("Ubuntu", 1, 20)); // NOI18N
//        jLabel3.setText("Re-Enter Password     : ");
//
//        repassword.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                repasswordActionPerformed(evt);
//            }
//        });
//
//        city.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                cityActionPerformed(evt);
//            }
//        });
//
//        jLabel8.setFont(new java.awt.Font("Ubuntu", 1, 20)); // NOI18N
//        jLabel8.setText("City                              :");
//
//        jLabel7.setFont(new java.awt.Font("Ubuntu", 1, 20)); // NOI18N
//        jLabel7.setText(" Contact                       :");
//
//        Contact.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                ContactActionPerformed(evt);
//            }
//        });
//
//        jToggleButton1.setBackground(java.awt.Color.gray);
//        jToggleButton1.setFont(new java.awt.Font("Ubuntu", 1, 24)); // NOI18N
//        jToggleButton1.setText("Sign up");
//        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
//            public void actionPerformed(java.awt.event.ActionEvent evt) {
//                jToggleButton1ActionPerformed(evt);
//            }
//        });
//
//        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
//        jPanel3.setLayout(jPanel3Layout);
//        jPanel3Layout.setHorizontalGroup(
//                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                        .addGroup(jPanel3Layout.createSequentialGroup()
//                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                                                .addComponent(Contact, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                                        .addGroup(jPanel3Layout.createSequentialGroup()
//                                                                .addGap(33, 33, 33)
//                                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
//                                                                                .addGroup(jPanel3Layout.createSequentialGroup()
//                                                                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                                                                                .addComponent(jLabel1)
//                                                                                                .addComponent(jLabel2))
//                                                                                        .addGap(18, 18, 18)
//                                                                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
//                                                                                                .addComponent(username, javax.swing.GroupLayout.DEFAULT_SIZE, 178, Short.MAX_VALUE)
//                                                                                                .addComponent(password)))
//                                                                                .addGroup(jPanel3Layout.createSequentialGroup()
//                                                                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                                                                                .addComponent(jLabel3)
//                                                                                                .addComponent(jLabel6)
//                                                                                                .addComponent(jLabel5))
//                                                                                        .addGap(18, 18, 18)
//                                                                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
//                                                                                                .addGroup(jPanel3Layout.createSequentialGroup()
//                                                                                                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                                                                                        .addGap(18, 18, 18)
//                                                                                                        .addComponent(city, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                                                                                .addComponent(repassword))))
//                                                                        .addGroup(jPanel3Layout.createSequentialGroup()
//                                                                                .addGap(25, 25, 25)
//                                                                                .addComponent(jLabel7))
//                                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
//                                                                                .addContainerGap()
//                                                                                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
//                                                                .addContainerGap(128, Short.MAX_VALUE))
//                                );
//        jPanel3Layout.setVerticalGroup(
//                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                        .addGroup(jPanel3Layout.createSequentialGroup()
//                                .addGap(25, 25, 25)
//                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                        .addComponent(jLabel1)
//                                        .addComponent(username, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                .addGap(28, 28, 28)
//                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                        .addComponent(jLabel2)
//                                        .addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                .addGap(32, 32, 32)
//                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                        .addComponent(jLabel3)
//                                        .addComponent(repassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                .addGap(32, 32, 32)
//                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                        .addComponent(city, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                .addGap(18, 18, 18)
//                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
//                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                        .addComponent(Contact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                .addGap(39, 39, 39)
//                                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addContainerGap(56, Short.MAX_VALUE))
//        );
//
//        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
//        jPanel2.setLayout(jPanel2Layout);
//        jPanel2Layout.setHorizontalGroup(
//                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                        .addGroup(jPanel2Layout.createSequentialGroup()
//                                .addContainerGap()
//                                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 476, Short.MAX_VALUE)
//                                .addContainerGap())
//        );
//        jPanel2Layout.setVerticalGroup(
//                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
//                        .addGroup(jPanel2Layout.createSequentialGroup()
//                                .addContainerGap()
//                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
//        );
//        jPanel2.setLayout(jPanel2Layout);
//
//        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
//        getContentPane().setLayout(layout);
//        layout.setHorizontalGroup(
//                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                        .addGroup(layout.createSequentialGroup()
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                        .addGroup(layout.createSequentialGroup()
//                                                .addGap(22, 22, 22)
//                                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                                .addGap(198)
//                                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                                .addGap(51)
//                                                .addComponent(jLabel4))
//                                        .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1273, Short.MAX_VALUE))
//                                .addContainerGap())
//        );
//        layout.setVerticalGroup(
//                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                        .addGroup(layout.createSequentialGroup()
//                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
//                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
//                                        .addGroup(layout.createSequentialGroup()
//                                                .addGap(71)
//                                                .addComponent(jLabel4)
//                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
//                                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
//                                        .addGroup(layout.createSequentialGroup()
//                                                .addGap(39)
//                                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
//                                .addContainerGap(65, Short.MAX_VALUE))
//        );
//
//        pack();
//    }// </editor-fold>//GEN-END:initComponents
//
//    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sqlconnection", "root", "Abhi@2005");
//            Statement stmt = conn.createStatement();
//            ResultSet rs = stmt.executeQuery("select * from user1");
//            if (z == 0) {
//                JOptionPane.showMessageDialog(rootPane, "Please enter a valid username");
//            }
//            if (t == 1 && pp != 0 && z == 1 && y == 0) {
//                stmt.executeUpdate("INSERT INTO user1 (username, password, Contact, city) VALUES ('" + username1 + "', '" + pass + "', " + contact1 + ", '" + city1 + "')");
//            }
//
//            conn.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        Login login = new Login();
//        dispose();
//        login.setVisible(true);
//    }//GEN-LAST:event_jToggleButton1ActionPerformed
//
//    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
//        Main ma = new Main();
//        dispose();
//        ma.setVisible(true);
//    }//GEN-LAST:event_jButton1ActionPerformed
//
//    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
//        username1 = username.getText();
//        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/sqlconnection", "root", "Abhi@2005");
//            Statement stmt = conn.createStatement();
//            ResultSet rs = stmt.executeQuery("select * from user1");
//            while (rs.next()) {
//                if (username1.equals(rs.getString(2))) {
//                    pp = 0;
//                    JOptionPane.showMessageDialog(rootPane, "Username Exists, Please Enter another Username");
//                }
//            }
//            conn.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        int k = username1.length(), l = 0;
//        for (int i = 0; i < k; i++) {
//            if (username1.charAt(i) >= 48 && username1.charAt(i) <= 57) {
//                l++;
//            } else {
//                z = 1;
//            }
//        }
//        if (l == k) {
//            z = 0;
//            JOptionPane.showMessageDialog(rootPane, "Please Enter Valid Username");
//        }
//    }//GEN-LAST:event_usernameActionPerformed
//
//    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
//        password1 = password.getText();
//    }//GEN-LAST:event_passwordActionPerformed
//
//    private void repasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_repasswordActionPerformed
//        password2 = repassword.getText();
//        if (password1.equals(password2)) {
//            pass = password1;
//            t = 1;
//        } else {
//            JOptionPane.showMessageDialog(rootPane, "Password Does not Match!!");
//        }
//    }//GEN-LAST:event_repasswordActionPerformed
//
//    private void ContactActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContactActionPerformed
//        contact1 = Contact.getText();
//        int k = contact1.length();
//        if (k == 10) {
//            y = 1;
//        } else {
//            JOptionPane.showMessageDialog(rootPane, "Phone Number Invalid");
//        }
//    }//GEN-LAST:event_ContactActionPerformed
//
//    private void cityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cityActionPerformed
//        city1 = city.getText();
//    }//GEN-LAST:event_cityActionPerformed
//
//    public static void main(String args[]) {
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new Signup().setVisible(true);
//            }
//        });
//    }
//
//    // Variables declaration - do not modify//GEN-BEGIN:variables
//    private javax.swing.JTextField Contact;
//    private javax.swing.JTextField city;
//    private javax.swing.JButton jButton1;
//    private javax.swing.JLabel jLabel1;
//    private javax.swing.JLabel jLabel10;
//    private javax.swing.JLabel jLabel2;
//    private javax.swing.JLabel jLabel3;
//    private javax.swing.JLabel jLabel4;
//    private javax.swing.JLabel jLabel5;
//    private javax.swing.JLabel jLabel6;
//    private javax.swing.JLabel jLabel7;
//    private javax.swing.JLabel jLabel8;
//    private javax.swing.JLabel jLabel9;
//    private javax.swing.JPanel jPanel1;
//    private javax.swing.JPanel jPanel2;
//    private javax.swing.JPanel jPanel3;
//    private javax.swing.JToggleButton jToggleButton1;
//    private javax.swing.JPasswordField password;
//    private javax.swing.JPasswordField repassword;
//    private javax.swing.JTextField username;
//    // End of variables declaration//GEN-END:variables
//}
//
package eventmanagement;


