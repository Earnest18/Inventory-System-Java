/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.swing.JOptionPane;

/**
 *
 * @author reyes
 */
public class User_settings extends javax.swing.JPanel {
    private admin_view.Login_frame frame;
    public boolean status = true;
    public User_settings(admin_view.Login_frame frame) {
        initComponents();
        username.setText(admin_view.Login_panel.name);
        new_pass.requestFocusInWindow();
        this.frame = frame;
        
        password_restriction();
    if (username.getText().length() > 0) {
        String capitalized = username.getText().substring(0, 1).toUpperCase() + username.getText().substring(1).toLowerCase();
        username.setText(capitalized);
    }
    }
    
    public void password_restriction(){
        new_pass.setDocument(new javax.swing.text.PlainDocument() {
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
                    new_pass.setText("");
                } else if (!str.matches("\\d+")) {
                  Toolkit.getDefaultToolkit().beep();
                }
             }
        });
        
        Confirm_pass.setDocument(new javax.swing.text.PlainDocument() {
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
                    Confirm_pass.setText("");
                } else if (!str.matches("\\d+")) {
                  Toolkit.getDefaultToolkit().beep();
                }
             }
        });
        
        
    }
        
    public void clear(){
        
        new_pass.setText(null);
        Confirm_pass.setText(null);
    }
    
