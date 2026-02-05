package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;





public class Room extends JFrame implements ActionListener {
      JTable table;
      JButton back;
      
    Room(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icons/eight.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500, 0, 600, 600);
        add(image);
        
        JLabel il = new JLabel("Room Number");
        il.setBounds(10, 10, 100, 20);
        add(il);
        
        
        
        JLabel ij = new JLabel("Availibility");
        ij.setBounds(100, 10, 100, 20);
        add(ij);
        
        JLabel ik = new JLabel("Status");
        ik.setBounds(200, 10, 100, 20);
        add(ik);
        
        JLabel iz = new JLabel("Price");
        iz.setBounds(300, 10, 100, 20);
        add(iz);
        
        JLabel ix = new JLabel("Bed type");
        ix.setBounds(400, 10, 100, 20);
        add(ix);
        
        
        
        table  = new JTable();
        table.setBounds(0, 40, 500, 400);
        add(table);
        
        
        try{
           Conn c = new Conn();
           ResultSet rs= c.s.executeQuery("select * from room");
           
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch(Exception e){
            e.printStackTrace();   
            
        }
        
        
        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setBounds(200, 500, 120, 30);
        add(back);
        
        
       

        setBounds(300, 200, 1050, 600);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Reception();
    }
    
    
    public static void main(String[]args){
         new Room();
  }  
    
}
