/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import admin_view.*;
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

        jButton1 = new javax.swing.JButton();
        employee_dashboard = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        Settings = new javax.swing.JButton();
        products = new javax.swing.JButton();
        LW = new javax.swing.JButton();
        ES = new javax.swing.JButton();
        PS = new javax.swing.JButton();
        CM = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        add(jButton1);
        jButton1.setBounds(70, 660, 72, 30);

        employee_dashboard.setBorderPainted(false);
        employee_dashboard.setContentAreaFilled(false);
        employee_dashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employee_dashboardActionPerformed(evt);
            }
        });
        add(employee_dashboard);
        employee_dashboard.setBounds(30, 150, 160, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 390, 160, 40);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(20, 220, 160, 40);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 220, 10, 30);

        Settings.setBorderPainted(false);
        Settings.setContentAreaFilled(false);
        Settings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsActionPerformed(evt);
            }
        });
        add(Settings);
        Settings.setBounds(20, 600, 130, 40);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(20, 290, 160, 40);

        LW.setBorderPainted(false);
        LW.setContentAreaFilled(false);
        LW.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LWActionPerformed(evt);
            }
        });
        add(LW);
        LW.setBounds(710, 170, 410, 210);

        ES.setBorderPainted(false);
        ES.setContentAreaFilled(false);
        ES.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ESActionPerformed(evt);
            }
        });
        add(ES);
        ES.setBounds(710, 450, 410, 210);

        PS.setBorderPainted(false);
        PS.setContentAreaFilled(false);
        PS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PSActionPerformed(evt);
            }
        });
        add(PS);
        PS.setBounds(250, 450, 410, 210);

        CM.setBorderPainted(false);
        CM.setContentAreaFilled(false);
        CM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CMActionPerformed(evt);
            }
        });
        add(CM);
        CM.setBounds(250, 170, 410, 210);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/Categories (admin view).png"))); // NOI18N
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int back = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (back == JOptionPane.YES_OPTION){
        Login_panel x = new Login_panel(frame);
        frame.setContentPane(x);
        frame.revalidate();
        frame.repaint();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void employee_dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employee_dashboardActionPerformed
        Employee user = new Employee(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_employee_dashboardActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        frame.setContentPane(new employee_view.sales(frame));
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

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

    private void SettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsActionPerformed
        User_settings x = new User_settings(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_SettingsActionPerformed

    private void CMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CMActionPerformed
        CM x = new CM(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_CMActionPerformed

    private void LWActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LWActionPerformed
        LW x = new LW(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_LWActionPerformed

    private void PSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PSActionPerformed
        PS x = new PS(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_PSActionPerformed

    private void ESActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ESActionPerformed
        ES x = new ES(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_ESActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CM;
    private javax.swing.JButton ES;
    private javax.swing.JButton LW;
    private javax.swing.JButton PS;
    private javax.swing.JButton Settings;
    private javax.swing.JButton categories;
    private javax.swing.JButton employee_dashboard;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton products;
    private javax.swing.JButton sales;
    // End of variables declaration//GEN-END:variables
}
