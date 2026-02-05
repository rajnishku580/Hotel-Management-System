package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;





public class Department extends JFrame implements ActionListener {
      JTable table;
      JButton back;
      
    Department(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
       
        
        JLabel il = new JLabel("Depertment");
        il.setBounds(180, 10, 100, 20);
        add(il);
        
        
        
        JLabel ij = new JLabel("Budget");
        ij.setBounds(370, 10, 100, 20);
        add(ij);
        
        table  = new JTable();
        table.setBounds(0, 50, 700, 350);
        add(table);
        
        
        try{
           Conn c = new Conn();
           ResultSet rs= c.s.executeQuery("select * from department");
           
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch(Exception e){
            e.printStackTrace();   
            
        }
        
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setBounds(280, 400, 120, 30);
        add(back);
        
        
       

        setBounds(400, 200, 700, 480);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Reception();
    }
    
    
    public static void main(String[]args){
         new Department();
  }  
    
}
