package bank.management.system;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class withdrawl extends JFrame implements ActionListener{
    JTextField amount;
    JButton withdraw, back;
    String pinnumber;

    withdrawl(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);


        ImageIcon i1 = Icons.load("atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to Withdraw");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Railway", Font.BOLD, 14));
        amount.setBounds(170, 350, 300, 20);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(335, 485, 150, 25);
        withdraw.addActionListener(this);
        image.add(withdraw);

        
        back = new JButton("Back");
        back.setBounds(335, 520, 150, 25);
        back.addActionListener(this);
        image.add(back);


        setSize(850, 900);
        setLocation(200, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == withdraw){
            String number = amount.getText().trim();
            Date date = new Date();
            if (number.equals("")){
                JOptionPane.showMessageDialog(null, "Please Enter the amount you want to Withdraw");
            } else if (!isValidAmount(number)){
                JOptionPane.showMessageDialog(null, "Please enter a valid amount greater than zero");
            } else if (Integer.parseInt(number) > calculateBalance()){
                JOptionPane.showMessageDialog(null, "Insufficient balance");
            } else {
                try{
                conn Con = new conn();
                String query = "insert into bank values(?, ?, ?, ?)";
                PreparedStatement statement = Con.c.prepareStatement(query);
                statement.setString(1, pinnumber);
                statement.setString(2, date.toString());
                statement.setString(3, "Debited");
                statement.setString(4, number);
                statement.executeUpdate();
                statement.close();
                JOptionPane.showMessageDialog(null, "Rs " + number +" Debited Succesfully");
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

    private int calculateBalance(){
        int balance = 0;
        String query = "SELECT type, amount FROM bank WHERE pin = ?";
        try{
            conn connection = new conn();
            PreparedStatement statement = connection.c.prepareStatement(query);
            statement.setString(1, pinnumber);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                String type = resultSet.getString("type");
                int transactionAmount = Integer.parseInt(resultSet.getString("amount"));
                if ("Deposited".equals(type)){
                    balance += transactionAmount;
                } else if ("Debited".equals(type)){
                    balance -= transactionAmount;
                }
            }
            resultSet.close();
            statement.close();
        } catch (Exception e){
            System.out.println(e);
        }
        return balance;
    }

    public static void main(String[] args) {
        new withdrawl("");
    }
}
