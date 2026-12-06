package cyberforce.eatm;

/**
 *
 * @author MRD Redowan-SysAdmin
 */

import java.sql.*;

public class Conn {
    Connection c;                     
    Statement s;
    public Conn(){  
        try{  
            Class.forName("com.mysql.cj.jdbc.Driver");  
            c =DriverManager.getConnection("jdbc:mysql://localhost:3333/bankmanagementsystem","root","mrdredowan2");    
            s =c.createStatement(); 
           
          
            
        }catch(Exception e){ 
            System.out.println(e);
        }  
    }  
    
}
