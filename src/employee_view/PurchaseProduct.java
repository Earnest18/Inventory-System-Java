/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import java.awt.Image;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author reyes
 */
public class PurchaseProduct extends javax.swing.JPanel {
    public static int total_quantity;
    private admin_view.Login_frame frame;
    public PurchaseProduct(admin_view.Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
        Item_name.setText(products.name);
        price.setText("$ "+products.Price);
        Description.setText(products.description);
        quantity.setText(""+products.Quantity); 
        picture.setIcon(products.scaledIcon);
        
        buttons();
    }
    public void buttons(){
        plus.addActionListener(e -> {
            int value = Integer.parseInt(number.getText());
            number.setText(String.valueOf(value + 1));
        });

        // Decrease quantity, but not below 1
        minus.addActionListener(e -> {
            int value = Integer.parseInt(number.getText());
            if (value > 1) {
                number.setText(String.valueOf(value - 1));
            }
        });
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Item_name = new javax.swing.JLabel();
        price = new javax.swing.JLabel();
        Description = new javax.swing.JLabel();
        quantity = new javax.swing.JLabel();
        back = new javax.swing.JButton();
        buy = new javax.swing.JButton();
        number = new javax.swing.JTextField();
        plus = new javax.swing.JButton();
        minus = new javax.swing.JButton();
        picture = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        Item_name.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        Item_name.setForeground(java.awt.Color.black);
        Item_name.setToolTipText("");
        add(Item_name);
        Item_name.setBounds(710, 220, 400, 80);

        price.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        price.setForeground(java.awt.Color.black);
        add(price);
        price.setBounds(710, 290, 180, 30);
        add(Description);
        Description.setBounds(710, 320, 230, 50);

        quantity.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        quantity.setForeground(java.awt.Color.black);
        add(quantity);
        quantity.setBounds(820, 500, 40, 30);

        back.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/back_button.png"))); // NOI18N
        back.setBorderPainted(false);
        back.setContentAreaFilled(false);
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        add(back);
        back.setBounds(200, 180, 80, 50);

        buy.setBorderPainted(false);
        buy.setContentAreaFilled(false);
        buy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buyActionPerformed(evt);
            }
        });
        add(buy);
        buy.setBounds(710, 420, 150, 80);

        number.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        number.setText("1");
        add(number);
        number.setBounds(750, 383, 64, 30);

        plus.setText("+");
        add(plus);
        plus.setBounds(810, 383, 40, 30);

        minus.setText("-");
        add(minus);
        minus.setBounds(710, 383, 40, 30);
        add(picture);
        picture.setBounds(270, 240, 420, 370);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/buy product.png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        products x = new products(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_backActionPerformed

    private void buyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buyActionPerformed

    JOptionPane.showMessageDialog(null, "Product bought successfully!");
    
        int x = Integer.parseInt(number.getText());
        new sales_table_constructor(x);
        admin_view.sales.kwantiti.add(x);
        System.out.print(admin_view.sales.kwantiti);
        
        String subprice = price.getText().substring(2);
        double prize = Double.parseDouble(subprice);
        admin_view.sales.Total_sales.add(prize * Double.parseDouble(number.getText()));
        
        number.setText("1");
        admin_view.purchased.purchasedd.add(new admin_view.purchased(employee_view.products.id, 
                                       
                                       employee_view.products.name, 
                                       x, 
                                       employee_view.products.Price));
        
        
        admin_view.purchased.receipt.add(new admin_view.purchased(employee_view.products.id, 
                                       
                                       employee_view.products.name, 
                                       x, 
                                       employee_view.products.Price));
    String sql = "UPDATE products SET Quantity= ? WHERE ID = ?";
    
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
     PreparedStatement pstmt = conn.prepareStatement(sql)) {
    
    int currect_stocks = employee_view.products.Quantity;
    int deducted_stocks = (currect_stocks - x);
    pstmt.setInt(1, deducted_stocks);
    pstmt.setString(2, employee_view.products.id);
    
    int rowsAffected = pstmt.executeUpdate();

    if (rowsAffected > 0) {
        System.out.print("Product updated successfully!");
        
    } else {
        JOptionPane.showMessageDialog(null, "Update failed: Product not found.");
    }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
    }
        
        
    }//GEN-LAST:event_buyActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Description;
    private javax.swing.JLabel Item_name;
    private javax.swing.JButton back;
    private javax.swing.JButton buy;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton minus;
    public static javax.swing.JTextField number;
    private javax.swing.JLabel picture;
    private javax.swing.JButton plus;
    private javax.swing.JLabel price;
    private javax.swing.JLabel quantity;
    // End of variables declaration//GEN-END:variables
}
