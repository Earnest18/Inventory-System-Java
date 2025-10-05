/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;

import javax.swing.JOptionPane;
/**
 *
 * @author reyes
 */
public class categories extends javax.swing.JPanel {

    private Login_frame frame;
    public categories(Login_frame frame) {
        initComponents();
        
        this.frame = frame;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        admin = new javax.swing.JButton();
        users1 = new javax.swing.JButton();
        sales_report = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        register_button = new javax.swing.JButton();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        Lumber = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        Plumbing = new javax.swing.JButton();
        Electrical = new javax.swing.JButton();
        Concretes = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        admin.setBorderPainted(false);
        admin.setContentAreaFilled(false);
        admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminActionPerformed(evt);
            }
        });
        add(admin);
        admin.setBounds(20, 150, 150, 40);

        users1.setBorderPainted(false);
        users1.setContentAreaFilled(false);
        users1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                users1ActionPerformed(evt);
            }
        });
        add(users1);
        users1.setBounds(30, 220, 110, 40);

        sales_report.setBorderPainted(false);
        sales_report.setContentAreaFilled(false);
        sales_report.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sales_reportActionPerformed(evt);
            }
        });
        add(sales_report);
        sales_report.setBounds(20, 290, 160, 50);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(30, 380, 140, 40);

        register_button.setBorderPainted(false);
        register_button.setContentAreaFilled(false);
        register_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_buttonActionPerformed(evt);
            }
        });
        add(register_button);
        register_button.setBounds(60, 620, 90, 20);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(30, 460, 130, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 530, 120, 40);

        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1);
        jButton1.setBounds(70, 660, 72, 30);

        Lumber.setBorderPainted(false);
        Lumber.setContentAreaFilled(false);
        Lumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LumberActionPerformed(evt);
            }
        });
        add(Lumber);
        Lumber.setBounds(710, 170, 410, 210);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 380, 10, 30);

        Plumbing.setBorderPainted(false);
        Plumbing.setContentAreaFilled(false);
        Plumbing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PlumbingActionPerformed(evt);
            }
        });
        add(Plumbing);
        Plumbing.setBounds(250, 450, 410, 210);

        Electrical.setBorderPainted(false);
        Electrical.setContentAreaFilled(false);
        Electrical.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ElectricalActionPerformed(evt);
            }
        });
        add(Electrical);
        Electrical.setBounds(710, 450, 430, 210);

        Concretes.setBorderPainted(false);
        Concretes.setContentAreaFilled(false);
        Concretes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConcretesActionPerformed(evt);
            }
        });
        add(Concretes);
        Concretes.setBounds(250, 170, 410, 210);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/Categories (admin view).png"))); // NOI18N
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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void LumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LumberActionPerformed
        Lumber_Wood x = new Lumber_Wood(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_LumberActionPerformed

    private void PlumbingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlumbingActionPerformed
        Plumbing_Supplies x = new Plumbing_Supplies(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_PlumbingActionPerformed

    private void ElectricalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ElectricalActionPerformed
        Electrical_Supplies x = new Electrical_Supplies(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_ElectricalActionPerformed

    private void ConcretesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConcretesActionPerformed
        Concrete_Masonry x = new Concrete_Masonry(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_ConcretesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Concretes;
    private javax.swing.JButton Electrical;
    private javax.swing.JButton Lumber;
    private javax.swing.JButton Plumbing;
    private javax.swing.JButton admin;
    private javax.swing.JButton categories;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton products;
    private javax.swing.JButton register_button;
    private javax.swing.JButton sales;
    private javax.swing.JButton sales_report;
    private javax.swing.JButton users1;
    // End of variables declaration//GEN-END:variables
}
