/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employee_view;

import java.util.Date;
import org.jfree.data.time.Second;

/**
 *
 * @author reyes
 */
public class sales_table_constructor {
    
    public sales_table_constructor(int x) {
        if (Employee.eurodollarFutures != null) {
            Employee.eurodollarFutures.addOrUpdate(new Second(new Date()), x);
        }
        
        Employee.totals.add(x);
    }
}
