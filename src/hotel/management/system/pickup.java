package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;





public class Pickup extends JFrame implements ActionListener {
      JTable table;
      JButton back , submit ;
      Choice typeofcar ;
      JCheckBox available;
   Pickup(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel text = new JLabel ("Pickup Service");
        text.setFont(new Font ("Tahoma ", Font.PLAIN , 20));
        text.setBounds(400, 30, 200, 30);
        add(text);
        
        JLabel lblbed = new JLabel("Type of car");
        lblbed.setBounds(50, 100, 100, 20);
        add(lblbed);
        
        typeofcar = new Choice();
        typeofcar.setBounds(150, 100, 200, 25);
        add(typeofcar);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from driver");
            while(rs.next()){
                typeofcar.add(rs.getString("brand"));
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }
     
        JLabel il = new JLabel("Name");
        il.setBounds(30, 160, 100, 20);
        add(il);
        
        
        
        JLabel ij = new JLabel("Age");
        ij.setBounds(200, 160, 100, 20);
        add(ij);
        
        JLabel ik = new JLabel("Gender");
        ik.setBounds(330, 160, 100, 20);
        add(ik);
        
        JLabel iz = new JLabel("Company");
        iz.setBounds(460, 160, 100, 20);
        add(iz);
        
        JLabel ix = new JLabel("Brand");
        ix.setBounds(630, 160, 100, 20);
        add(ix);
        
        
        JLabel iy = new JLabel("Availability");
        iy.setBounds(740, 160, 100, 20);
        add(iy);
        
        JLabel ip = new JLabel("Location");
        ip.setBounds(890, 160, 100, 20);
        add(ip);
        
        table  = new JTable();
        table.setBounds(0, 200, 1000, 300);
        add(table);
        
        
        try{
           Conn c = new Conn();
           ResultSet rs= c.s.executeQuery("select * from driver");
           
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }
        
        catch(Exception e){
            e.printStackTrace();   
            
        }
        
        submit = new JButton("Submit");
        submit .setBackground(Color.BLACK);
        submit .setForeground(Color.WHITE);
        submit .addActionListener(this);
        submit .setBounds(300, 520, 120, 30);
        add(submit );
        
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setBounds(500, 520, 120, 30);
        add(back);
        
        
       

        setBounds(300, 200, 1000, 600);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource() == submit){ 
            
            try{
                String query = "SELECT * FROM DRIVER WHERE brand = '" 
                        + typeofcar.getSelectedItem() + "'";
                
                Conn conn = new Conn();
                ResultSet rs;
              
                   rs = conn.s.executeQuery(query);
                
                
              table.setModel(DbUtils.resultSetToTableModel(rs));
            }catch(Exception e){
                e.printStackTrace();
                
            }
            
            
        }else{
            setVisible(false);
            new Reception();
        }
       
    }
    

    
    public static void main(String[]args){
         new Pickup();
  }  
    
}