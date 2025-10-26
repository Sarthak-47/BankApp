
import javax.swing.*;
import java.awt.*;

public class BankApp extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private User currentUser;

    public BankApp() {
        setTitle("Bank Account Management");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Panels
        LoginPanel loginPanel = new LoginPanel(this);
        RegisterPanel registerPanel = new RegisterPanel(this);
        DashboardPanel dashboardPanel = new DashboardPanel(this);

        mainPanel.add(loginPanel, "login");
        mainPanel.add(registerPanel, "register");
        mainPanel.add(dashboardPanel, "dashboard");

        add(mainPanel);
        cardLayout.show(mainPanel, "login");

        setVisible(true);
    }

    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        ((DashboardPanel) mainPanel.getComponent(2)).setUser(user);
    }

    public User getCurrentUser() { return currentUser; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankApp::new);
    }
}
