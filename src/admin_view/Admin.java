/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.time.Second;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

//this is the admin panel who has access to all

public class Admin extends javax.swing.JPanel {
    
    public static TimeSeries eurodollarFutures;
    public static ArrayList<admin_table_constructor> admin_table = new ArrayList<>();
    public DefaultTableModel model;
    public static Double sam;
    public static int lahat;
    public static int quantity_bought;
    private Login_frame frame;
    public Admin(Login_frame frame) {
        initComponents();
        total_amounts();
        this.frame = frame;
        table.setVisible(false);
        
        sam = sum;
        lahat = rowCount;
        
        total_amount.setText(""+sum);
        RowCount();
        number_prod.setText(""+rowCount);
        employee_view.Employee.number_row = rowCount;
        
        time();
        updateChart();
        
        LS();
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
    public void LS() {
    try {
        
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/equipped_employed", 
            "root", 
            ""
        );

        String query = "SELECT ID, Name, SUM(Quantity) AS total_quantity_sold " +
                       "FROM products " +
                       "GROUP BY ID, Name " +
                       "HAVING SUM(Quantity) >= ? " +
                       "ORDER BY total_quantity_sold ASC";
        
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setInt(1, 30); 

        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = (DefaultTableModel) Low_sales.getModel();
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
    
    public void updateChart() {
        ChartPanel newChart = sales_chart();

        panels.removeAll();
        panels.setLayout(new BorderLayout());
        panels.add(newChart, BorderLayout.CENTER);
        panels.revalidate();
        panels.repaint();
    }
    
    public Double sum;
    public Object total_amounts(){
        
        try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful!");
        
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
   
    public ChartPanel sales_chart() {
    eurodollarFutures = new TimeSeries("Sales Over Time");
   
    if (employee_view.Employee.totals == null) {
        employee_view.Employee.totals = new ArrayList<>();
        }

        if (eurodollarFutures == null) {
            eurodollarFutures = new TimeSeries("Sales Over Time");
        }
        
    try {
        long now = System.currentTimeMillis();
        
        System.out.print("Totals " + employee_view.Employee.totals.toString());
            
        long nows = System.currentTimeMillis();
        int i = employee_view.Employee.totals.size();

        for (int e : employee_view.Employee.totals) {
            eurodollarFutures.addOrUpdate(new Second(new Date(nows - 60000 * i)), e);
            i--; 
        }
        
        TimeSeriesCollection dataset = new TimeSeriesCollection();
        dataset.addSeries(eurodollarFutures);

        JFreeChart chart = ChartFactory.createTimeSeriesChart(
                "       Equipped Sales Report Chart",
                "Time",
                "Amount",
                dataset,
                true,
                true,
                false
        );

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(650, 512)); 
        chartPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        return chartPanel;

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
    
    Timer timer;
    SimpleDateFormat df;
    
    public void time(){
        
       timer = new Timer(0, new ActionListener() {
           @Override
            public void actionPerformed(ActionEvent e) {
                
                Date date = new Date();
                df = new SimpleDateFormat("hh:mm:ss a");
                
                String convert = df.format(date);
                time_check.setText(convert);
            }
       });
       
       timer.start();
        
    }
    public int rowCount = 0;
    
    public void RowCount(){
        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful!");
        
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
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panels = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        register_button = new javax.swing.JButton();
        receipt = new javax.swing.JButton();
        time_check = new javax.swing.JLabel();
        Login_history = new javax.swing.JButton();
        total_amount = new javax.swing.JLabel();
        number_prod = new javax.swing.JLabel();
        categories = new javax.swing.JButton();
        products = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        users = new javax.swing.JButton();
        admin_exit = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        Low_sales = new javax.swing.JTable();
        search = new javax.swing.JTextField();
        history_button = new javax.swing.JButton();
        linegraph_button = new javax.swing.JButton();
        search_button = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        High_sales = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        background = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(null);

        panels.setLayout(null);
        add(panels);
        panels.setBounds(203, 229, 650, 440);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        jPanel1.setLayout(null);
        add(jPanel1);
        jPanel1.setBounds(10, 150, 10, 30);

        register_button.setBorderPainted(false);
        register_button.setContentAreaFilled(false);
        register_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                register_buttonActionPerformed(evt);
            }
        });
        register_button.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                register_buttonKeyPressed(evt);
            }
        });
        add(register_button);
        register_button.setBounds(70, 620, 80, 20);

        receipt.setText("Print Receipt");
        receipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                receiptActionPerformed(evt);
            }
        });
        receipt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                receiptKeyPressed(evt);
            }
        });
        add(receipt);
        receipt.setBounds(310, 680, 120, 30);

        time_check.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        time_check.setForeground(java.awt.Color.black);
        add(time_check);
        time_check.setBounds(690, 10, 100, 40);

        Login_history.setBorderPainted(false);
        Login_history.setContentAreaFilled(false);
        Login_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Login_historyActionPerformed(evt);
            }
        });
        add(Login_history);
        Login_history.setBounds(20, 300, 160, 50);

        total_amount.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        total_amount.setForeground(java.awt.Color.black);
        total_amount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(total_amount);
        total_amount.setBounds(690, 140, 150, 60);

        number_prod.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        number_prod.setForeground(java.awt.Color.black);
        number_prod.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        add(number_prod);
        number_prod.setBounds(370, 140, 140, 60);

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
        products.setBounds(20, 450, 130, 40);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 530, 120, 40);

        users.setBorderPainted(false);
        users.setContentAreaFilled(false);
        users.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usersActionPerformed(evt);
            }
        });
        add(users);
        users.setBounds(30, 220, 110, 40);

        admin_exit.setBorderPainted(false);
        admin_exit.setContentAreaFilled(false);
        admin_exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_exitActionPerformed(evt);
            }
        });
        admin_exit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                admin_exitKeyPressed(evt);
            }
        });
        add(admin_exit);
        admin_exit.setBounds(70, 660, 72, 30);

        clear.setBorder(null);
        clear.setContentAreaFilled(false);
        clear.setDefaultCapable(false);
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        add(clear);
        clear.setBounds(640, 20, 30, 30);

        Low_sales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "ID", "Item Name"
            }
        ));
        Low_sales.setRowHeight(40);
        jScrollPane2.setViewportView(Low_sales);

        add(jScrollPane2);
        jScrollPane2.setBounds(865, 440, 325, 270);

        search.setBackground(java.awt.Color.white);
        search.setFont(new java.awt.Font("Yu Gothic UI", 0, 14)); // NOI18N
        search.setBorder(null);
        add(search);
        search.setBounds(260, 10, 370, 40);

        history_button.setText("History");
        history_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                history_buttonActionPerformed(evt);
            }
        });
        add(history_button);
        history_button.setBounds(210, 680, 90, 30);

        linegraph_button.setText("Graph");
        linegraph_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                linegraph_buttonActionPerformed(evt);
            }
        });
        add(linegraph_button);
        linegraph_button.setBounds(210, 680, 90, 30);

        search_button.setBorder(null);
        search_button.setContentAreaFilled(false);
        search_button.setDefaultCapable(false);
        search_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                search_buttonActionPerformed(evt);
            }
        });
        search_button.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                search_buttonKeyPressed(evt);
            }
        });
        add(search_button);
        search_button.setBounds(220, 10, 40, 40);

        High_sales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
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
        jScrollPane3.setBounds(865, 127, 325, 260);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Item Name", "Quantity "
            }
        ));
        table.setRowHeight(40);
        jScrollPane1.setViewportView(table);

        add(jScrollPane1);
        jScrollPane1.setBounds(210, 230, 646, 443);

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/dashboard(admin).png"))); // NOI18N
        add(background);
        background.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void register_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_buttonActionPerformed
        
        Register x = new Register(frame);
        frame.setContentPane(x);
        
        frame.revalidate();
        frame.repaint();
    }//GEN-LAST:event_register_buttonActionPerformed

    private void usersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usersActionPerformed
        users user = new users(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_usersActionPerformed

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

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
        products user = new products(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales user = new sales(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void admin_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_exitActionPerformed

        int home = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (home == JOptionPane.YES_OPTION){

            if (evt.getSource() == admin_exit){
                Login_panel login = new Login_panel(frame);
                frame.setContentPane(login);
                frame.revalidate();

            }
        }
    }//GEN-LAST:event_admin_exitActionPerformed

    private void admin_exitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_admin_exitKeyPressed

        if (evt.getKeyCode() == KeyEvent.VK_ESCAPE){
            admin_exit.doClick();
        }
    }//GEN-LAST:event_admin_exitKeyPressed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        search.setText(null);
    }//GEN-LAST:event_clearActionPerformed

    private void search_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_search_buttonActionPerformed
        if (search.getText().equalsIgnoreCase("users") || search.getText().equalsIgnoreCase("user")){
            users x = new users(frame);
            frame.setContentPane(x);
            frame.revalidate();
        } else if (search.getText().equalsIgnoreCase("sales report") || search.getText().equalsIgnoreCase("Salesreport")){
            Login_history x = new Login_history(frame);
            frame.setContentPane(x);
            frame.revalidate();
        } else if (search.getText().equalsIgnoreCase("categories") || search.getText().equalsIgnoreCase("category")){
            categories x = new categories(frame);
            frame.setContentPane(x);
            frame.revalidate();
        } else if (search.getText().equalsIgnoreCase("products") || search.getText().equalsIgnoreCase("product")){
            products x = new products(frame);
            frame.setContentPane(x);
            frame.revalidate();
        } else if (search.getText().equalsIgnoreCase("sales") || search.getText().equalsIgnoreCase("sale")){
            sales x = new sales(frame);
            frame.setContentPane(x);
            frame.revalidate();
        } 
    }//GEN-LAST:event_search_buttonActionPerformed

    private void search_buttonKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_search_buttonKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
            search_button.doClick();
        }
    }//GEN-LAST:event_search_buttonKeyPressed

    private void history_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_history_buttonActionPerformed

       table.setVisible(true);
       panels.setVisible(false);
       linegraph_button.setVisible(true);
       history_button.setVisible(false);
       
        String[] columns = {"ID", "Item Name", "Quantity", "Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0); 

        for (purchased x : purchased.purchasedd) {
            Object[] row = {x.ID, x.Name, x.Quantity, x.Price};
            model.addRow(row); 
        }

        table.setModel(model);
        table.setRowHeight(60);

    }//GEN-LAST:event_history_buttonActionPerformed

    private void linegraph_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_linegraph_buttonActionPerformed
       
       panels.setVisible(true);
       table.setVisible(false);
       history_button.setVisible(true);
       linegraph_button.setVisible(false);
       
    }//GEN-LAST:event_linegraph_buttonActionPerformed
