import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class ATMFrame extends JFrame {
    private List<User> users;
    private User currentUser;
    private JPanel mainPanel;
    private Image backgroundImage;

    public ATMFrame() {
        users = loadUsers();
        backgroundImage = new ImageIcon("atm_bg.jpg").getImage();

        setTitle("🏦 Smart ATM - Background Mode");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        mainPanel = new ImagePanel();
        mainPanel.setLayout(new BorderLayout());
        showLoginPanel();

        add(mainPanel);
        setVisible(true);
    }

    private class ImagePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

    private void showLoginPanel() {
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(0, 0, 0, 150));
        card.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.white), "💳 ATM Login"));
        card.setPreferredSize(new Dimension(300, 200));

        JTextField usernameField = new JTextField(15);
        JPasswordField pinField = new JPasswordField(15);
        JButton loginBtn = new JButton("Login");
        JButton createBtn = new JButton("Create Account");

        card.add(Box.createVerticalStrut(10));
        card.add(new JLabel("Username:"));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(10));
        card.add(new JLabel("PIN:"));
        card.add(pinField);
        card.add(Box.createVerticalStrut(10));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(5));
        card.add(createBtn);
        card.add(Box.createVerticalStrut(10));

        loginPanel.add(card, gbc);
        mainPanel.removeAll();
        mainPanel.add(loginPanel, BorderLayout.CENTER);
        revalidate();
        repaint();

        loginBtn.addActionListener(e -> {
            String user = usernameField.getText().trim();
            String pin = new String(pinField.getPassword()).trim();
            for (User u : users) {
                if (u.getUsername().equals(user) && u.getPin().equals(pin)) {
                    currentUser = u;
                    showDashboard();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Invalid credentials!");
        });

        createBtn.addActionListener(e -> showCreateAccount());
    }

    private void showCreateAccount() {
        JTextField username = new JTextField();
        JPasswordField pin = new JPasswordField();
        JTextField deposit = new JTextField();

        Object[] msg = {
            "Username:", username,
            "PIN:", pin,
            "Initial Deposit:", deposit
        };

        int result = JOptionPane.showConfirmDialog(this, msg, "Create Account", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String u = username.getText().trim();
                String p = new String(pin.getPassword()).trim();
                double d = Double.parseDouble(deposit.getText().trim());
                users.add(new User(u, p, d));
                saveUsers();
                JOptionPane.showMessageDialog(this, "Account created successfully!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please try again.");
            }
        }
    }

    private void showDashboard() {
        JPanel dash = new JPanel(new GridLayout(3, 2, 10, 10));
        dash.setBackground(new Color(0, 0, 0, 150));
        dash.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JButton check = new JButton("💰 Check Balance");
        JButton deposit = new JButton("➕ Deposit");
        JButton withdraw = new JButton("➖ Withdraw");
        JButton history = new JButton("📜 Transaction History");
        JButton logout = new JButton("🚪 Logout");

        dash.add(check);
        dash.add(deposit);
        dash.add(withdraw);
        dash.add(history);
        dash.add(logout);

        mainPanel.removeAll();
        mainPanel.add(dash, BorderLayout.CENTER);
        revalidate();
        repaint();

        check.addActionListener(e -> JOptionPane.showMessageDialog(this, "Balance: ₹" + currentUser.getBalance()));

        deposit.addActionListener(e -> {
            String amount = JOptionPane.showInputDialog(this, "Enter deposit amount:");
            if (amount != null) {
                try {
                    double a = Double.parseDouble(amount);
                    currentUser.setBalance(currentUser.getBalance() + a);
                    currentUser.addTransaction("Deposited ₹" + a);
                    saveUsers();
                    JOptionPane.showMessageDialog(this, "Deposited ₹" + a);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid amount!");
                }
            }
        });

        withdraw.addActionListener(e -> {
            String amount = JOptionPane.showInputDialog(this, "Enter withdrawal amount:");
            if (amount != null) {
                try {
                    double a = Double.parseDouble(amount);
                    if (a <= currentUser.getBalance()) {
                        currentUser.setBalance(currentUser.getBalance() - a);
                        currentUser.addTransaction("Withdrew ₹" + a);
                        saveUsers();
                        JOptionPane.showMessageDialog(this, "Withdrawn ₹" + a);
                    } else {
                        JOptionPane.showMessageDialog(this, "Insufficient balance!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid amount!");
                }
            }
        });

        history.addActionListener(e -> JOptionPane.showMessageDialog(this, currentUser.getHistory().toString()));

        logout.addActionListener(e -> {
            currentUser = null;
            showLoginPanel();
        });
    }

    private List<User> loadUsers() {
        List<User> list = new ArrayList<>();
        File f = new File("users.txt");
        if (!f.exists()) return list;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] arr = line.split(",");
                list.add(new User(arr[0], arr[1], Double.parseDouble(arr[2])));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private void saveUsers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt"))) {
            for (User u : users) {
                bw.write(u.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
