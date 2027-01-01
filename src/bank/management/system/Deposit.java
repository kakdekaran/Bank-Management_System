package bank.management.system;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.PreparedStatement;

public class Deposit extends JFrame implements ActionListener{
    JTextField amount;
    JButton deposit, back;
    String pinnumber;

    Deposit(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);


        ImageIcon i1 = Icons.load("atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Railway", Font.BOLD, 14));
        amount.setBounds(170, 350, 300, 20);
        image.add(amount);

        deposit = new JButton("Deposit");
        deposit.setBounds(335, 485, 150, 25);
        deposit.addActionListener(this);
        image.add(deposit);

        
        back = new JButton("Back");
        back.setBounds(335, 520, 150, 25);
        back.addActionListener(this);
        image.add(back);


        setSize(850, 900);
        setLocation(200, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == deposit){
            String number = amount.getText().trim();
            Date date = new Date();
            if (number.equals("")){
                JOptionPane.showMessageDialog(null, "Please Enter the amount you want to deposit");
            } else if (!isValidAmount(number)){
                JOptionPane.showMessageDialog(null, "Please enter a valid amount greater than zero");
            } else {
                try{
                conn Con = new conn();
                String query = "insert into bank values(?, ?, ?, ?)";
                PreparedStatement statement = Con.c.prepareStatement(query);
                statement.setString(1, pinnumber);
                statement.setString(2, date.toString());
                statement.setString(3, "Deposited");
                statement.setString(4, number);
                statement.executeUpdate();
                statement.close();
                JOptionPane.showMessageDialog(null, "Rs " + number +" Deposited Succesfully");
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
                } catch (Exception e){
                    System.out.println(e);
                }
            }
        }else if (ae.getSource() == back){
            new Transactions(pinnumber).setVisible(true);
        }

    }

    private boolean isValidAmount(String number){
        try{
            return Integer.parseInt(number) > 0;
        } catch (NumberFormatException e){
            return false;
        }
    }

    public static void main(String[] args) {
        new Deposit("");
    }
}
