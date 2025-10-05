/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package try_login_dark_mode_panels;


public class Employee_dark_mode extends javax.swing.JPanel {

    private admin_view.Login_frame frame;
    public Employee_dark_mode(admin_view.Login_frame frame) {
        initComponents();
        
        this.frame = frame;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        exit = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setLayout(null);

        exit.setBorderPainted(false);
        exit.setContentAreaFilled(false);
        exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitActionPerformed(evt);
            }
        });
        add(exit);
        exit.setBounds(40, 500, 72, 30);

        background.setIcon(new javax.swing.ImageIcon("C:\\Users\\reyes\\Desktop\\Earnest inventory\\employee_dark_mode.png")); // NOI18N
        add(background);
        background.setBounds(0, 0, 900, 550);
    }// </editor-fold>//GEN-END:initComponents

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        
        dark_mode_login login = new dark_mode_login(frame);
        frame.setContentPane(login);
        frame.revalidate();

    }//GEN-LAST:event_exitActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel background;
    private javax.swing.JButton exit;
    // End of variables declaration//GEN-END:variables
}
