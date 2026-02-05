package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Reception extends JFrame implements ActionListener {

   JButton newCustomer ,rooms, department ,allEmployee ,mangerInfo ,customerInfo ,searchRoom, Update ,roomStatus ,pickup,Logout ,chekout;

           
           
    Reception() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
    
        newCustomer = new JButton("New Customer Form");
        newCustomer.setBounds(10, 30, 200, 30);
        newCustomer.setBackground(Color.BLACK);
        newCustomer.setForeground(Color.WHITE);
        newCustomer.addActionListener(this);
        add(newCustomer);
                
        rooms = new JButton("Rooms");
        rooms.setBounds(10, 70, 200, 30);
        rooms.setBackground(Color.BLACK);
        rooms.setForeground(Color.WHITE);
        rooms.addActionListener(this);
        add(rooms);
        
        
        department = new JButton("Department");
        department.setBounds(10, 110, 200, 30);
        department.setBackground(Color.BLACK);
        department.setForeground(Color.WHITE);
        department.addActionListener(this);
        add(department);
        
        allEmployee = new JButton("All Emplyoee");
        allEmployee.setBounds(10, 150, 200, 30);
        allEmployee.setBackground(Color.BLACK);
        allEmployee.setForeground(Color.WHITE);
        allEmployee.addActionListener(this);
        add(allEmployee);
        
        customerInfo = new JButton("Customer Info");
        customerInfo.setBounds(10, 190, 200, 30);
        customerInfo.setBackground(Color.BLACK);
        customerInfo.setForeground(Color.WHITE);
        customerInfo.addActionListener(this);
        add(customerInfo);
        
        
        mangerInfo = new JButton("Manger Info");
        mangerInfo.setBounds(10, 230, 200, 30);
        mangerInfo.setBackground(Color.BLACK);
        mangerInfo.setForeground(Color.WHITE);
        mangerInfo.addActionListener(this);
        add(mangerInfo);
        
        chekout = new JButton("Chekout");
        chekout.setBounds(10, 270, 200, 30);
        chekout.setBackground(Color.BLACK);
        chekout.setForeground(Color.WHITE);
        chekout.addActionListener(this);
        add(chekout);
        
        Update = new JButton("Update status");
        Update.setBounds(10, 310, 200, 30);
        Update.setBackground(Color.BLACK);
        Update.setForeground(Color.WHITE);
        Update.addActionListener(this);
        add(Update);
        
        roomStatus = new JButton("Update Room status");
        roomStatus.setBounds(10, 350, 200, 30);
        roomStatus.setBackground(Color.BLACK);
        roomStatus.setForeground(Color.WHITE);
        roomStatus.addActionListener(this);
        add(roomStatus );
        
        pickup = new JButton("Pickup Service");
        pickup.setBounds(10, 390, 200, 30);
        pickup.setBackground(Color.BLACK);
        pickup.setForeground(Color.WHITE);
        pickup.addActionListener(this);
        add(pickup);
        
        searchRoom = new JButton("Search Room");
        searchRoom .setBounds(10, 430, 200, 30);
        searchRoom .setBackground(Color.BLACK);
        searchRoom .setForeground(Color.WHITE);
        searchRoom.addActionListener(this);
        add(searchRoom );
        
        Logout = new JButton("Logout");
        Logout.setBounds(10, 470, 200, 30);
        Logout.setBackground(Color.BLACK);
        Logout.setForeground(Color.WHITE);
        Logout.addActionListener(this);
        add(Logout);
        
       ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
       JLabel image = new JLabel(i1);
       image.setBounds(250, 30, 500, 470);
       add(image);
       
       
       
       
        setBounds(350, 200, 800, 570);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == newCustomer){
            setVisible(false); 
             new AddCustomer();
        }else if(ae.getSource() == rooms){
            setVisible(false);
            new Room();
        }else if (ae.getSource() == department){
            setVisible(false);
             new Department();
        }else if(ae.getSource() == allEmployee){
            setVisible(false);
            new EmployeeInfo();
        }else if (ae.getSource()== mangerInfo ){
            setVisible(false);
            new ManagerInfo();
        }else if (ae.getSource() ==  customerInfo){
            
            setVisible(false);
            new CustomerInfo();
            
            
            
        }else if (ae.getSource() == searchRoom) {
        setVisible(false);
        new SearchRoom();
        
        
        } else if (ae.getSource() == Update){
             setVisible(false);
              new UpdateCheck();
    } else if (ae.getSource()== roomStatus){
        setVisible(false);
        new UpdateRoom();
    }else if(ae.getSource() == pickup){
        setVisible(false);
        new Pickup();
    }else if(ae.getSource()  ==chekout){
        setVisible(false);
        new CheckOut();
    }else if(ae.getSource() == Logout){
       setVisible(false);   
    }
        
        
    }
    public static void main(String[] args) {
         new Reception();
    }
}
