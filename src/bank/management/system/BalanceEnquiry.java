package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * Balance enquiry screen.
 *
 * The balance is calculated from the transaction history stored in the
 * {@code bank} table: every "Deposited" entry adds to the balance and every
 * "Debited" entry subtracts from it.
 */
public class BalanceEnquiry extends JFrame implements ActionListener {

    private final JButton back;
    private final String pinnumber;

    BalanceEnquiry(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 900);
        add(image);

        JLabel text = new JLabel("Your current balance is");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        JLabel balanceLabel = new JLabel("Rs " + calculateBalance());
        balanceLabel.setFont(new Font("System", Font.BOLD, 28));
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setBounds(170, 340, 400, 35);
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

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