public boolean Id (String username, String password) {
        
        String userId = null;
        String dbUrl = "jdbc:mysql://localhost:3306/equipped_employed";
        String dbUser = "root";
        String dbPass = "";

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPass)) {
            String sql = "UPDATE employees SET Password = ? WHERE Username = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                
                stmt.setString(1, password);
                stmt.setString(2, username);

                int rowsUpdated = stmt.executeUpdate();
                return rowsUpdated > 0; 
                
            } 
        } catch(SQLIntegrityConstraintViolationException e){
            clear();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            
        } 
        return false;
}
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        NP = new javax.swing.JButton();
        back = new javax.swing.JButton();
        exit = new javax.swing.JButton();
        username = new javax.swing.JTextField();
        Confirm_pass = new javax.swing.JPasswordField();
        new_pass = new javax.swing.JPasswordField();
        employee_dashboard = new javax.swing.JButton();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        Settings = new javax.swing.JButton();
        employee_dashboard1 = new javax.swing.JButton();
        products1 = new javax.swing.JButton();
        sales1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        categories = new javax.swing.JButton();

        setBackground(java.awt.Color.white);
        setLayout(null);

        NP.setBorderPainted(false);
        NP.setContentAreaFilled(false);
        NP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NPActionPerformed(evt);
            }
        });
        add(NP);
        NP.setBounds(540, 550, 140, 50);

        back.setText("BACK");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        add(back);
        back.setBounds(1207, 20, 72, 23);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(70, 660, 72, 30);

        username.setEditable(false);
        username.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameActionPerformed(evt);
            }
        });
        username.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                usernameKeyPressed(evt);
            }
        });
        add(username);
        username.setBounds(520, 370, 340, 40);

        Confirm_pass.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Confirm_pass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Confirm_passKeyPressed(evt);
            }
        });
        add(Confirm_pass);
        Confirm_pass.setBounds(520, 510, 340, 40);

        new_pass.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        new_pass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                new_passKeyPressed(evt);
            }
        });
        add(new_pass);
        new_pass.setBounds(520, 440, 340, 40);

        employee_dashboard.setBorderPainted(false);
        employee_dashboard.setContentAreaFilled(false);
        employee_dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employee_dashboardActionPerformed(evt);
            }
        });
        add(employee_dashboard);
        employee_dashboard.setBounds(30, 150, 160, 40);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(20, 290, 160, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 390, 160, 40);

        Settings.setBorderPainted(false);
        Settings.setContentAreaFilled(false);
        Settings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsActionPerformed(evt);
            }
        });
        add(Settings);
        Settings.setBounds(20, 600, 130, 40);

        employee_dashboard1.setBorderPainted(false);
        employee_dashboard1.setContentAreaFilled(false);
        employee_dashboard1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employee_dashboard1ActionPerformed(evt);
            }
        });
        add(employee_dashboard1);
        employee_dashboard1.setBounds(30, 150, 160, 40);

        products1.setBorderPainted(false);
        products1.setContentAreaFilled(false);
        products1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                products1ActionPerformed(evt);
            }
        });
        add(products1);
        products1.setBounds(20, 290, 160, 40);

        sales1.setBorderPainted(false);
        sales1.setContentAreaFilled(false);
        sales1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sales1ActionPerformed(evt);
            }
        });
        add(sales1);
        sales1.setBounds(20, 390, 160, 40);

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/Settings (employee view) (1).png"))); // NOI18N
        add(jLabel3);
        jLabel3.setBounds(1, 0, 1200, 720);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(20, 220, 160, 40);
    }// </editor-fold>//GEN-END:initComponents

    private void NPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NPActionPerformed
      
        if (new_pass.getText().equals(Confirm_pass.getText())) {
    boolean success = Id(admin_view.Login_panel.name, new_pass.getText());

    if (success) {
        JOptionPane.showMessageDialog(null, "Password changed successfully!");
        new_pass.requestFocus();
        clear();
    } else {
        JOptionPane.showMessageDialog(null, "Password update failed. Possibly due to database constraint.");
        new_pass.requestFocus();
    }
} else {
    clear();
    username.requestFocus();
    JOptionPane.showMessageDialog(null, "Passwords do not match. Please try again.");
    new_pass.requestFocus();
}
        
        
    }//GEN-LAST:event_NPActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION){
            products x = new products(frame);
            frame.setContentPane(x);
            frame.revalidate();
        }
    }//GEN-LAST:event_backActionPerformed

    private void employee_dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employee_dashboardActionPerformed
        Employee user = new Employee(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_employee_dashboardActionPerformed

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
        products user = new products(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        Login_history user = new Login_history(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
            admin_view.Login_panel x = new admin_view.Login_panel(frame);
            frame.setContentPane(x);
            frame.revalidate();
            frame.repaint();
        }
    }//GEN-LAST:event_exitActionPerformed

    private void SettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsActionPerformed
        User_settings x = new User_settings(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_SettingsActionPerformed

    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernameActionPerformed

    private void employee_dashboard1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employee_dashboard1ActionPerformed
        Employee user = new Employee(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_employee_dashboard1ActionPerformed

    private void products1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_products1ActionPerformed
        products user = new products(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_products1ActionPerformed

    private void sales1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sales1ActionPerformed
        Login_history user = new Login_history(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_sales1ActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories x = new categories(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void usernameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_usernameKeyPressed
        
      if (evt.getKeyCode() == KeyEvent.VK_ENTER){
        if (username.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Please fill in username field");
        } else {
            new_pass.requestFocus();
        }
      }
    }//GEN-LAST:event_usernameKeyPressed

    private void new_passKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_new_passKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
        if (new_pass.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Please fill in new Password field");
        } else {
            Confirm_pass.requestFocus();
        }
      }
    }//GEN-LAST:event_new_passKeyPressed

    private void Confirm_passKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Confirm_passKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
        if (Confirm_pass.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Please fill in Confirm Password field");
        } else {
            NP.doClick();
        }
      }
    }//GEN-LAST:event_Confirm_passKeyPressed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField Confirm_pass;
    private javax.swing.JButton NP;
    private javax.swing.JButton Settings;
    private javax.swing.JButton back;
    private javax.swing.JButton categories;
    private javax.swing.JButton employee_dashboard;
    private javax.swing.JButton employee_dashboard1;
    private javax.swing.JButton exit;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPasswordField new_pass;
    private javax.swing.JButton products;
    private javax.swing.JButton products1;
    private javax.swing.JButton sales;
    private javax.swing.JButton sales1;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}
