package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class FastCash extends JFrame implements ActionListener {

    private final JButton back;
    private final JButton[] amountButtons;
    private final int[] amounts = {100, 500, 1000, 2000, 5000, 10000};
    private final String pinnumber;

    FastCash(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 900);
        add(image);

        JLabel text = new JLabel("Select the amount you want to withdraw");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        amountButtons = new JButton[amounts.length];
        for (int i = 0; i < amounts.length; i++) {
            amountButtons[i] = new JButton("Rs " + amounts[i]);
            int x = (i % 2 == 0) ? 170 : 340;
            int y = 350 + (i / 2) * 40;
            amountButtons[i].setBounds(x, y, 135, 30);
            amountButtons[i].addActionListener(this);
            image.add(amountButtons[i]);
        }

        back = new JButton("Back");
        back.setBounds(335, 520, 150, 25);
        back.addActionListener(this);
        image.add(back);

        setSize(850, 900);
        setLocation(200, 0);
        setUndecorated(true);
        setVisible(true);
    }

    private int calculateBalance() {
        int balance = 0;
        String query = "SELECT type, amount FROM bank WHERE pin = ?";
        try {
            conn connection = new conn();
            PreparedStatement statement = connection.c.prepareStatement(query);
            statement.setString(1, pinnumber);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String type = resultSet.getString("type");
                int amount = Integer.parseInt(resultSet.getString("amount"));
                if ("Deposited".equals(type)) {
                    balance += amount;
                } else if ("Debited".equals(type)) {
                    balance -= amount;
                }
            }
            resultSet.close();
            statement.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unable to fetch balance. Please try again.");
            System.out.println(e);
        }
        return balance;
    }

    private void withdrawAmount(int amount) {
        if (amount > calculateBalance()) {
            JOptionPane.showMessageDialog(null, "Insufficient balance");
            return;
        }
        String query = "INSERT INTO bank (pin, date, type, amount) VALUES (?, ?, 'Debited', ?)";
        try {
            conn connection = new conn();
            PreparedStatement statement = connection.c.prepareStatement(query);
            statement.setString(1, pinnumber);
            statement.setString(2, new Date().toString());
            statement.setInt(3, amount);
            statement.executeUpdate();
            statement.close();
            JOptionPane.showMessageDialog(null, "Rs " + amount + " Debited Successfully");
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unable to withdraw cash. Please try again.");
            System.out.println(e);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
            return;
        }
        for (int i = 0; i < amountButtons.length; i++) {
            if (ae.getSource() == amountButtons[i]) {
                withdrawAmount(amounts[i]);
                return;
            }
        }
    }

    public static void main(String[] args) {
        new FastCash("");
    }
}
