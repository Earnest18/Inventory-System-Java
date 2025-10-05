/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package admin_view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author reyes
 */
public class products extends javax.swing.JPanel {
    
    public ImageIcon imageIcon;
    public File selectedFile;
    public String ap;
    public static DefaultTableModel model;
    public static Object AR;
   
    private Login_frame frame;
    public products(Login_frame frame) {
        initComponents();
        
        this.frame = frame;
      
        Item_name.requestFocusInWindow();
        items();
        total();
        for (int i = 0; i < table.getColumnCount(); i++) {
    table.getColumnModel().getColumn(i).setCellRenderer(new LowStockCellRenderer());
    }
        
        
        
    }
    
   public void clear(){
       Item_name.setText(null);
       discription.setText(null);
       Price.setText(null);
       quantity.setSelectedIndex(0);
              
              Picture.setIcon(null);
              Picture.setText("Choose");
   }
    
    public int total;
    public void total(){
        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        System.out.println("Connection successful!");
        
        java.sql.Statement st = con.createStatement();

        
        ResultSet rs = st.executeQuery("SELECT id, TRIM(Quantity) AS Quantity, TRIM(Price) AS Price FROM products");
        PreparedStatement updateStmt = con.prepareStatement("UPDATE products SET Total = ? WHERE id = ?");

        
        while (rs.next()) {
            String id = rs.getString("id"); 
            String quantityStr = rs.getString("Quantity").trim(); 
            String priceStr = rs.getString("Price").trim(); 

            try {
                int quantity = Integer.parseInt(quantityStr); 
                int price = Integer.parseInt(priceStr); 

                
                total = quantity * price;
                
                
                updateStmt.setInt(1, total); 
                updateStmt.setString(2, id); 

                
                updateStmt.executeUpdate();
            } catch (NumberFormatException e) {
                System.out.println("Invalid data encountered for row with id: " + id);
                  }
        }

        rs.close();
        updateStmt.close();
        st.close();
        con.close();
        
   } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void showProductDetails(String name, String dscription, int quan, double pricey){
        Item_name.setText(name);
        discription.setText(dscription);
        Price.setText(""+pricey);
    }

    
    
    public void items(){
       
    String query = "SELECT * FROM products";
    model = new DefaultTableModel();
    
    try{
        java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
        
        java.sql.Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        java.sql.ResultSetMetaData rsmd = rs.getMetaData();

        int column = rsmd.getColumnCount();
         for (int i = 1 ; i <= column; i++){
             model.addColumn(rsmd.getColumnName(i));
         }
        while (rs.next()) {
            Object[] row = new Object[column];
            for (int i = 1; i <= column; i++) {
                if (i == 2) { 
                    java.sql.Blob blob = rs.getBlob(i);
                    if (blob != null) {
                        byte[] imageBytes = blob.getBytes(1, (int) blob.length());
                        ImageIcon icon = new ImageIcon(imageBytes);
                        Image image = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                        row[i - 1] = new ImageIcon(image);
                    } else {
                        row[i - 1] = null;
                    }
                } else {
                    row[i - 1] = rs.getObject(i);
                }
            }
            model.addRow(row);
            
            DefaultTableCellRenderer centeralign = new DefaultTableCellRenderer();
            centeralign.setHorizontalAlignment(SwingConstants.CENTER);

            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centeralign);
            }
        }
        
         DefaultTableCellRenderer centeralign = new DefaultTableCellRenderer();
         centeralign.setHorizontalAlignment(SwingConstants.CENTER);

