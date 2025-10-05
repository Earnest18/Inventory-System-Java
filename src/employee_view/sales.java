/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import admin_view.*;
import static admin_view.sales.Total_sales;
import static admin_view.sales.kwantiti;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author reyes
 */
public class sales extends javax.swing.JPanel {

    private Login_frame frame;
    public sales(Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
        RowCount();
        total_amounts();
        
        number_prod.setText(""+rowCount);
        total_amount.setText(""+sum);
        
        qb();
        TS();
        OQ();
        HS();
    }
    
    public void HS() {
    try {
       
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/equipped_employed", 
            "root", 
            ""
        );

        String query = "SELECT ID, Name, SUM(Quantity) AS total_quantity_sold " +
                       "FROM products " +
                       "GROUP BY ID, Name " +
                       "HAVING SUM(Quantity) <= ? " +   
                       "ORDER BY total_quantity_sold DESC";

        PreparedStatement pst = conn.prepareStatement(query);
        
        pst.setInt(1, 10); 

        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = (DefaultTableModel) High_sales.getModel();
        model.setRowCount(0); 

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("ID"),
                rs.getString("Name"),
                rs.getInt("total_quantity_sold")
            });
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace(); 
    }
    }
   
    public int total_quantity;
    public void OQ() {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful! sum");

        PreparedStatement updateStmt = con.prepareStatement("SELECT SUM(Quantity) AS total_quantity FROM Products");
        ResultSet rs = updateStmt.executeQuery(); 

        if (rs.next()) {
            total_quantity = rs.getInt("total_quantity"); 
        }

        rs.close();
        updateStmt.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    overall_quantity.setText(String.valueOf(total_quantity));
}
    
    public static int y;
    public static int ts;
    
    public void qb(){
        for(int x : kwantiti){
            y += x;
        }
        quantity_bought.setText("" + y);
    }
    
    public double total;
    public void TS(){
        for (double x : Total_sales){
             total += x;
        }
        total_sales.setText(String.valueOf(total));
    }

    public int rowCount = 0;
    public void RowCount(){
        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful! rows");
        
        PreparedStatement updateStmt = con.prepareStatement("SELECT COUNT(*) FROM products");
        ResultSet rs = updateStmt.executeQuery();
        
        if (rs.next()) {
        rowCount = rs.getInt(1); 
        System.out.println("Row count in 'products': " + rowCount);
            }
        rs.close();
        updateStmt.close();
        con.close();
   } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
    public Double sum;
    public Object total_amounts(){
        
        try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful! sum");
        
        PreparedStatement updateStmt = con.prepareStatement("SELECT SUM(Total) FROM products");
        ResultSet rs = updateStmt.executeQuery(); 
        
        if (rs.next()) {
                sum = rs.getDouble(1);
        }
            rs.close();
            con.close();
            updateStmt.close();
            
        } catch (Exception e){
            e.printStackTrace();
            
        }
        return sum;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        categories = new javax.swing.JButton();
        total_sales = new javax.swing.JLabel();
        quantity_bought = new javax.swing.JLabel();
        users = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        High_sales = new javax.swing.JTable();
        products = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        overall_quantity = new javax.swing.JLabel();
        number_prod = new javax.swing.JLabel();
        total_amount = new javax.swing.JLabel();
        exit_admin = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });

        setLayout(null);

        total_sales.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        total_sales.setForeground(java.awt.Color.black);
        total_sales.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(total_sales);
        total_sales.setBounds(970, 400, 130, 60);

        quantity_bought.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        quantity_bought.setForeground(java.awt.Color.black);
        quantity_bought.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        quantity_bought.setText("        ");
        add(quantity_bought);
        quantity_bought.setBounds(950, 590, 160, 60);

        users.setBorderPainted(false);
        users.setContentAreaFilled(false);
        users.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usersActionPerformed(evt);
            }
        });
        add(users);
        users.setBounds(30, 150, 140, 40);

        High_sales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Item Name"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        High_sales.setRowHeight(40);
        jScrollPane3.setViewportView(High_sales);

        add(jScrollPane3);
        jScrollPane3.setBounds(215, 330, 638, 370);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(20, 290, 140, 40);

        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1);
        jButton1.setBounds(20, 220, 160, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 380, 150, 40);

        overall_quantity.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        overall_quantity.setForeground(java.awt.Color.black);
        overall_quantity.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(overall_quantity);
        overall_quantity.setBounds(960, 220, 130, 50);

        number_prod.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        number_prod.setForeground(java.awt.Color.black);
        number_prod.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(number_prod);
        number_prod.setBounds(630, 210, 140, 60);

        total_amount.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        total_amount.setForeground(java.awt.Color.black);
        total_amount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(total_amount);
        total_amount.setBounds(300, 210, 150, 60);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 390, 10, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/sales_employee.png"))); // NOI18N
        jLabel1.setLabelFor(sales);
        jLabel1.setText("SALES");
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void usersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usersActionPerformed
        Employee user = new Employee(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_usersActionPerformed

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
       products x = new products(frame);
       frame.setContentPane(x);
       frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void exit_adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_adminActionPerformed

        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();
        }

    }//GEN-LAST:event_exit_adminActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales user = new sales(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories user = new categories(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        frame.setContentPane(new categories(frame));
        frame.revalidate();
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable High_sales;
    private javax.swing.JButton categories;
    private javax.swing.JButton exit_admin;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane3;
    public static javax.swing.JLabel number_prod;
    public static javax.swing.JLabel overall_quantity;
    private javax.swing.JButton products;
    private javax.swing.JLabel quantity_bought;
    private javax.swing.JButton sales;
    private javax.swing.JLabel total_amount;
    private javax.swing.JLabel total_sales;
    private javax.swing.JButton users;
    // End of variables declaration//GEN-END:variables
}
