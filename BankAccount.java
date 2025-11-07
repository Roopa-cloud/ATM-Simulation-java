// BankAccount.java
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private double balance;
    private List<String> history;

    public BankAccount(double balance) {
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited ₹" + amount);
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdrew ₹" + amount);
            return true;
        }
        return false;
    }

    public List<String> getHistory() {
        return history;
    }
}
