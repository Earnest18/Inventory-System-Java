/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package admin_view;

import java.util.ArrayList;
import javax.swing.ImageIcon;

/**
 * @author reyes
 */

public class purchased {
    
    public static ArrayList<purchased> purchasedd = new ArrayList<>();
    public static ArrayList<purchased> receipt = new ArrayList<>();
    
    public String ID, Name;
    public int Quantity;
    public Double Price;
    public purchased(String ID,  String Name, int Quantity, Double Price){
        
        this.ID = ID;
        this.Name = Name;
        this.Quantity = Quantity;
        this.Price = Price;
    }
    
}
