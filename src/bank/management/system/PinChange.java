package bank.management.system;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;

public class PinChange extends JFrame implements ActionListener {

    private final JPasswordField newPinField;
    private final JPasswordField confirmPinField;
    private final JButton change;
    private final JButton back;
    private final String pinnumber;

    PinChange(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 900);
        add(image);

        JLabel text = new JLabel("Change your PIN");
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setForeground(Color.WHITE);
        text.setBounds(170, 300, 400, 20);
        image.add(text);

        JLabel newPinLabel = new JLabel("New PIN");
        newPinLabel.setFont(new Font("System", Font.BOLD, 16));
        newPinLabel.setForeground(Color.WHITE);
        newPinLabel.setBounds(170, 350, 150, 25);
        image.add(newPinLabel);

        newPinField = new JPasswordField();
        newPinField.setBounds(340, 350, 150, 25);
        image.add(newPinField);

        JLabel confirmPinLabel = new JLabel("Confirm PIN");
        confirmPinLabel.setFont(new Font("System", Font.BOLD, 16));
        confirmPinLabel.setForeground(Color.WHITE);
        confirmPinLabel.setBounds(170, 395, 150, 25);
        image.add(confirmPinLabel);

        confirmPinField = new JPasswordField();
        confirmPinField.setBounds(340, 395, 150, 25);
        image.add(confirmPinField);

        change = new JButton("Change");
        change.setBounds(170, 460, 150, 25);
        change.addActionListener(this);
        image.add(change);

        back = new JButton("Back");
        back.setBounds(340, 460, 150, 25);
        back.addActionListener(this);
        image.add(back);

        setSize(850, 900);
        setLocation(200, 0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new PinChange("");
    }
}
