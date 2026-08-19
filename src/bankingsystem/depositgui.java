package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class depositgui extends JFrame {

    private int userId;

    private JComboBox<String> accountBox;
    private JTextField amountField;
    private JTextField descriptionField;

    public depositgui(int userId) {

        this.userId = userId;

        setTitle("Banking System - Deposit");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 30, 30, 30
                )
        );

        JLabel title = new JLabel(
                "DEPOSIT MONEY",
                SwingConstants.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        JLabel accountLabel =
                new JLabel("Select Account:");

        accountBox =
                new JComboBox<>();

        JLabel amountLabel =
                new JLabel("Amount:");

        amountField =
                new JTextField();

        JLabel descriptionLabel =
                new JLabel("Description:");

        descriptionField =
                new JTextField();

        JButton depositButton =
                new JButton("Deposit");

        JButton closeButton =
                new JButton("Close");

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(accountLabel);
        panel.add(accountBox);

        panel.add(amountLabel);
        panel.add(amountField);

        panel.add(descriptionLabel);
        panel.add(descriptionField);

        panel.add(depositButton);
        panel.add(closeButton);

        add(panel);

        // Load only this user's accounts
        loadAccounts();

        // Deposit button
        depositButton.addActionListener(e -> {

            depositMoney();

        });

        // Close button
        closeButton.addActionListener(e -> {

            dispose();

        });
    }

    // =====================================
    // LOAD USER'S ACCOUNTS
    // =====================================

    private void loadAccounts() {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = dbconnection.getConnection();

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );

                return;
            }

            String sql =
                    "SELECT account_id, account_number "
                    + "FROM accounts "
                    + "WHERE user_id = ?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            rs = ps.executeQuery();

            while (rs.next()) {

                int accountId =
                        rs.getInt("account_id");

                String accountNumber =
                        rs.getString("account_number");

                accountBox.addItem(
                        accountId + " - " + accountNumber
                );
            }

            if (accountBox.getItemCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "You don't have any accounts.\n"
                        + "Please create an account first."
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load accounts!\n"
                    + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (ps != null)
                    ps.close();

                if (con != null)
                    con.close();

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // =====================================
    // DEPOSIT MONEY
    // =====================================

    private void depositMoney() {

        if (accountBox.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an account."
            );

            return;
        }

        String amountText =
                amountField.getText().trim();

        if (amountText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter amount."
            );

            return;
        }

        double amount;

        try {

            amount =
                    Double.parseDouble(amountText);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid amount."
            );

            return;
        }

        if (amount <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Amount must be greater than zero."
            );

            return;
        }

        String description =
                descriptionField
                        .getText()
                        .trim();

        // Get selected account ID
        String selected =
                accountBox
                        .getSelectedItem()
                        .toString();

        String accountIdText =
                selected.substring(
                        0,
                        selected.indexOf(" - ")
                );

        int accountId;

        try {

            accountId =
                    Integer.parseInt(
                            accountIdText
                    );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid account selected."
            );

            return;
        }

        // =================================
        // SECURITY CHECK
        // =================================

        if (!isUserAccount(accountId)) {

            JOptionPane.showMessageDialog(
                    this,
                    "You are not authorized to use this account."
            );

            return;
        }

        // =================================
        // CALL BACKEND
        // =================================

        try {

            deposit.depositMoney(
                    accountId,
                    amount,
                    description
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Deposit successful!\n\n"
                    + "Amount deposited: ₹"
                    + amount
            );

            amountField.setText("");
            descriptionField.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Deposit failed!\n"
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================
    // CHECK ACCOUNT BELONGS TO USER
    // =====================================

    private boolean isUserAccount(int accountId) {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = dbconnection.getConnection();

            String sql =
                    "SELECT account_id "
                    + "FROM accounts "
                    + "WHERE account_id = ? "
                    + "AND user_id = ?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, accountId);
            ps.setInt(2, userId);

            rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();

            return false;

        } finally {

            try {

                if (rs != null)
                    rs.close();

                if (ps != null)
                    ps.close();

                if (con != null)
                    con.close();

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }
}