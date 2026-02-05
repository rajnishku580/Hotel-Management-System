package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;





public class  ManagerInfo extends JFrame implements ActionListener {
      JTable table;
      JButton back;
      
    ManagerInfo(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        
        
        JLabel il = new JLabel("Name");
        il.setBounds(10, 10, 100, 20);
        add(il);
        
        
        
        JLabel ij = new JLabel("Age");
        ij.setBounds(160, 10, 100, 20);
        add(ij);
        
        JLabel ik = new JLabel("Gender");
        ik.setBounds(280, 10, 100, 20);
        add(ik);
        
        JLabel iz = new JLabel("Job");
        iz.setBounds(390, 10, 100, 20);
        add(iz);
        
        JLabel ix = new JLabel("Salary ");
        ix.setBounds(500, 10, 100, 20);
        add(ix);
        
        JLabel ic = new JLabel("Phone ");
        ic.setBounds(640, 10, 100, 20);
        add(ic);
        
       JLabel iv = new JLabel("Email  ");
        iv.setBounds(780, 10, 100, 20);
        add(iv);       
              
        JLabel in = new JLabel("Aadhar ");
        in.setBounds(880, 10, 100, 20);
        add(in);
        
        table  = new JTable();
        table.setBounds(0, 40, 1000, 400);
        add(table);
        
        
        try{
           Conn c = new Conn();
           ResultSet rs= c.s.executeQuery("select * from employee where job = 'Manager'");
           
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
         new ManagerInfo();
  }  
    
}

