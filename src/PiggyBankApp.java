import javax.swing.*;
import java.awt.*;

public class PiggyBankApp extends JFrame {
    private JLabel label = new JLabel("Balance: $0", SwingConstants.CENTER);
    private JButton deposit = new JButton("Deposit");
    private JButton withdraw = new JButton("Withdraw");
    private JButton reset = new JButton("Reset");
    // TODO: a PiggyBank field

    public PiggyBankApp() {
        setTitle("Piggy Bank");
        setSize(360, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel buttons = new JPanel();
        buttons.add(deposit);
        buttons.add(withdraw);
        buttons.add(reset);
        add(label, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        // TODO: listeners
    }

    // TODO: refresh()

    public static void main(String[] args) {
        new PiggyBankApp().setVisible(true);
    }
}
