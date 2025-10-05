/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class sales extends javax.swing.JPanel {
    public static ArrayList<Integer> kwantiti = new ArrayList<>();
    public static ArrayList<Double> Total_sales = new ArrayList<>();
    private Login_frame frame;
    public sales(Login_frame frame) {
        initComponents();
        RowCount();
        total_amounts();
        this.frame = frame;
        
        number_prod.setText(""+rowCount);
        total_amount.setText(""+sum);
        qb();
        TS();
        HS();
        OQ();
        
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
    public double total;
    public void TS(){
        for (double x : Total_sales){
             total += x;
        }
        total_sales.setText(String.valueOf(total));
    }
    
    public static int y;
    public static int ts;
    
    public void qb(){
        for(int x : kwantiti){
            y += x;
        }
        quantity_bought.setText("" + y);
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

        admin = new javax.swing.JButton();
        login_history = new javax.swing.JButton();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        register_button = new javax.swing.JButton();
        exit_admin = new javax.swing.JButton();
        overall_quantity = new javax.swing.JLabel();
        categories = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        High_sales = new javax.swing.JTable();
        users1 = new javax.swing.JButton();
        number_prod = new javax.swing.JLabel();
        total_sales = new javax.swing.JLabel();
        quantity_bought = new javax.swing.JLabel();
        total_amount = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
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
        admin.setBounds(30, 150, 140, 40);

        login_history.setBorderPainted(false);
        login_history.setContentAreaFilled(false);
        login_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                login_historyActionPerformed(evt);
            }
        });
        add(login_history);
        login_history.setBounds(20, 290, 160, 40);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(30, 460, 120, 40);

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
        register_button.setBounds(70, 620, 80, 20);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        overall_quantity.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        overall_quantity.setForeground(java.awt.Color.black);
        overall_quantity.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(overall_quantity);
        overall_quantity.setBounds(970, 230, 130, 50);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(30, 380, 140, 40);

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

        users1.setBorderPainted(false);
        users1.setContentAreaFilled(false);
        users1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                users1ActionPerformed(evt);
            }
        });
        add(users1);
        users1.setBounds(20, 220, 110, 40);

        number_prod.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        number_prod.setForeground(java.awt.Color.black);
        number_prod.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(number_prod);
        number_prod.setBounds(620, 220, 160, 60);

        total_sales.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        total_sales.setForeground(java.awt.Color.black);
        total_sales.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(total_sales);
        total_sales.setBounds(960, 400, 140, 60);

        quantity_bought.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        quantity_bought.setForeground(java.awt.Color.black);
        quantity_bought.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(quantity_bought);
        quantity_bought.setBounds(940, 600, 180, 60);

        total_amount.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        total_amount.setForeground(java.awt.Color.black);
        total_amount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(total_amount);
        total_amount.setBounds(300, 220, 150, 60);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 540, 10, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/admin_sales.png"))); // NOI18N
        jLabel1.setLabelFor(sales);
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void adminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminActionPerformed
        Admin user = new Admin(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_adminActionPerformed

    private void login_historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_login_historyActionPerformed
        Login_history x = new Login_history(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_login_historyActionPerformed

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
       products x = new products(frame);
       frame.setContentPane(x);
       frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void register_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_buttonActionPerformed
       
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

    private void users1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_users1ActionPerformed
        users user = new users(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_users1ActionPerformed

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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable High_sales;
    private javax.swing.JButton admin;
    private javax.swing.JButton categories;
    private javax.swing.JButton exit_admin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JButton login_history;
    public static javax.swing.JLabel number_prod;
    public static javax.swing.JLabel overall_quantity;
    private javax.swing.JButton products;
    private javax.swing.JLabel quantity_bought;
    private javax.swing.JButton register_button;
    private javax.swing.JButton sales;
    private javax.swing.JLabel total_amount;
    private javax.swing.JLabel total_sales;
    private javax.swing.JButton users1;
    // End of variables declaration//GEN-END:variables
}