            for (int i = 0; i < table.getColumnCount(); i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centeralign);
            }
        
        table.updateUI();
        table.setModel(model);
        table.setRowHeight(80);
        table.setDefaultRenderer(Object.class, new IMR());
    
    
    }catch(SQLException e){
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error : " + e.getMessage());
    }
   }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        teabol = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        Picture = new javax.swing.JButton();
        admin = new javax.swing.JButton();
        users1 = new javax.swing.JButton();
        Login_history = new javax.swing.JButton();
        categories = new javax.swing.JButton();
        sales = new javax.swing.JButton();
        register_button = new javax.swing.JButton();
        exit_admin = new javax.swing.JButton();
        Item_name = new javax.swing.JTextField();
        Price = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        discription = new javax.swing.JTextField();
        Delete = new javax.swing.JButton();
        reload = new javax.swing.JButton();
        clear = new javax.swing.JButton();
        add = new javax.swing.JButton();
        category = new javax.swing.JComboBox<>();
        quantity = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();

        setLayout(null);

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Item ID", "Photo", "Name", "Quantity", "Price", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setRowHeight(70);
        table.setShowHorizontalLines(true);
        table.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                tableMouseMoved(evt);
            }
        });
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tableMousePressed(evt);
            }
        });
        table.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tableKeyPressed(evt);
            }
        });
        teabol.setViewportView(table);

        add(teabol);
        teabol.setBounds(201, 160, 660, 560);

        Picture.setBackground(java.awt.Color.white);
        Picture.setFont(new java.awt.Font("Segoe UI", 0, 7)); // NOI18N
        Picture.setForeground(java.awt.Color.black);
        Picture.setText("Choose File");
        Picture.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PictureActionPerformed(evt);
            }
        });
        Picture.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PictureKeyPressed(evt);
            }
        });
        add(Picture);
        Picture.setBounds(986, 580, 80, 23);

        admin.setBorderPainted(false);
        admin.setContentAreaFilled(false);
        admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminActionPerformed(evt);
            }
        });
        add(admin);
        admin.setBounds(30, 150, 140, 40);

        users1.setBorderPainted(false);
        users1.setContentAreaFilled(false);
        users1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                users1ActionPerformed(evt);
            }
        });
        add(users1);
        users1.setBounds(30, 220, 110, 40);

        Login_history.setBorderPainted(false);
        Login_history.setContentAreaFilled(false);
        Login_history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Login_historyActionPerformed(evt);
            }
        });
        add(Login_history);
        Login_history.setBounds(20, 300, 160, 40);

        categories.setBorderPainted(false);
        categories.setContentAreaFilled(false);
        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        add(categories);
        categories.setBounds(30, 380, 140, 40);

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
        register_button.setBounds(70, 620, 70, 20);

        exit_admin.setBorderPainted(false);
        exit_admin.setContentAreaFilled(false);
        exit_admin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_adminActionPerformed(evt);
            }
        });
        add(exit_admin);
        exit_admin.setBounds(70, 660, 70, 30);

        Item_name.setBackground(java.awt.Color.white);
        Item_name.setForeground(java.awt.Color.black);
        Item_name.setBorder(null);
        Item_name.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Item_nameKeyPressed(evt);
            }
        });
        add(Item_name);
        Item_name.setBounds(930, 348, 220, 26);

        Price.setBackground(java.awt.Color.white);
        Price.setForeground(java.awt.Color.black);
        Price.setBorder(null);
        Price.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PriceActionPerformed(evt);
            }
        });
        add(Price);
        Price.setBounds(1010, 470, 140, 32);

        jPanel1.setBackground(new java.awt.Color(204, 204, 0));
        add(jPanel1);
        jPanel1.setBounds(10, 460, 10, 30);

        discription.setBackground(java.awt.Color.white);
        discription.setForeground(java.awt.Color.black);
        discription.setBorder(null);
        discription.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                discriptionKeyPressed(evt);
            }
        });
        add(discription);
        discription.setBounds(930, 410, 220, 30);

        Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/delete.png"))); // NOI18N
        Delete.setBorderPainted(false);
        Delete.setContentAreaFilled(false);
        Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteActionPerformed(evt);
            }
        });
        add(Delete);
        Delete.setBounds(860, 230, 60, 60);

        reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/reload.png"))); // NOI18N
        reload.setBorderPainted(false);
        reload.setContentAreaFilled(false);
        reload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadActionPerformed(evt);
            }
        });
        add(reload);
        reload.setBounds(860, 170, 60, 50);

        clear.setBorderPainted(false);
        clear.setContentAreaFilled(false);
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });
        add(clear);
        clear.setBounds(1040, 610, 110, 50);

        add.setBorderPainted(false);
        add.setContentAreaFilled(false);
        add.setDefaultCapable(false);
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        add(add);
        add.setBounds(930, 610, 110, 50);

        category.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", "Concrete & Masonry", "Lumber & Wood", "Plumbing Supplies", "Electrical Supplies" }));
        category.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryActionPerformed(evt);
            }
        });
        add(category);
        category.setBounds(924, 530, 233, 38);

        quantity.setBackground(java.awt.Color.white);
        quantity.setForeground(java.awt.Color.black);
        quantity.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "60", "61", "62", "63", "64", "65", "66", "67", "68", "69", "70", "71", "72", "73", "74", "75", "76", "77", "78", "79", "80", "81", "82", "83", "84", "85", "86", "87", "88", "89", "90", "91", "92", "93", "94", "95", "96", "97", "98", "99", "100" }));
        quantity.setBorder(null);
        add(quantity);
        quantity.setBounds(925, 468, 66, 34);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/admin_view/products(admin view).png"))); // NOI18N
        jLabel1.setText("add");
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

    private void salesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesActionPerformed
        sales user = new sales(frame);
        frame.setContentPane(user);
        frame.revalidate();
    }//GEN-LAST:event_salesActionPerformed

    private void register_buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_register_buttonActionPerformed
        // TODO add your handling code here:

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

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
       
        if (category.getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(null, "Please choose category");
        } else {
        
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");
        System.out.print("connection successful!");
        
        Random random = new Random();
        int random_id = random.nextInt(900000) + 100000;
        String random_ID = Integer.toString(random_id);
        String query = "INSERT INTO products (ID, Picture, Name, Description, Categories, Quantity, Price, Total) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        
        ps.setString(1, " " + random_ID);
        File imageFile = new File(ap); 
        FileInputStream fis = new FileInputStream(imageFile);
        
        ps.setBinaryStream(2, fis, (int) imageFile.length()); 
        
        String qua = quantity.getSelectedItem().toString();
        int quan = Integer.parseInt(qua);
        
        String pri = Price.getText();
        int pric = Integer.parseInt(pri);
        
        ps.setString(3, Item_name.getText());
        ps.setString(4, discription.getText());
        ps.setString(5, category.getSelectedItem().toString());
        ps.setInt(6, quan);
        ps.setInt(7, pric);
        ps.setInt(8, total);
        
        if (ps.executeUpdate() > 0){
            JOptionPane.showMessageDialog(null, "Product Added successfully!");
            Item_name.requestFocus();
            clear();
            
        } else {
        } 
        loadProductsToTable();
        ps.close();
        con.close();
       
} catch (NullPointerException e){
    JOptionPane.showMessageDialog(null, "Please enter profile picture");
}catch (ClassNotFoundException e){
    JOptionPane.showMessageDialog(null, "JDBC Driver not found");
    e.printStackTrace();
}catch(SQLIntegrityConstraintViolationException e){
    JOptionPane.showMessageDialog(null, "Username or Password already exists");
}catch (Exception e){
    System.out.print("error!" + e.getMessage());
    e.printStackTrace();
}
        }
    }//GEN-LAST:event_addActionPerformed

    private void PictureActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PictureActionPerformed
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setDialogTitle("Select an Image");
                fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

                // Filter to allow only image files (jpg, png, etc.)
                FileNameExtensionFilter filter = new FileNameExtensionFilter(
                        "Image files", "jpg", "jpeg", "png", "gif", "bmp");
                fileChooser.setFileFilter(filter);
                int result = fileChooser.showOpenDialog(frame);
                if (result == JFileChooser.APPROVE_OPTION) {
                    selectedFile = fileChooser.getSelectedFile();

                    imageIcon = new ImageIcon(selectedFile.getAbsolutePath());
                    ap = selectedFile.getAbsolutePath();
                    
                    Picture.setIcon(imageIcon);
                    Picture.setText(""); // Remove the default text in the JLabel
                }
                
                
    }//GEN-LAST:event_PictureActionPerformed

    private void reloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadActionPerformed
    
        if (category.getSelectedIndex() == 0){
            JOptionPane.showMessageDialog(null, "Please choose Category");
        } else {
        
    String name = Item_name.getText();
    String description = discription.getText();
    double price = Double.parseDouble(Price.getText());
    int Quantity = Integer.parseInt(quantity.getSelectedItem().toString());
    String Category = category.getSelectedItem().toString();
    String PID = table.getValueAt(selectedRow,0).toString();

    String sql = "UPDATE products SET Name = ?, Description = ?, Price = ?, Quantity= ?, Categories = ? WHERE ID = ?";

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
     PreparedStatement pstmt = conn.prepareStatement(sql)) {
     System.out.print(Category);
     
    pstmt.setString(1, name);
    pstmt.setString(2, description);
    pstmt.setDouble(3, price);
    pstmt.setInt(4, Quantity);
    pstmt.setString(5, Category);
    pstmt.setString(6, PID);
    
    int rowsAffected = pstmt.executeUpdate();

    if (rowsAffected > 0) {
        JOptionPane.showMessageDialog(null, "Product updated successfully!");
        loadProductsToTable(); 
        
        Item_name.setText(null);
        Price.setText(null);
        quantity.setSelectedIndex(-1);
        discription.setText(null);  
        ap = "";
        Item_name.setText(null);
        
        
    } else {
        JOptionPane.showMessageDialog(null, "Update failed: Product not found.");
    }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
    }
        }
    }//GEN-LAST:event_reloadActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
       
        int x = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear form?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (x == JOptionPane.YES_OPTION){
        
            clear();
            
        }
    }//GEN-LAST:event_clearActionPerformed

    private void DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteActionPerformed
     int x = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete table?", "", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

     if (x == JOptionPane.YES_OPTION){
         System.out.print("Product table deleted");
         model.setRowCount(0);
         JOptionPane.showMessageDialog(null, "Table products Successfully deleted!");
        
     try{    
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");
        System.out.print("connection successful!");
        
        String query = "TRUNCATE TABLE products";
        PreparedStatement ps = con.prepareStatement(query);
        
        ps.executeUpdate();
        
        con.close();
        ps.close();
        
     }catch(Exception e){
         e.printStackTrace();
     }
     }
    }//GEN-LAST:event_DeleteActionPerformed

   public String productId;
   public int selectedRow;
   public double pricey;
    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        
        Object[] options = {"View Details", "Delete", "Cancel"};

        int choice = JOptionPane.showOptionDialog(
        null,
        "Please choose action",
        "Clarification",
        JOptionPane.YES_NO_CANCEL_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
    );
       
