/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */

package admin_view;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Random;
import javax.swing.JOptionPane;
import java.time.Year;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.Timer;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Register extends javax.swing.JPanel {
    
    public ImageIcon imageIcon;
    public File selectedFile;
    public String ap;
    
    public void remove(){
        Register_username.setText(null);
        password.setText(null);
        confirm_password.setText(null);
    }

    private Login_frame frame;
    public Register(Login_frame frame) {
        
        this.frame = frame;
        
        initComponents(); 
        time();
        control();
        reg_limit();
        
    } 
    public void reg_limit(){
    Register_username.setDocument(new javax.swing.text.PlainDocument() {
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a) throws javax.swing.text.BadLocationException {
    if (str == null) return;

    // Check if the total length after inserting exceeds the limit
    if (getLength() + str.length() <= 500) {
        // Only insert if valid
        if (str.matches("^[A-Za-z\\s]+$")) { // Matches only letters and spaces
            super.insertString(offs, str, a);
        } else {
            // Show a warning if the string contains numbers or special characters
            JOptionPane.showMessageDialog(null, "Name cannot contain numbers or special characters.");
            Register_username.setText(null); // Clear the field
        }
    } else {
        // Show a message if the maximum length is reached
        JOptionPane.showMessageDialog(null, "Maximum characters reached!");
    }
            
            }
            });
    }
    
    Timer timer;
    SimpleDateFormat df;
    
    public void time(){
        
       timer = new Timer(0, new ActionListener() {
           @Override
            public void actionPerformed(ActionEvent e) {
                
                java.util.Date date = new java.util.Date();
                df = new SimpleDateFormat("hh:mm:ss a");
                
                String convert = df.format(date);
                time_check.setText(convert);
               
            }
       });
       
       timer.start();
        
    }
    public void control(){
                 
        password.setDocument(new javax.swing.text.PlainDocument() {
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
                    password.setText("");
                } else if (!str.matches("\\d+")) {
                  Toolkit.getDefaultToolkit().beep();
                }
            }
        });
        
        confirm_password.setDocument(new javax.swing.text.PlainDocument() {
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
                    confirm_password.setText("");
                } else if (!str.matches("\\d+")) {
                    Toolkit.getDefaultToolkit().beep();
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        register_to_admin = new javax.swing.JButton();
        Register_username = new javax.swing.JTextField();
        see_pass3 = new javax.swing.JButton();
        see_pass4 = new javax.swing.JButton();
        see_pass1 = new javax.swing.JButton();
        see_pass2 = new javax.swing.JButton();
        password = new javax.swing.JPasswordField();
        register_signin = new javax.swing.JButton();
        clear_button = new javax.swing.JButton();
        confirm_password = new javax.swing.JPasswordField();
        profile_container = new javax.swing.JLabel();
        profile = new javax.swing.JButton();
        time_check = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        jLabel6.setText("jLabel6");

        jLabel10.setText("jLabel10");

        setBackground(new java.awt.Color(102, 204, 255));
        setLayout(null);

        register_to_admin.setBorderPainted(false);
        register_to_admin.setContentAreaFilled(false);
        register_to_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_to_adminActionPerformed(evt);
            }
        });
        register_to_admin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                register_to_adminKeyPressed(evt);
            }
        });
        add(register_to_admin);
        register_to_admin.setBounds(20, 650, 50, 50);

        Register_username.setBackground(java.awt.Color.white);
        Register_username.setBorder(null);
        Register_username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Register_usernameActionPerformed(evt);
            }
        });
        Register_username.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Register_usernameKeyPressed(evt);
            }
        });
        add(Register_username);
        Register_username.setBounds(870, 260, 230, 40);

        see_pass3.setBackground(java.awt.Color.white);
        see_pass3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/null_pass.png"))); // NOI18N
        see_pass3.setBorderPainted(false);
        see_pass3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                see_pass3ActionPerformed(evt);
            }
        });
        add(see_pass3);
        see_pass3.setBounds(1090, 380, 30, 20);

        see_pass4.setBackground(java.awt.Color.white);
        see_pass4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/see_pass.png"))); // NOI18N
        see_pass4.setBorderPainted(false);
        see_pass4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                see_pass4ActionPerformed(evt);
            }
        });
        add(see_pass4);
        see_pass4.setBounds(1090, 380, 30, 20);

        see_pass1.setBackground(java.awt.Color.white);
        see_pass1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/null_pass.png"))); // NOI18N
        see_pass1.setBorderPainted(false);
        see_pass1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                see_pass1ActionPerformed(evt);
            }
        });
        add(see_pass1);
        see_pass1.setBounds(1090, 320, 30, 30);

        see_pass2.setBackground(java.awt.Color.white);
        see_pass2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/see_pass.png"))); // NOI18N
        see_pass2.setBorderPainted(false);
        see_pass2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                see_pass2ActionPerformed(evt);
            }
        });
        add(see_pass2);
        see_pass2.setBounds(1090, 320, 30, 30);

        password.setBackground(java.awt.Color.white);
        password.setBorder(null);
        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                passwordKeyPressed(evt);
            }
        });
        add(password);
        password.setBounds(870, 320, 200, 30);

        register_signin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        register_signin.setBorder(null);
        register_signin.setBorderPainted(false);
        register_signin.setContentAreaFilled(false);
        register_signin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_signinActionPerformed(evt);
            }
        });
        add(register_signin);
        register_signin.setBounds(860, 510, 110, 40);

        clear_button.setBorder(null);
        clear_button.setBorderPainted(false);
        clear_button.setContentAreaFilled(false);
        clear_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_buttonActionPerformed(evt);
            }
        });
        add(clear_button);
        clear_button.setBounds(970, 510, 100, 40);

        confirm_password.setBackground(java.awt.Color.white);
        confirm_password.setBorder(null);
        confirm_password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                confirm_passwordKeyPressed(evt);
            }
        });
        add(confirm_password);
        confirm_password.setBounds(870, 370, 210, 40);
        add(profile_container);
        profile_container.setBounds(840, 150, 30, 30);

        profile.setBackground(java.awt.Color.white);
        profile.setFont(new java.awt.Font("Segoe UI", 0, 7)); // NOI18N
        profile.setForeground(java.awt.Color.black);
        profile.setText("Choose File");
        profile.setFocusable(false);
        profile.setMaximumSize(new java.awt.Dimension(72, 19));
        profile.setMinimumSize(new java.awt.Dimension(72, 19));
        profile.setPreferredSize(new java.awt.Dimension(72, 19));
        profile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                profileActionPerformed(evt);
            }
        });
        add(profile);
        profile.setBounds(888, 420, 80, 23);

        time_check.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        time_check.setForeground(java.awt.Color.black);
        add(time_check);
        time_check.setBounds(630, 10, 100, 30);

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/register.gif"))); // NOI18N
        jLabel12.setText("jLabel12");
        add(jLabel12);
        jLabel12.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void register_to_adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_to_adminActionPerformed
        // TODO add your handling code here:
        
        int home = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (home == JOptionPane.YES_OPTION){
        if (evt.getSource() == register_to_admin){
            
            Admin admin = new Admin(frame);
            frame.setContentPane(admin);
            frame.revalidate();
        }
      }
    }//GEN-LAST:event_register_to_adminActionPerformed

    private void clear_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_buttonActionPerformed

        remove();
    }//GEN-LAST:event_clear_buttonActionPerformed

    private void register_signinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_signinActionPerformed

        if (Register_username.getText().trim().equalsIgnoreCase("Admin123")){
            JOptionPane.showMessageDialog(null, "User Already Exist!");
            Register_username.setText(null);
        }  else {
        if (!password.getText().equals(confirm_password.getText())){
            password.setText(null); confirm_password.setText(null);
            password.requestFocus();
           
        } else {
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");
        System.out.print("connection successful!");
        
        Random random = new Random();
        int random_id = random.nextInt(900000) + 100000;
        
        String random_ID = Integer.toString(random_id);
        
        String query = "INSERT INTO employees (ID, Profile, Username, Password) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        
        ps.setString(1, Year.now().getValue() + " - " + random_ID);
        
        File imageFile = new File(ap); 
        FileInputStream fis = new FileInputStream(imageFile);
        ps.setBinaryStream(2, fis, (int) imageFile.length()); 
        
        if (Register_username.getText().length() > 0) {
        String capitalized = Register_username.getText().substring(0, 1).toUpperCase() + Register_username.getText().substring(1).toLowerCase();
        Register_username.setText(capitalized);
        }
        
        ps.setString(3, Register_username.getText());
        ps.setString(4, confirm_password.getText());
        
        
        if (ps.executeUpdate() > 0){
            JOptionPane.showMessageDialog(null, "User registered successfully!");
            Register_username.requestFocus();
            remove();
        } else {
            
        } 
        
        ps.close();
        con.close();
} catch (NullPointerException e){
    JOptionPane.showMessageDialog(null, "Please enter profile picture");
}catch (ClassNotFoundException e){
    JOptionPane.showMessageDialog(null, "JDBC Driver not found");
    e.printStackTrace();
}catch(SQLIntegrityConstraintViolationException e){
    JOptionPane.showMessageDialog(null, "Account Already Exists");
    remove();
}catch (Exception e){
    System.out.print("error!" + e.getMessage());
    e.printStackTrace();
          }
        }
      
        }
        
        
    }//GEN-LAST:event_register_signinActionPerformed

    private void Register_usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Register_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Register_usernameActionPerformed

    private void Register_usernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Register_usernameKeyPressed
       
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            
            if (Register_username.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Username is Empty");
            } else {
                password.requestFocus();
            }
        }
    }//GEN-LAST:event_Register_usernameKeyPressed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        
    }//GEN-LAST:event_passwordActionPerformed

    private void passwordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_passwordKeyPressed
       if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            
            if (password.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Password is Empty");
            } else {
                confirm_password.requestFocus();
            }
        }
    }//GEN-LAST:event_passwordKeyPressed

    private void confirm_passwordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_confirm_passwordKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (confirm_password.getText().isEmpty()){
                JOptionPane.showMessageDialog(null, "Confirm Password is Empty");
            } else {
                register_signin.doClick();
            }
        }
    }//GEN-LAST:event_confirm_passwordKeyPressed

    private void register_to_adminKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_register_to_adminKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ESCAPE){
            register_to_admin.doClick();
        }
    }//GEN-LAST:event_register_to_adminKeyPressed

    private void see_pass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_see_pass1ActionPerformed

        password.setEchoChar((char)0);
        see_pass2.setVisible(true);
        see_pass1.setVisible(false);

    }//GEN-LAST:event_see_pass1ActionPerformed

    private void see_pass2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_see_pass2ActionPerformed

        password.setEchoChar('\u2022');
        see_pass2.setVisible(false);
        see_pass1.setVisible(true);

    }//GEN-LAST:event_see_pass2ActionPerformed

    private void see_pass3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_see_pass3ActionPerformed
        
        confirm_password.setEchoChar((char)0);
        see_pass4.setVisible(true);
        see_pass3.setVisible(false);
        
    }//GEN-LAST:event_see_pass3ActionPerformed

    private void see_pass4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_see_pass4ActionPerformed
        confirm_password.setEchoChar('\u2022');
        see_pass4.setVisible(false);
        see_pass3.setVisible(true);
    }//GEN-LAST:event_see_pass4ActionPerformed

    private void profileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_profileActionPerformed
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Select an Image");
                fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

                FileNameExtensionFilter filter = new FileNameExtensionFilter(
                        "Image files", "jpg", "jpeg", "png", "gif", "bmp");
                fileChooser.setFileFilter(filter);

                int result = fileChooser.showOpenDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {
                   
                    selectedFile = fileChooser.getSelectedFile();

                    imageIcon = new ImageIcon(selectedFile.getAbsolutePath());
                    ap = selectedFile.getAbsolutePath();
                    
                    profile.setIcon(imageIcon);
                    profile.setText(""); 
                }
    }//GEN-LAST:event_profileActionPerformed

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Register_username;
    private javax.swing.JButton clear_button;
    private javax.swing.JPasswordField confirm_password;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPasswordField password;
    private javax.swing.JButton profile;
    private javax.swing.JLabel profile_container;
    private javax.swing.JButton register_signin;
    private javax.swing.JButton register_to_admin;
    private javax.swing.JButton see_pass1;
    private javax.swing.JButton see_pass2;
    private javax.swing.JButton see_pass3;
    private javax.swing.JButton see_pass4;
    private javax.swing.JLabel time_check;
    // End of variables declaration//GEN-END:variables
}




