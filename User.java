import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private String pin;
    private double balance;
    private List<String> transactionHistory;

    public User(String username, String pin, double balance) {
        this.username = username;
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    // ✅ Getters
    public String getUsername() {
        return username;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // ✅ Add a transaction message
    public void addTransaction(String transaction) {
        transactionHistory.add(transaction);
    }

    // ✅ Return transaction history
    public List<String> getHistory() {
        return transactionHistory;
    }
}
