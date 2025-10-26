import java.sql.*;

public class BankOperations {

    public static boolean deposit(User user, double amount) {
        double newBalance = user.getBalance() + amount;
        return updateBalance(user, newBalance);
    }

    public static boolean withdraw(User user, double amount) {
        if (user.getBalance() >= amount) {
            double newBalance = user.getBalance() - amount;
            return updateBalance(user, newBalance);
        }
        return false;
    }

    private static boolean updateBalance(User user, double newBalance) {
        String sql = "UPDATE users SET balance=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, newBalance);
            pstmt.setInt(2, user.getId());
            pstmt.executeUpdate();
            user.setBalance(newBalance);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static double checkBalance(User user) {
        return user.getBalance();
    }
}