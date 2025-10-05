/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import admin_view.*;
import static admin_view.products.model;
import java.awt.Image;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author reyes
 */
public class products extends javax.swing.JPanel {
    
    private Login_frame frame;
    public products(Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
        table();
        
    }
    public void table(){
       
       
    String query = "SELECT * FROM products";
    model = new DefaultTableModel();
    
    try{
        java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        
        java.sql.Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        java.sql.ResultSetMetaData rsmd = rs.getMetaData();

        int column = rsmd.getColumnCount();
         for (int i = 1 ; i <= column; i++){
             model.addColumn(rsmd.getColumnName(i));
         }
        while (rs.next()) {
            Object[] row = new Object[column];
            for (int i = 1; i <= column; i++) {
                if (i == 2) { 
                    java.sql.Blob blob = rs.getBlob(i);
                    if (blob != null) {
                        byte[] imageBytes = blob.getBytes(1, (int) blob.length());
                        ImageIcon icon = new ImageIcon(imageBytes);
                        Image image = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                        row[i - 1] = new ImageIcon(image);
                    } else {
                        row[i - 1] = null;
                    }
                } else {
                    row[i - 1] = rs.getObject(i);
                }
            }
            model.addRow(row);
            
            DefaultTableCellRenderer centeralign = new DefaultTableCellRenderer();
            centeralign.setHorizontalAlignment(SwingConstants.CENTER);

            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centeralign);
            }
        }
        
         DefaultTableCellRenderer centeralign = new DefaultTableCellRenderer();
         centeralign.setHorizontalAlignment(SwingConstants.CENTER);

            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centeralign);
            }
        
        table.updateUI();
        table.setModel(model);
        table.setRowHeight(80);
        table.setDefaultRenderer(Object.class, new IMR1());
    
    }catch(SQLException e){
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error : " + e.getMessage());
    }  
   }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        exit_admin = new javax.swing.JButton();
        employee_dashboard = new javax.swing.JButton();
        p = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        sales = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        categories = new javax.swing.JButton();
        Settings = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        employee_dashboard.setBorderPainted(false);
        employee_dashboard.setContentAreaFilled(false);
        employee_dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employee_dashboardActionPerformed(evt);
            }
        });
        add(employee_dashboard);
        employee_dashboard.setBounds(30, 150, 140, 40);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        table.setRowHeight(40);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        p.setViewportView(table);

        add(p);
        p.setBounds(200, 170, 1000, 550);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 390, 160, 40);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 300, 10, 30);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(20, 220, 160, 40);

        Settings.setBorderPainted(false);
        Settings.setContentAreaFilled(false);
        Settings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsActionPerformed(evt);
            }
        });
        add(Settings);
        Settings.setBounds(20, 600, 130, 40);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/products (employee view).png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void exit_adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_adminActionPerformed

        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();
        }
    }//GEN-LAST:event_exit_adminActionPerformed

    private void employee_dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employee_dashboardActionPerformed
        Employee user = new Employee(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_employee_dashboardActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories user = new categories(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales x = new sales(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed
    //public static elements 
    public static String name;
    public static int Quantity;
    public static double Price;
    public static String description;
    public static ImageIcon scaledIcon;
    public static String id;
    
    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        
        int selectedRow = table.getSelectedRow();
    
        if (selectedRow != -1) {
        try{
        Object iconObj = table.getValueAt(selectedRow, 1);
        ImageIcon originalIcon = (iconObj instanceof ImageIcon) ? (ImageIcon) iconObj : null;

        scaledIcon = null;
        if (originalIcon != null) {
            Image scaledImage = originalIcon.getImage().getScaledInstance(450, 400, Image.SCALE_SMOOTH);
            scaledIcon = new ImageIcon(scaledImage);
        }
        
        id = table.getValueAt(selectedRow, 0).toString();
        name = table.getValueAt(selectedRow, 2).toString();
        description = table.getValueAt(selectedRow, 3).toString();
        Quantity = Integer.parseInt(table.getValueAt(selectedRow, 5).toString());
        Price = Integer.parseInt(table.getValueAt(selectedRow, 6).toString());
        
        PurchaseProduct x = new PurchaseProduct(frame);
        frame.setContentPane(x);
        frame.revalidate();
        
        }catch(Exception e){
            
        }
        }
    }//GEN-LAST:event_tableMouseClicked

    private void SettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsActionPerformed
        User_settings x = new User_settings(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_SettingsActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Settings;
    private javax.swing.JButton categories;
    private javax.swing.JButton employee_dashboard;
    private javax.swing.JButton exit_admin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane p;
    private javax.swing.JButton sales;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
