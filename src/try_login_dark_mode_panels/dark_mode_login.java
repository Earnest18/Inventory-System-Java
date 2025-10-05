/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package try_login_dark_mode_panels;

import java.awt.event.KeyEvent;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import admin_view.Admin;
import employee_view.Employee;

public class dark_mode_login extends javax.swing.JPanel {

    private admin_view.Login_frame frame;
    public dark_mode_login(admin_view.Login_frame frame) {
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
        
    }
    
    public void remove(){
        Username.setText(null);
        Password.setText(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        light_mode = new javax.swing.JButton();
        Username = new javax.swing.JTextField();
        Password = new javax.swing.JPasswordField();
        Clear = new javax.swing.JButton();
        Login = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        light_mode.setIcon(new javax.swing.ImageIcon("C:\\Users\\reyes\\Desktop\\Earnest inventory\\light_mode.png")); // NOI18N
        light_mode.setBorderPainted(false);
        light_mode.setContentAreaFilled(false);
        light_mode.setFocusPainted(false);
        light_mode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                light_modeActionPerformed(evt);
            }
        });
        add(light_mode);
        light_mode.setBounds(850, 30, 40, 40);

        Username.setBackground(java.awt.Color.white);
        Username.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Username.setBorder(null);
        Username.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                UsernameKeyPressed(evt);
            }
        });
        add(Username);
        Username.setBounds(650, 220, 200, 20);

        Password.setBackground(java.awt.Color.white);
        Password.setBorder(null);
        Password.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PasswordMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PasswordMouseExited(evt);
            }
        });
        Password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PasswordActionPerformed(evt);
            }
        });
        add(Password);
        Password.setBounds(650, 290, 200, 30);

        Clear.setBorderPainted(false);
        Clear.setContentAreaFilled(false);
        Clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearActionPerformed(evt);
            }
        });
        add(Clear);
        Clear.setBounds(730, 360, 80, 40);

        Login.setBorderPainted(false);
        Login.setContentAreaFilled(false);
        Login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginActionPerformed(evt);
            }
        });
        add(Login);
        Login.setBounds(650, 360, 80, 40);

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\reyes\\Desktop\\Earnest inventory\\Login_night_mode_panel.gif")); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 900, 550);
    }// </editor-fold>//GEN-END:initComponents

    private void light_modeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_light_modeActionPerformed

        admin_view.Login_panel x = new admin_view.Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_light_modeActionPerformed

    private void LoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginActionPerformed
        
        //admin
        if (Username.getText().equals("admin123")&& Password.getText().equals("321")){
            JOptionPane.showMessageDialog(null, "Login Successful!");
            
            Admin_dark_mode admin = new Admin_dark_mode(frame);
            frame.setContentPane(admin);
            frame.revalidate();
            
            remove();
        } else {
        
        //employee registered
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
            
            String query = "SELECT * FROM employees WHERE Username = ? AND Password = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, Username.getText());
            ps.setString(2, Password.getText());
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Login successful!");
                
                Employee_dark_mode employee = new Employee_dark_mode(frame);
                frame.setContentPane(employee);
                frame.revalidate();
                remove();
                
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password.");
                remove();
            }
            
            rs.close();
            ps.close();
            con.close();
            
        }catch (ClassNotFoundException e){
            System.out.println("JDBC Driver not found.");
            e.printStackTrace();
        }catch (SQLException e) {
            System.out.println("Error connecting to the database.");
            e.printStackTrace();
        }
        }
        
    }//GEN-LAST:event_LoginActionPerformed

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        remove();
    }//GEN-LAST:event_ClearActionPerformed

    private void PasswordMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordMouseEntered
        
        Password.setEchoChar((char)0);
    }//GEN-LAST:event_PasswordMouseEntered

    private void PasswordMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PasswordMouseExited
       
        Password.setEchoChar('\u2022');
    }//GEN-LAST:event_PasswordMouseExited

    private void UsernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_UsernameKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            
            if (Username == null){
                JOptionPane.showMessageDialog(null, "Username is empty");
            } else {
                Password.requestFocus();
            }
        }
    }//GEN-LAST:event_UsernameKeyPressed

    private void PasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PasswordActionPerformed
        
    }//GEN-LAST:event_PasswordActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Clear;
    private javax.swing.JButton Login;
    private javax.swing.JPasswordField Password;
    private javax.swing.JTextField Username;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton light_mode;
    // End of variables declaration//GEN-END:variables
}