public Timer taym, toym;

    private void receiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_receiptActionPerformed

        if (purchased.receipt != null && purchased.receipt.isEmpty()){
            JOptionPane.showMessageDialog(null, "No Recent Purchases");
            
        } else {
        
        if (JOptionPane.showConfirmDialog(null,
                "Are you sure you want to print receipt?", 
                "", JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION)
        {
                  
            paper_receipt receipt = new paper_receipt();
           
            Timer showTimer = new Timer(0, (ActionEvent e) -> {
                receipt.setVisible(true); 
                System.out.println("RECEIPT OPEN");

                Timer hideTimer = new Timer(5000, (ActionEvent ev) -> {
                    receipt.setVisible(false);
                    System.out.println("RECEIPT CLOSE");
                    purchased.receipt.clear();
                });
                hideTimer.setRepeats(false);
                hideTimer.start();
            });
            showTimer.setRepeats(false);
            showTimer.start();
        }
        }
    }//GEN-LAST:event_receiptActionPerformed

    private void receiptKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_receiptKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_0){
            receipt.doClick();
        }
    }//GEN-LAST:event_receiptKeyPressed

    private void register_buttonKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_register_buttonKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_register_buttonKeyPressed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private static javax.swing.JTable High_sales;
    private static javax.swing.JButton Login_history;
    private static javax.swing.JTable Low_sales;
    private static javax.swing.JButton admin_exit;
    private javax.swing.JLabel background;
    private static javax.swing.JButton categories;
    private static javax.swing.JButton clear;
    private static javax.swing.JButton history_button;
    private static javax.swing.JPanel jPanel1;
    private static javax.swing.JScrollPane jScrollPane1;
    private static javax.swing.JScrollPane jScrollPane2;
    private static javax.swing.JScrollPane jScrollPane3;
    private static javax.swing.JButton linegraph_button;
    private static javax.swing.JLabel number_prod;
    private static javax.swing.JPanel panels;
    private static javax.swing.JButton products;
    private static javax.swing.JButton receipt;
    private static javax.swing.JButton register_button;
    private static javax.swing.JButton sales;
    private static javax.swing.JTextField search;
    private static javax.swing.JButton search_button;
    private static javax.swing.JTable table;
    private static javax.swing.JLabel time_check;
    private static javax.swing.JLabel total_amount;
    private static javax.swing.JButton users;
    // End of variables declaration//GEN-END:variables
}
