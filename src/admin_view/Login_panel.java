/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;

import employee_view.Employee;
import java.awt.*;
import java.awt.Toolkit;
import java.awt.event.*;
import java.awt.event.KeyEvent;
import javax.swing.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Login_panel extends javax.swing.JPanel {
    public Date date;
    private Login_frame frame;
    public static String name;
    public int attempt = 3;
    public Login_panel(Login_frame frame) {
         
        this.frame = frame;
        initComponents();
        Username.requestFocusInWindow();
        pass_extent();
        time();
        
        name = Username.getText();

    }
    
    Timer timer;
    SimpleDateFormat df;
    public void time(){
        
       timer = new Timer(0, new ActionListener() {
           @Override
            public void actionPerformed(ActionEvent e) {
                
               
                date = new Date();
                df = new SimpleDateFormat("hh:mm:ss a");
                
                String convert = df.format(date);
                time_check.setText(convert);
               
            }
       });
       
       timer.start();
       
        
    }
    public void log(){
        
        try{
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MM dd yyyy - hh:mm:ss a");
        String formatted = now.format(formatter);
        System.out.println(formatted);
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful!");
        
         String sql = "INSERT INTO log (Name, Time) VALUES (?, ?)";
        PreparedStatement insertStmt = con.prepareStatement(sql);
     
        insertStmt.setString(1, name);
        insertStmt.setString(2, formatted);
        
        int rowsInserted = insertStmt.executeUpdate();

        insertStmt.close();
        con.close();

        
    } catch (Exception e){
        e.printStackTrace();
    }
    }
    
    public void pass_extent(){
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
                  Toolkit.getDefaultToolkit().beep();
                }
             }
        });
    }
    
    public void remove(){
        Username.setText(null);
        Password.setText(null);
    }
   public boolean status;
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Username = new javax.swing.JTextField();
        Login_button = new javax.swing.JButton();
        clear_button = new javax.swing.JButton();
        Password = new javax.swing.JPasswordField();
        night_mode = new javax.swing.JButton();
        see_pass = new javax.swing.JButton();
        see_pass1 = new javax.swing.JButton();
        time_check = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(153, 153, 255));
        setLayout(null);

        Username.setBackground(java.awt.Color.white);
        Username.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Username.setBorder(null);
        Username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsernameActionPerformed(evt);
            }
        });
        Username.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsernameKeyPressed(evt);
            }
        });
        add(Username);
        Username.setBounds(870, 280, 240, 40);

        Login_button.setForeground(new java.awt.Color(0, 0, 0));
        Login_button.setBorderPainted(false);
        Login_button.setContentAreaFilled(false);
        Login_button.setFocusable(false);
        Login_button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Login_buttonMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Login_buttonMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Login_buttonMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Login_buttonMouseReleased(evt);
            }
        });
        Login_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Login_buttonActionPerformed(evt);
            }
        });
        Login_button.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Login_buttonKeyPressed(evt);
            }
        });
        add(Login_button);
        Login_button.setBounds(870, 470, 90, 50);

        clear_button.setBackground(new java.awt.Color(255, 255, 102));
        clear_button.setBorderPainted(false);
        clear_button.setContentAreaFilled(false);
        clear_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_buttonActionPerformed(evt);
            }
        });
        add(clear_button);
        clear_button.setBounds(970, 470, 100, 50);

        Password.setBackground(java.awt.Color.white);
        Password.setBorder(null);
        Password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PasswordActionPerformed(evt);
            }
        });
        Password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PasswordKeyPressed(evt);
            }
        });
        add(Password);
        Password.setBounds(870, 380, 210, 40);

        night_mode.setIcon(new javax.swing.ImageIcon("C:\\Users\\reyes\\Desktop\\Earnest inventory\\dark_mode.png")); // NOI18N
        night_mode.setBorder(null);
        night_mode.setBorderPainted(false);
        night_mode.setContentAreaFilled(false);
        night_mode.setFocusPainted(false);
        night_mode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                night_modeActionPerformed(evt);
            }
        });
        add(night_mode);
        night_mode.setBounds(1130, 30, 60, 60);

        see_pass.setBackground(java.awt.Color.white);
        see_pass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/null_pass.png"))); // NOI18N
        see_pass.setBorderPainted(false);
        see_pass.setContentAreaFilled(false);
        see_pass.setFocusable(false);
        see_pass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                see_passActionPerformed(evt);
            }
        });
        add(see_pass);
        see_pass.setBounds(1090, 380, 30, 40);

        see_pass1.setBackground(java.awt.Color.white);
        see_pass1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/see_pass.png"))); // NOI18N
        see_pass1.setBorderPainted(false);
        see_pass1.setFocusable(false);
        see_pass1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                see_pass1ActionPerformed(evt);
            }
        });
        add(see_pass1);
        see_pass1.setBounds(1090, 380, 30, 40);

        time_check.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        time_check.setForeground(java.awt.Color.white);
        add(time_check);
        time_check.setBounds(630, 680, 100, 30);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/Login_panel (Admin).gif"))); // NOI18N
        add(jLabel2);
        jLabel2.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents
    
    private void Login_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Login_buttonActionPerformed
              
              name = Username.getText();
              log();  
        
            while(attempt > 0){
    // Admin check
    if (Username.getText().trim().equalsIgnoreCase("admin123") && Password.getText().trim().equals("321")) {
        JOptionPane.showMessageDialog(null, "Login Successful!");
        Admin admin = new Admin(frame);
        frame.setContentPane(admin);
        frame.revalidate();
       break;
        
    } else {
        // Employee login
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");

            String query = "SELECT * FROM employees WHERE Username = ? AND Password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, Username.getText().trim());
            ps.setString(2, Password.getText().trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                
                status = true;
                
                JOptionPane.showMessageDialog(null, "Login Successful!");
                Employee employee = new Employee(frame);
                frame.setContentPane(employee);
                frame.revalidate();
                frame.repaint();
                
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password.");
                attempt--;
                Username.requestFocus();
                System.out.print(attempt);
                Username.setText(null);
                Password.setText(null);
               break;
                
            }
            rs.close();
            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error connecting to the database.");
            e.printStackTrace();
        }
        break;

    }
} 
             if (attempt == 0){
                 Username.requestFocus();
                JOptionPane.showMessageDialog(null, "Attempts reached!");
                remove();
                
                Username.setEditable(false);
                Password.setEditable(false);
                try{
                    Thread.sleep(5000);
                }catch(Exception e){
                    
                }
                Username.setEditable(true);
                Password.setEditable(true);
                attempt = 3;
                
            }
             
             
             
            
            
    }//GEN-LAST:event_Login_buttonActionPerformed

    private void UsernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsernameActionPerformed
       
    }//GEN-LAST:event_UsernameActionPerformed

    private void PasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PasswordActionPerformed
       
    }//GEN-LAST:event_PasswordActionPerformed

    private void clear_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_buttonActionPerformed
        
        if (evt.getSource() == clear_button){
            
            Username.setText(null);
            Password.setText(null);     
        }
    }//GEN-LAST:event_clear_buttonActionPerformed

    private void Login_buttonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Login_buttonMouseClicked
        
        if (Login_button == evt.getSource()){
            
            Login_button.setBackground(Color.RED);
        }
    }//GEN-LAST:event_Login_buttonMouseClicked

    private void Login_buttonMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Login_buttonMouseEntered

         if (Login_button == evt.getSource()){  
            Login_button.setBackground(Color.RED);
         }
    }//GEN-LAST:event_Login_buttonMouseEntered

    private void Login_buttonMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Login_buttonMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_Login_buttonMouseReleased

    private void Login_buttonMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Login_buttonMouseExited
        
        if (Login_button == evt.getSource()){
            Login_button.setBackground(null);
         }
        
    }//GEN-LAST:event_Login_buttonMouseExited

    private void UsernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsernameKeyPressed
       
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            
            if (Username.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Username is Empty");
            } else {
                Password.requestFocus();
            }
        }
    }//GEN-LAST:event_UsernameKeyPressed

    private void Login_buttonKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Login_buttonKeyPressed
        
        
    }//GEN-LAST:event_Login_buttonKeyPressed

    private void night_modeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_night_modeActionPerformed
        
        try_login_dark_mode_panels.dark_mode_login x = new try_login_dark_mode_panels.dark_mode_login(frame);
        frame.setContentPane(x);
        frame.revalidate();
        
    }//GEN-LAST:event_night_modeActionPerformed

    private void PasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PasswordKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            
            if (Password.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Password is Empty");
            } else {
                Login_button.doClick();                
            } 
        }
    }//GEN-LAST:event_PasswordKeyPressed

    private void see_passActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_see_passActionPerformed
        
        Password.setEchoChar((char)0);
        see_pass1.setVisible(true);
        see_pass.setVisible(false);
        
        
    }//GEN-LAST:event_see_passActionPerformed

    private void see_pass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_see_pass1ActionPerformed
        
        
        Password.setEchoChar('\u2022');
        see_pass1.setVisible(false);
        see_pass.setVisible(true);
        
    }//GEN-LAST:event_see_pass1ActionPerformed

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Login_button;
    private javax.swing.JPasswordField Password;
    private javax.swing.JTextField Username;
    private javax.swing.JButton clear_button;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton night_mode;
    private javax.swing.JButton see_pass;
    private javax.swing.JButton see_pass1;
    private javax.swing.JLabel time_check;
    // End of variables declaration//GEN-END:variables
}
