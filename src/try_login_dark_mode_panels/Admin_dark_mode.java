/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package try_login_dark_mode_panels;

public class Admin_dark_mode extends javax.swing.JPanel {

    private admin_view.Login_frame frame;
    public Admin_dark_mode(admin_view.Login_frame frame) {
        initComponents();
        
        this.frame = frame;
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        register_button = new javax.swing.JButton();
        exit = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setLayout(null);

        register_button.setBorderPainted(false);
        register_button.setContentAreaFilled(false);
        register_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_buttonActionPerformed(evt);
            }
        });
        add(register_button);
        register_button.setBounds(30, 470, 90, 30);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(30, 500, 90, 30);

        background.setIcon(new javax.swing.ImageIcon("C:\\Users\\reyes\\Desktop\\Earnest inventory\\admin_view_dark_mode.png")); // NOI18N
        add(background);
        background.setBounds(0, 0, 900, 550);
    }// </editor-fold>//GEN-END:initComponents

    private void register_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_buttonActionPerformed
        
        Register_dark_mode x = new Register_dark_mode(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_register_buttonActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        dark_mode_login x = new dark_mode_login(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_exitActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JButton exit;
    private javax.swing.JButton register_button;
    // End of variables declaration//GEN-END:variables
}
