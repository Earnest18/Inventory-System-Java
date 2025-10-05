/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author reyes
 */
public class Concrete_Masonry extends javax.swing.JPanel {

    private Login_frame frame;
    public Concrete_Masonry(Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
       
        
        loadProductsByCategory("Concrete & Masonry");
    }

   public void loadProductsByCategory(String categoryName) {
    DefaultTableModel model = new DefaultTableModel() {
        @Override
        public Class<?> getColumnClass(int column) {
            if (column == 1) { 
                return ImageIcon.class;
            }
            return Object.class;
        }
    };

    model.setColumnIdentifiers(new Object[]{"ID", "Picture", "Name", "Description", "Categories", "Quantity", "Price", "Total"});

    String sql = "SELECT * FROM products WHERE Categories = ?";

    try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
         java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, categoryName);

        try (java.sql.ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                java.sql.Blob blob = rs.getBlob("Picture");
                ImageIcon icon = null;
                if (blob != null) {
                    byte[] bytes = blob.getBytes(1, (int) blob.length());
                    Image img = new ImageIcon(bytes).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    icon = new ImageIcon(img);
                }

                Object[] row = {
                    rs.getString("ID"),
                    icon,
                    rs.getString("Name"),
                    rs.getString("Description"),
                    rs.getString("Categories"),
                    rs.getInt("Quantity"),
                    rs.getDouble("Price"),
                    rs.getDouble("Total")
                };
                model.addRow(row);
            }
        }

        table.setModel(model);
        table.setRowHeight(60); 

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading products: " + ex.getMessage());
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        exit = new javax.swing.JButton();
        admin = new javax.swing.JButton();
        users1 = new javax.swing.JButton();
        Login_history = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        sales = new javax.swing.JButton();
        register_button = new javax.swing.JButton();
        exit_admin = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Code", "Picture", "Name", "Description"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setRowHeight(40);
        jScrollPane1.setViewportView(table);

        add(jScrollPane1);
        jScrollPane1.setBounds(240, 200, 920, 510);

        exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/back_button.png"))); // NOI18N
        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(210, 130, 70, 60);

        admin.setBorderPainted(false);
        admin.setContentAreaFilled(false);
        admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminActionPerformed(evt);
            }
        });
        add(admin);
        admin.setBounds(30, 150, 140, 40);

        users1.setBorderPainted(false);
        users1.setContentAreaFilled(false);
        users1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                users1ActionPerformed(evt);
            }
        });
        add(users1);
        users1.setBounds(30, 220, 110, 40);

        Login_history.setBorderPainted(false);
        Login_history.setContentAreaFilled(false);
        Login_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Login_historyActionPerformed(evt);
            }
        });
        add(Login_history);
        Login_history.setBounds(20, 300, 160, 40);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(30, 380, 140, 40);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 460, 10, 30);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 530, 120, 40);

        register_button.setBorderPainted(false);
        register_button.setContentAreaFilled(false);
        register_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_buttonActionPerformed(evt);
            }
        });
        add(register_button);
        register_button.setBounds(70, 620, 70, 20);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/Concrete & Masonry (ADMIN).png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1248, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        categories x = new categories(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_exitActionPerformed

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

    private void Login_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Login_historyActionPerformed
        Login_history user = new Login_history(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_Login_historyActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories user = new categories(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales user = new sales(frame);
        frame.setContentPane(user);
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

        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (back == JOptionPane.YES_OPTION){

            Login_panel x = new Login_panel(frame);
            frame.setContentPane(x);
            frame.revalidate();
            frame.repaint();
        }
    }//GEN-LAST:event_exit_adminActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Login_history;
    private javax.swing.JButton admin;
    private javax.swing.JButton categories;
    private javax.swing.JButton exit;
    private javax.swing.JButton exit_admin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton register_button;
    private javax.swing.JButton sales;
    private javax.swing.JTable table;
    private javax.swing.JButton users1;
    // End of variables declaration//GEN-END:variables
}
