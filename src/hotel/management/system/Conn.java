
package hotel.management.system;

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    Conn(){
      try {
           Class.forName("com.mysql.cj.jdbc.Driver");

            
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotelmanagementsystem",
                "root",
                "Rajnish@123#"
            );

            s = c.createStatement();
            System.out.println("Database Connected ✅");

        } catch (Exception e) {
            System.out.println("Database Connection Failed ❌");
            e.printStackTrace();
        }
    }
}
     
    

