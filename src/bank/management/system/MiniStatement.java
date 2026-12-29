package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class MiniStatement extends JFrame implements ActionListener {

    private final JButton back;
    private final String pinnumber;
    private int balance;

    MiniStatement(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 900);
        add(image);

        JLabel text = new JLabel("Your last five transactions");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(170, 280, 400, 20);
        image.add(text);

        List<String> recentTransactions = loadRecentTransactions();
        if (recentTransactions.isEmpty()) {
            JLabel emptyLabel = new JLabel("No transactions found");
            emptyLabel.setFont(new Font("System", Font.PLAIN, 14));
            emptyLabel.setForeground(Color.WHITE);
            emptyLabel.setBounds(170, 320, 500, 20);
            image.add(emptyLabel);
        } else {
            for (int i = 0; i < recentTransactions.size(); i++) {
                JLabel transactionLabel = new JLabel(recentTransactions.get(i));
                transactionLabel.setFont(new Font("System", Font.PLAIN, 13));
                transactionLabel.setForeground(Color.WHITE);
                transactionLabel.setBounds(170, 320 + i * 28, 520, 20);
                image.add(transactionLabel);
            }
        }

        JLabel balanceLabel = new JLabel("Current balance: Rs " + balance);
        balanceLabel.setFont(new Font("System", Font.BOLD, 16));
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setBounds(170, 470, 400, 20);
        image.add(balanceLabel);

        back = new JButton("Back");
        back.setBounds(335, 520, 150, 25);
        back.addActionListener(this);
        image.add(back);

        setSize(850, 900);
        setLocation(200, 0);
        setUndecorated(true);
        setVisible(true);
    }

    private List<String> loadRecentTransactions() {
        List<String> transactions = new ArrayList<>();
        String query = "SELECT date, type, amount FROM bank WHERE pin = ?";
        try {
            conn connection = new conn();
            PreparedStatement statement = connection.c.prepareStatement(query);
            statement.setString(1, pinnumber);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String date = resultSet.getString("date");
                String type = resultSet.getString("type");
                int amount = Integer.parseInt(resultSet.getString("amount"));
                if ("Deposited".equals(type)) {
                    balance += amount;
                } else if ("Debited".equals(type)) {
                    balance -= amount;
                }
                transactions.add(date + "   " + type + "   Rs " + amount);
            }
            resultSet.close();
            statement.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Unable to fetch mini statement. Please try again.");
            System.out.println(e);
        }
        int start = Math.max(0, transactions.size() - 5);
        List<String> recentTransactions = new ArrayList<>(transactions.subList(start, transactions.size()));
        Collections.reverse(recentTransactions);
        return recentTransactions;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}
