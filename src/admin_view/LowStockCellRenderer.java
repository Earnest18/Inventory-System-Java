/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admin_view;

import java.awt.Color;
import java.awt.Component;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

class LowStockCellRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {

        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // Reset icon and text
        label.setIcon(null);
        label.setText(value == null ? "" : value.toString());

        // Set image if value is an ImageIcon
        if (value instanceof ImageIcon) {
            label.setIcon((ImageIcon) value);
            label.setText(""); // Clear text when showing icon
        }

        try {
            int stockColumnIndex = 5; // adjust based on your actual column
            int stock = Integer.parseInt(table.getValueAt(row, stockColumnIndex).toString());

            if (stock <= 5) {
                label.setBackground(new Color(255, 204, 204)); // light red
            } else {
                label.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);
            }
        } catch (Exception ignored) {}

        return label;
    }
}


