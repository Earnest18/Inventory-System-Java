/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package try_login_dark_mode_panels;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Random;
import javax.swing.JOptionPane;


public class Register_dark_mode extends javax.swing.JPanel {

    private admin_view.Login_frame frame;
    public Register_dark_mode(admin_view.Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
        Password.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                    throws javax.swing.text.BadLocationException {
                if (str == null)
                    return;
                if ((getLength() + str.length() <= 3 && str.matches("\\d+"))) {
                    super.insertString(offs, str, a);
                } else if (!(getLength() + str.length() <= 3)) {
                  //   sfx(notify);
                    JOptionPane.showMessageDialog(null,
                            "Password should be limited to 3",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    Password.setText("");
                } else if (!str.matches("\\d+")) {
                  //  Password.getDefaultToolkit().beep();
 
                }
            }
        });
        
        confirm_pass.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                    throws javax.swing.text.BadLocationException {
                if (str == null)
                    return;
                if ((getLength() + str.length() <= 3 && str.matches("\\d+"))) {
                    super.insertString(offs, str, a);
                } else if (!(getLength() + str.length() <= 3)) {
                  //   sfx(notify);
                    JOptionPane.showMessageDialog(null,
                            "Password should be limited to 3",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    confirm_pass.setText("");
                } else if (!str.matches("\\d+")) {
                  //  Password.getDefaultToolkit().beep();
 
                }
            }
        });
    }
    public void remove(){
        Username.setText(null);
        Password.setText(null);
        confirm_pass.setText(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Home = new javax.swing.JButton();
        Clear = new javax.swing.JButton();
        Register = new javax.swing.JButton();
        Username = new javax.swing.JTextField();
        confirm_pass = new javax.swing.JPasswordField();
        Password = new javax.swing.JPasswordField();
        background = new javax.swing.JLabel();

        setLayout(null);

        Home.setBorderPainted(false);
        Home.setContentAreaFilled(false);
        Home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HomeActionPerformed(evt);
            }
        });
        add(Home);
        Home.setBounds(20, 490, 50, 50);

        Clear.setBorderPainted(false);
        Clear.setContentAreaFilled(false);
        Clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearActionPerformed(evt);
            }
        });
        add(Clear);
        Clear.setBounds(730, 380, 80, 40);

        Register.setBorderPainted(false);
        Register.setContentAreaFilled(false);
        Register.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Register.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegisterActionPerformed(evt);
            }
        });
        add(Register);
        Register.setBounds(650, 380, 80, 40);

        Username.setBackground(java.awt.Color.white);
        Username.setBorder(null);
        add(Username);
        Username.setBounds(650, 220, 200, 16);

        confirm_pass.setBackground(java.awt.Color.white);
        confirm_pass.setBorder(null);
        add(confirm_pass);
        confirm_pass.setBounds(650, 330, 200, 20);

        Password.setBackground(java.awt.Color.white);
        Password.setBorder(null);
        add(Password);
        Password.setBounds(650, 270, 200, 30);

        background.setIcon(new javax.swing.ImageIcon("C:\\Users\\reyes\\Desktop\\Earnest inventory\\register_dark_mode.png")); // NOI18N
        add(background);
        background.setBounds(0, 0, 900, 550);
    }// </editor-fold>//GEN-END:initComponents

    private void HomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HomeActionPerformed
       
        Admin_dark_mode admin = new Admin_dark_mode(frame); 
        frame.setContentPane(admin);
        frame.revalidate();
        
    }//GEN-LAST:event_HomeActionPerformed

    private void RegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegisterActionPerformed
        
        
        if (!Password.getText().equals(confirm_pass.getText())){
            JOptionPane.showMessageDialog(null, "Password Unmatched!");
            remove();
        } else {
        
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");
        System.out.print("connection successful!");
        
        Random random = new Random();
        int random_id = random.nextInt(900000) + 100000;
        
        String random_ID = Integer.toString(random_id);
                    
        String query = "INSERT INTO employees (ID, Username, Password) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, "2024 - " + random_ID);
        ps.setString(2, Username.getText());
        ps.setString(3, confirm_pass.getText());
        
        if (ps.executeUpdate() > 0){
            JOptionPane.showMessageDialog(null, "User registered successfully!");
            remove();
        } else {
            JOptionPane.showMessageDialog(null, "Registration faied!");
            remove();
        }
        
        ps.close();
        con.close();
        
}catch (ClassNotFoundException e){
    System.out.print("JDBC Driver not found");
    e.printStackTrace();
        
}catch (Exception e){
    System.out.print("error!" + e.getMessage());
    e.printStackTrace();
            }
        }
    }//GEN-LAST:event_RegisterActionPerformed

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        remove();
    }//GEN-LAST:event_ClearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Clear;
    private javax.swing.JButton Home;
    private javax.swing.JPasswordField Password;
    private javax.swing.JButton Register;
    private javax.swing.JTextField Username;
    private javax.swing.JLabel background;
    private javax.swing.JPasswordField confirm_pass;
    // End of variables declaration//GEN-END:variables
}
