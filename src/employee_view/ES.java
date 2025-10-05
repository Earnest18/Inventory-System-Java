/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author reyes
 */
public class ES extends javax.swing.JPanel {

    private admin_view.Login_frame frame;
    public ES(admin_view.Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
        loadProductsByCategory("Electrical Supplies");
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
        employee_dashboard = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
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

        employee_dashboard.setBorderPainted(false);
        employee_dashboard.setContentAreaFilled(false);
        employee_dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employee_dashboardActionPerformed(evt);
            }
        });
        add(employee_dashboard);
        employee_dashboard.setBounds(30, 150, 160, 40);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 220, 10, 30);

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

        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1);
        jButton1.setBounds(70, 660, 72, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/Electrical supplies (EMPLOYEE).png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        categories x = new categories(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_exitActionPerformed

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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
            admin_view.Login_panel x = new admin_view.Login_panel(frame);
            frame.setContentPane(x);
            frame.revalidate();
            frame.repaint();
        }
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton employee_dashboard;
    private javax.swing.JButton exit;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton products;
    private javax.swing.JButton sales;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
