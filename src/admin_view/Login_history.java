/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author reyes
 */
public class Login_history extends javax.swing.JPanel {

    
    public DefaultTableModel model;
    private Login_frame frame;
    public Login_history(Login_frame frame) {
        initComponents();
        
        log();
        this.frame = frame;
        
        
        
    }
    
    public void log(){
        
        try{
        java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        
        java.sql.Statement st = con.createStatement();
        String query = "SELECT * FROM log";
        ResultSet rs = st.executeQuery(query);
        model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Time");
        
        while (rs.next()) {
            String u = rs.getString("Name");
            String t = rs.getString("Time");
            model.addRow(new Object[]{u, t}); 
        }

        // Set model to the table
        log_table.setModel(model);

        
        rs.close();
        con.close();
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);


        for (int i = 0; i < log_table.getColumnCount(); i++) {
            log_table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
} catch (Exception e){
    System.out.print("error!" + e.getMessage());
    e.printStackTrace();
          }
       
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        log_table = new javax.swing.JTable();
        admin = new javax.swing.JButton();
        users1 = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        register_button = new javax.swing.JButton();
        exit_admin = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        reload = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        log_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Login Time", "User"
            }
        ));
        log_table.setRowHeight(40);
        log_table.setShowHorizontalLines(true);
        jScrollPane1.setViewportView(log_table);

        add(jScrollPane1);
        jScrollPane1.setBounds(200, 170, 1000, 560);

        admin.setBorderPainted(false);
        admin.setContentAreaFilled(false);
        admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminActionPerformed(evt);
            }
        });
        add(admin);
        admin.setBounds(30, 140, 150, 40);

        users1.setBorderPainted(false);
        users1.setContentAreaFilled(false);
        users1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                users1ActionPerformed(evt);
            }
        });
        add(users1);
        users1.setBounds(30, 220, 160, 40);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(30, 380, 160, 40);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(30, 460, 150, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(30, 530, 160, 50);

        register_button.setBorderPainted(false);
        register_button.setContentAreaFilled(false);
        register_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_buttonActionPerformed(evt);
            }
        });
        add(register_button);
        register_button.setBounds(70, 620, 80, 20);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/delete.png"))); // NOI18N
        delete.setBorderPainted(false);
        delete.setContentAreaFilled(false);
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        add(delete);
        delete.setBounds(1070, 70, 60, 50);

        reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/reload.png"))); // NOI18N
        reload.setBorderPainted(false);
        reload.setContentAreaFilled(false);
        reload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadActionPerformed(evt);
            }
        });
        add(reload);
        reload.setBounds(1130, 70, 60, 50);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 300, 10, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/log in history (admin).png"))); // NOI18N
        jLabel1.setText("SALES REPORT");
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminActionPerformed
        Admin user = new Admin(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_adminActionPerformed

    private void users1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_users1ActionPerformed
        users user = new users(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_users1ActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories user = new categories(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
        products user = new products(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales x = new sales(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void register_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_buttonActionPerformed
        // TODO add your handling code here:

        Register x = new Register(frame);
        frame.setContentPane(x);

        frame.revalidate();
        frame.repaint();

    }//GEN-LAST:event_register_buttonActionPerformed

    private void exit_adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_adminActionPerformed
 int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

     if (back == JOptionPane.YES_OPTION){
        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();
     }
    }//GEN-LAST:event_exit_adminActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
       int x = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete table?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

     if (x == JOptionPane.YES_OPTION){
         model.setRowCount(0);
         JOptionPane.showMessageDialog(null, "Table products Successfully deleted!");
         
         try{    
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");
        
        String query = "TRUNCATE TABLE log";
        PreparedStatement ps = con.prepareStatement(query);
        System.out.print("History deleted");
        ps.executeUpdate();
        
        con.close();
        ps.close();
        
     }catch(Exception e){
         e.printStackTrace();
     }
     }
     
         
    }//GEN-LAST:event_deleteActionPerformed

    private void reloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadActionPerformed
         log();
         
    }//GEN-LAST:event_reloadActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton admin;
    private javax.swing.JButton categories;
    private javax.swing.JButton delete;
    private javax.swing.JButton exit_admin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable log_table;
    private javax.swing.JButton products;
    private javax.swing.JButton register_button;
    private javax.swing.JButton reload;
    private javax.swing.JButton sales;
    private javax.swing.JButton users1;
    // End of variables declaration//GEN-END:variables
}
