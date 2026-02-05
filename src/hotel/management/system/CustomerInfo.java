package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;





public class   CustomerInfo extends JFrame implements ActionListener {
      JTable table;
      JButton back;
      
     CustomerInfo(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        
        
        JLabel il = new JLabel("Docament");
        il.setBounds(10, 10, 100, 20);
        add(il);
        
        
        
        JLabel ij = new JLabel("Number");
        ij.setBounds(140, 10, 100, 20);
        add(ij);
        
        JLabel ik = new JLabel("Name");
        ik.setBounds(260, 10, 100, 20);
        add(ik);
        
        JLabel iz = new JLabel("Gender");
        iz.setBounds(380, 10, 100, 20);
        add(iz);
        
        JLabel ix = new JLabel("Country ");
        ix.setBounds(500, 10, 100, 20);
        add(ix);
        
        JLabel ic = new JLabel("Room Number");
        ic.setBounds(640, 10, 100, 20);
        add(ic);
        
       JLabel iv = new JLabel("Checkintime");
        iv.setBounds(770, 10, 100, 20);
        add(iv);       
              
        JLabel in = new JLabel("Deposit");
        in.setBounds(890, 10, 100, 20);
        add(in);
        
        table  = new JTable();
        table.setBounds(0, 40, 1000, 400);
        add(table);
        
        
        try{
           Conn c = new Conn();
           ResultSet rs= c.s.executeQuery("select * from customer");
           
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch(Exception e){
            e.printStackTrace();   
            
        }
        
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setBounds(420, 500, 120, 30);
        add(back);
        
        
       

        setBounds(300, 200, 1000, 600);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Reception();
    }
    
    
    public static void main(String[]args){
         new CustomerInfo();
  }  
    
}
