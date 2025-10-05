/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package employee_view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import admin_view.Login_frame;
import admin_view.Login_panel;
import admin_view.purchased;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.time.Second;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

/**
 *
 * @author reyes
 */
public class Employee extends javax.swing.JPanel {

    public static int number_row;
    public static ArrayList<Integer> totals = new ArrayList<>();
    public static TimeSeries eurodollarFutures = new TimeSeries("Sales Over Time");
    
    private Login_frame frame;
    
    public Employee(Login_frame frame) {
        initComponents();
        this.frame = frame;
        time();
        total_amounts();
        
        RowCount();
        updateChart();
       
        number_prod.setText("" + rowCount);
        total_amount.setText("" + sum);
       
        System.out.print(sum);
        
        HS();
        LS();
        
    }
    
    public void updateChart(){
        ChartPanel newChart = sales_chart();

        panels.removeAll();
        panels.setLayout(new BorderLayout());
        panels.add(newChart, BorderLayout.CENTER);
        panels.revalidate();
        panels.repaint();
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
    
    public int y;
    public int e;
    
    public void timer(){
        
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
    
     
     
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        employee_exit = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        High_sales = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        Low_sales = new javax.swing.JTable();
        time_check = new javax.swing.JLabel();
        sales = new javax.swing.JButton();
        products = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        dashboard = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        total_amount = new javax.swing.JLabel();
        number_prod = new javax.swing.JLabel();
        receipt = new javax.swing.JButton();
        history_button = new javax.swing.JButton();
        panels = new javax.swing.JPanel();
        Settings = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        linegraph_button = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(null);

        employee_exit.setBorderPainted(false);
        employee_exit.setContentAreaFilled(false);
        employee_exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employee_exitActionPerformed(evt);
            }
        });
        employee_exit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                employee_exitKeyPressed(evt);
            }
        });
        add(employee_exit);
        employee_exit.setBounds(80, 660, 50, 30);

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

        time_check.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        time_check.setForeground(java.awt.Color.black);
        add(time_check);
        time_check.setBounds(690, 20, 100, 30);

        sales.setBorderPainted(false);
        sales.setContentAreaFilled(false);
        sales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesActionPerformed(evt);
            }
        });
        add(sales);
        sales.setBounds(20, 390, 160, 30);

        products.setBorderPainted(false);
        products.setContentAreaFilled(false);
        products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productsActionPerformed(evt);
            }
        });
        add(products);
        products.setBounds(20, 300, 160, 30);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(20, 220, 160, 40);

        dashboard.setBorderPainted(false);
        dashboard.setContentAreaFilled(false);
        add(dashboard);
        dashboard.setBounds(30, 150, 140, 50);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 160, 10, 30);

        total_amount.setFont(new java.awt.Font("Segoe UI", 1, 35)); // NOI18N
        total_amount.setForeground(java.awt.Color.black);
        add(total_amount);
        total_amount.setBounds(690, 140, 150, 60);

        number_prod.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        number_prod.setForeground(java.awt.Color.black);
        add(number_prod);
        number_prod.setBounds(410, 140, 80, 60);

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

        history_button.setText("History");
        history_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                history_buttonActionPerformed(evt);
            }
        });
        add(history_button);
        history_button.setBounds(210, 680, 90, 30);
        add(panels);
        panels.setBounds(203, 229, 650, 440);

        Settings.setBorderPainted(false);
        Settings.setContentAreaFilled(false);
        Settings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsActionPerformed(evt);
            }
        });
        add(Settings);
        Settings.setBounds(20, 600, 130, 40);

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

        linegraph_button.setText("Graph");
        linegraph_button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                linegraph_buttonActionPerformed(evt);
            }
        });
        add(linegraph_button);
        linegraph_button.setBounds(210, 680, 90, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/employee_view/dashboard(employee view).png"))); // NOI18N
        jLabel1.setText("jLabel1");
        add(jLabel1);
        jLabel1.setBounds(0, 0, 1200, 720);
    }// </editor-fold>//GEN-END:initComponents

    private void employee_exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employee_exitActionPerformed
        
        
       int home = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
       if (home == JOptionPane.YES_OPTION){
           
        if (evt.getSource() == employee_exit){
            Login_panel login = new Login_panel(frame);
            frame.setContentPane(login);
            frame.revalidate();
            
        }
        }
    }//GEN-LAST:event_employee_exitActionPerformed

    private void employee_exitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_employee_exitKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ESCAPE){
            employee_exit.doClick();
        }
        
    }//GEN-LAST:event_employee_exitKeyPressed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        categories x = new categories(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_categoriesActionPerformed

    private void productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productsActionPerformed
        products x = new products(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_productsActionPerformed

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        employee_view.sales x = new employee_view.sales(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void SettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsActionPerformed
        User_settings x = new User_settings(frame);
        frame.setContentPane(x);
        frame.revalidate();
    }//GEN-LAST:event_SettingsActionPerformed

    private void history_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_history_buttonActionPerformed
    
        String[] columns = {"ID", "Item Name", "Quantity", "Price"};
        DefaultTableModel model = new DefaultTableModel(columns, 0); 

        for (purchased x : purchased.purchasedd) {
            Object[] row = {x.ID, x.Name, x.Quantity, x.Price};
            model.addRow(row); 
        }

        table.setModel(model);
        table.setRowHeight(60);

        table.setVisible(true);
        panels.setVisible(false);
        linegraph_button.setVisible(true);
        history_button.setVisible(false);

    }//GEN-LAST:event_history_buttonActionPerformed

    private void receiptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_receiptActionPerformed

        if (admin_view.purchased.receipt != null && admin_view.purchased.receipt.isEmpty()){
            JOptionPane.showMessageDialog(null, "No Recent Purchases");
            
        } else {

            if (JOptionPane.showConfirmDialog(null,
                "Are you sure you want to print receipt?",
                "", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION)
        {

            admin_view.paper_receipt receipt = new admin_view.paper_receipt();

            Timer showTimer = new Timer(0, (ActionEvent e) -> {
                receipt.setVisible(true);
                System.out.println("RECEIPT OPEN");

                Timer hideTimer = new Timer(5000, (ActionEvent ev) -> {
                    receipt.setVisible(false);
                    System.out.println("RECEIPT CLOSE");
                    admin_view.purchased.receipt.clear();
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

    private void linegraph_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_linegraph_buttonActionPerformed

        panels.setVisible(true);
        table.setVisible(false);
        history_button.setVisible(true);
        linegraph_button.setVisible(false);

    }//GEN-LAST:event_linegraph_buttonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable High_sales;
    private javax.swing.JTable Low_sales;
    private javax.swing.JButton Settings;
    private javax.swing.JButton categories;
    private javax.swing.JButton dashboard;
    private javax.swing.JButton employee_exit;
    private javax.swing.JButton history_button;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JButton linegraph_button;
    public static javax.swing.JLabel number_prod;
    private javax.swing.JPanel panels;
    private javax.swing.JButton products;
    private javax.swing.JButton receipt;
    private javax.swing.JButton sales;
    private javax.swing.JTable table;
    private javax.swing.JLabel time_check;
    private javax.swing.JLabel total_amount;
    // End of variables declaration//GEN-END:variables
}
