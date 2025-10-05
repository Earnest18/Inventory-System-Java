/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;
import static admin_view.products.model;
import java.sql.DriverManager;

import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import javax.swing.ImageIcon;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class users extends javax.swing.JPanel {

    private Login_frame frame;
    
    public users(Login_frame frame) {
        initComponents();
        
       this.frame = frame;
          user();
       
    }
    
   public void user() {
    String query = "SELECT * FROM employees";
    DefaultTableModel model = new DefaultTableModel();
    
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

            for (int i = 0; i < user_table.getColumnCount(); i++) {
                user_table.getColumnModel().getColumn(i).setCellRenderer(centeralign);
            }
        }
        
         DefaultTableCellRenderer centeralign = new DefaultTableCellRenderer();
         centeralign.setHorizontalAlignment(SwingConstants.CENTER);
       

            for (int i = 0; i < user_table.getColumnCount(); i++) {
                user_table.getColumnModel().getColumn(i).setCellRenderer(centeralign);
            }
        
        user_table.setModel(model);
        user_table.setRowHeight(80);
        user_table.setDefaultRenderer(Object.class, new IMR());
    
    }catch(SQLException e){
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error : " + e.getMessage());
    }
    
   }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Exit = new javax.swing.JButton();
        sales_report = new javax.swing.JButton();
        users = new javax.swing.JButton();
        register_button = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        register_button1 = new javax.swing.JButton();
        admin = new javax.swing.JButton();
        exit_admin = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        user_table = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        user_table1 = new javax.swing.JTable();

        setLayout(null);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 220, 10, 30);

        Exit.setBorderPainted(false);
        Exit.setContentAreaFilled(false);
        Exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitActionPerformed(evt);
            }
        });
        add(Exit);
        Exit.setBounds(80, 660, 60, 30);

        sales_report.setBorderPainted(false);
        sales_report.setContentAreaFilled(false);
        sales_report.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sales_reportActionPerformed(evt);
            }
        });
        add(sales_report);
        sales_report.setBounds(20, 290, 150, 40);

        users.setBorderPainted(false);
        users.setContentAreaFilled(false);
        users.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usersActionPerformed(evt);
            }
        });
        add(users);
        users.setBounds(30, 220, 110, 40);

        register_button.setBorderPainted(false);
        register_button.setContentAreaFilled(false);
        register_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_buttonActionPerformed(evt);
            }
        });
        add(register_button);
        register_button.setBounds(60, 620, 90, 20);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(30, 380, 130, 40);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(20, 460, 140, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(30, 530, 120, 40);

        register_button1.setBorderPainted(false);
        register_button1.setContentAreaFilled(false);
        register_button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_button1ActionPerformed(evt);
            }
        });
        add(register_button1);
        register_button1.setBounds(70, 620, 80, 20);

        admin.setBorderPainted(false);
        admin.setContentAreaFilled(false);
        admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminActionPerformed(evt);
            }
        });
        add(admin);
        admin.setBounds(30, 150, 140, 40);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        user_table.setBackground(java.awt.Color.lightGray);
        user_table.setFont(new java.awt.Font("Trebuchet MS", 0, 15)); // NOI18N
        user_table.setForeground(java.awt.Color.black);
        user_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Profile", "Username", "Password"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        user_table.setGridColor(java.awt.Color.white);
        user_table.setOpaque(false);
        user_table.setRowHeight(60);
        user_table.setRowSelectionAllowed(false);
        user_table.setSelectionBackground(null);
        user_table.setShowVerticalLines(true);
        user_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                user_tableMouseClicked(evt);
            }
        });
        user_table.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                user_tableKeyPressed(evt);
            }
        });
        jScrollPane2.setViewportView(user_table);

        add(jScrollPane2);
        jScrollPane2.setBounds(200, 130, 1000, 600);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/users (admin view)_1.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);

        user_table1.setBackground(java.awt.Color.lightGray);
        user_table1.setFont(new java.awt.Font("Trebuchet MS", 0, 15)); // NOI18N
        user_table1.setForeground(java.awt.Color.black);
        user_table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Profile", "Username", "Password"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        user_table1.setGridColor(java.awt.Color.white);
        user_table1.setOpaque(false);
        user_table1.setRowHeight(60);
        user_table1.setRowSelectionAllowed(false);
        user_table1.setSelectionBackground(null);
        user_table1.setShowHorizontalLines(true);
        user_table1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                user_table1KeyPressed(evt);
            }
        });
        add(user_table1);
        user_table1.setBounds(0, 0, 300, 0);
    }// </editor-fold>//GEN-END:initComponents

    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitActionPerformed
        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();
        }
    }//GEN-LAST:event_ExitActionPerformed

    private void usersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usersActionPerformed
       /*
        Admin user = new Admin(frame);
        frame.setContentPane(user);
        frame.revalidate();
        */
    }//GEN-LAST:event_usersActionPerformed

    private void register_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_buttonActionPerformed
        // TODO add your handling code here:

        Register x = new Register(frame);
        frame.setContentPane(x);

        frame.revalidate();
        frame.repaint();

    }//GEN-LAST:event_register_buttonActionPerformed

    private void sales_reportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sales_reportActionPerformed
        Login_history user = new Login_history(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_sales_reportActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories user = new categories(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
        products x = new products(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales user = new sales(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void register_button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_button1ActionPerformed
        // TODO add your handling code here:

        Register x = new Register(frame);
        frame.setContentPane(x);

        frame.revalidate();
        frame.repaint();

    }//GEN-LAST:event_register_button1ActionPerformed

    private void exit_adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_adminActionPerformed

        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();

    }//GEN-LAST:event_exit_adminActionPerformed

    private void adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminActionPerformed
        Admin user = new Admin(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_adminActionPerformed

    private void user_table1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_user_table1KeyPressed
        
    }//GEN-LAST:event_user_table1KeyPressed

    private void user_tableKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_user_tableKeyPressed
       
        
    }//GEN-LAST:event_user_tableKeyPressed

    private void user_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_user_tableMouseClicked
        int SC = user_table.getSelectedRow();

        if (SC != -1) {
            
          if (JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to remove User : " + user_table.getValueAt(SC, 2) +" ?", "",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            
              //database
            try (Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");

             PreparedStatement pst = con.prepareStatement("DELETE FROM employees WHERE ID = ?")) {

            String ID = user_table.getValueAt(SC, 0).toString();
            System.out.print("ITEM ID :" + ID);
            pst.setString(1, ID);
            pst.executeLargeUpdate();
            
            
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
              
            DefaultTableModel model = (DefaultTableModel) user_table.getModel();
            model.removeRow(SC); 
            System.out.println("User removed!");
            
            
            
        } 
          
        }
    }//GEN-LAST:event_user_tableMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Exit;
    private javax.swing.JButton admin;
    private javax.swing.JButton categories;
    private javax.swing.JButton exit_admin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton products;
    private javax.swing.JButton register_button;
    private javax.swing.JButton register_button1;
    private javax.swing.JButton sales;
    private javax.swing.JButton sales_report;
    private javax.swing.JTable user_table;
    private javax.swing.JTable user_table1;
    private javax.swing.JButton users;
    // End of variables declaration//GEN-END:variables
}