selectedRow = table.getSelectedRow();

if (selectedRow == -1) {
    JOptionPane.showMessageDialog(null, "Please select a row first.");
    return;  
}

if (choice == JOptionPane.YES_OPTION) {
        try {
       
        Object iconObj = table.getValueAt(selectedRow, 1);
        ImageIcon originalIcon = (iconObj instanceof ImageIcon) ? (ImageIcon) iconObj : null;

        ImageIcon scaledIcon = null;
        if (originalIcon != null) {
            Image scaledImage = originalIcon.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
            scaledIcon = new ImageIcon(scaledImage);
        }

        String product = String.valueOf(table.getValueAt(selectedRow, 2));
        String description = String.valueOf(table.getValueAt(selectedRow, 3));
        int quantity = Integer.parseInt(String.valueOf(table.getValueAt(selectedRow, 5)));
        double price = Double.parseDouble(String.valueOf(table.getValueAt(selectedRow, 6)));

        System.out.println("The price of the product is: " + price);

        String productId = String.valueOf(table.getValueAt(selectedRow, 0)); 

        showProductDetails(product, description, quantity, price);

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading product details: " + ex.getMessage());
    }
        } else if (choice == JOptionPane.NO_OPTION){
    
    try (Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/equipped_employed", "root", "");

             PreparedStatement pst = con.prepareStatement("DELETE FROM products WHERE ID = ?")) {

            String ID = table.getValueAt(selectedRow, 0).toString();
            System.out.print("ITEM ID :" + ID);
            pst.setString(1, ID);
            
            int affectedRows = pst.executeUpdate();

            if (affectedRows > 0) {
                model.removeRow(selectedRow);
                
            } else {
                JOptionPane.showMessageDialog(null, "Failed to delete from database.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    
    model.removeRow(selectedRow);
    System.out.println("Item Removed Successfully!");
    
    
    }

        
        
    }//GEN-LAST:event_tableMouseClicked

    private void tableMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseMoved
      
    }//GEN-LAST:event_tableMouseMoved
public int updated_quantity;
    private void tableMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMousePressed
       
    }//GEN-LAST:event_tableMousePressed

    private void PriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PriceActionPerformed

    private void categoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryActionPerformed
        if (category.getSelectedIndex() == 0){
            JOptionPane.showConfirmDialog(null, "Please choose the product category");
        }
    }//GEN-LAST:event_categoryActionPerformed

    private void Item_nameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Item_nameKeyPressed
       if (evt.getKeyCode() == KeyEvent.VK_ENTER){
           
           if (Item_name.contains(null)){
               JOptionPane.showMessageDialog(null, "Please fill in item name");
           } else {
               discription.requestFocus();
           } 
       }
        
        
    }//GEN-LAST:event_Item_nameKeyPressed

    private void discriptionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discriptionKeyPressed
        
        if (evt.getKeyCode() == KeyEvent.VK_ENTER){
           if (discription.equals(null)){
               JOptionPane.showMessageDialog(null, "Please give a simple description about the product");
           } else {
               Price.requestFocus();
           } 
       }
        
    }//GEN-LAST:event_discriptionKeyPressed

    private void PictureKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PictureKeyPressed
       
        
    }//GEN-LAST:event_PictureKeyPressed

    private void tableKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tableKeyPressed
       
        int clicked = table.getSelectedRow();
        
        if (clicked != -1){
            
            table.remove(clicked);
            System.out.print("\nRow removed successfully!");
            
        }
    }//GEN-LAST:event_tableKeyPressed

    private void loadProductsToTable() {
        model.setRowCount(0);  // clear table
        String sql = "SELECT * FROM products";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/equipped_employed", "root", "");
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
    java.sql.Blob blob = rs.getBlob("Picture");
    ImageIcon imageIcon = null;

    if (blob != null) {
        byte[] bytes = blob.getBytes(1, (int) blob.length());
        ImageIcon originalIcon = new ImageIcon(bytes);
        Image scaledImage = originalIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH); // adjust size
        imageIcon = new ImageIcon(scaledImage);
    }

    Object[] row = {
        rs.getString("ID"),
        imageIcon,
        rs.getString("Name"),
        rs.getString("Description"),
        rs.getString("Categories"),
        rs.getInt("Quantity"),
        rs.getDouble("Price"),
        rs.getDouble("Total")
    };

    model.addRow(row);
}

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading products: " + ex.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Delete;
    private javax.swing.JTextField Item_name;
    private javax.swing.JButton Login_history;
    private javax.swing.JButton Picture;
    private javax.swing.JTextField Price;
    private javax.swing.JButton add;
    private javax.swing.JButton admin;
    private javax.swing.JButton categories;
    private javax.swing.JComboBox<String> category;
    private javax.swing.JButton clear;
    private javax.swing.JTextField discription;
    private javax.swing.JButton exit_admin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JComboBox<String> quantity;
    private javax.swing.JButton register_button;
    private javax.swing.JButton reload;
    private javax.swing.JButton sales;
    private javax.swing.JTable table;
    private javax.swing.JScrollPane teabol;
    private javax.swing.JButton users1;
    // End of variables declaration//GEN-END:variables

    
}
