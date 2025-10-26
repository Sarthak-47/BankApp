import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private JLabel balanceLabel;
    private User user;

    public DashboardPanel(BankApp app) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);

        JLabel title = new JLabel("Bank Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridwidth = 2; gbc.gridx = 0; gbc.gridy = 0;
        add(title, gbc);

        // Balance Label (hidden initially)
        balanceLabel = new JLabel("Balance: ");
        balanceLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        balanceLabel.setVisible(false); // hide initially
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        add(balanceLabel, gbc);

        // Deposit
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Deposit Amount:"), gbc);
        JTextField depositField = new JTextField(10);
        gbc.gridx = 1;
        add(depositField, gbc);
        JButton depositBtn = new JButton("Deposit");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(depositBtn, gbc);

        // Withdraw
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 4;
        add(new JLabel("Withdraw Amount:"), gbc);
        JTextField withdrawField = new JTextField(10);
        gbc.gridx = 1;
        add(withdrawField, gbc);
        JButton withdrawBtn = new JButton("Withdraw");
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        add(withdrawBtn, gbc);

        // Check Balance Button
        JButton checkBtn = new JButton("Check Balance");
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        add(checkBtn, gbc);

        // Logout Button
        JButton logoutBtn = new JButton("Logout");
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        add(logoutBtn, gbc);

        // Action Listeners
        depositBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(depositField.getText());
                if (amt <= 0) throw new NumberFormatException();
                BankOperations.deposit(user, amt);
                depositField.setText("");
                balanceLabel.setVisible(false); // hide balance after deposit
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid amount!");
            }
        });

        withdrawBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(withdrawField.getText());
                if (amt <= 0) throw new NumberFormatException();
                if (!BankOperations.withdraw(user, amt)) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance!");
                }
                withdrawField.setText("");
                balanceLabel.setVisible(false); // hide balance after withdrawal
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid amount!");
            }
        });

        checkBtn.addActionListener(e -> {
            balanceLabel.setText("Balance: " + BankOperations.checkBalance(user));
            balanceLabel.setVisible(true); // show balance when button clicked
        });

        logoutBtn.addActionListener(e -> {
            balanceLabel.setVisible(false); // hide balance on logout
            app.showPanel("login");
        });
    }

    public void setUser(User user) {
        this.user = user;
        balanceLabel.setVisible(false); // hide balance initially
    }
}
