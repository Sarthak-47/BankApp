
import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {
    public RegisterPanel(BankApp app) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);

        JLabel title = new JLabel("Bank Registration");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridwidth = 2;
        gbc.gridx = 0; gbc.gridy = 0;
        add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Username:"), gbc);
        JTextField usernameField = new JTextField(15);
        gbc.gridx = 1;
        add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);
        JPasswordField passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        add(passwordField, gbc);

        JButton registerBtn = new JButton("Register");
        gbc.gridx = 0; gbc.gridy = 3;
        add(registerBtn, gbc);

        JButton goLoginBtn = new JButton("Back to Login");
        gbc.gridx = 1;
        add(goLoginBtn, gbc);

        registerBtn.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }
            boolean success = UserDAO.registerUser(new User(username, password));
            if (success) {
                JOptionPane.showMessageDialog(this, "Registration successful!");
                usernameField.setText(""); passwordField.setText("");
                app.showPanel("login");
            } else {
                JOptionPane.showMessageDialog(this, "Username already exists!");
            }
        });

        goLoginBtn.addActionListener(e -> app.showPanel("login"));
    }
}
