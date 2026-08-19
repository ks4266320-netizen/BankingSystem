package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class transfergui extends JFrame {

    private int userId;

    private JComboBox<String> senderBox;
    private JTextField receiverField;
    private JTextField amountField;
    private JTextField descriptionField;

    public transfergui(int userId) {

        this.userId = userId;

        setTitle("Banking System - Transfer Money");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(6, 2, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 30, 30, 30
                )
        );

        JLabel title = new JLabel(
                "TRANSFER MONEY",
                SwingConstants.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        JLabel senderLabel =
                new JLabel("From Account:");

        senderBox =
                new JComboBox<>();

        JLabel receiverLabel =
                new JLabel("Receiver Account:");

        receiverField =
                new JTextField();

        JLabel amountLabel =
                new JLabel("Amount:");

        amountField =
                new JTextField();

        JLabel descriptionLabel =
                new JLabel("Description:");

        descriptionField =
                new JTextField();

        JButton transferButton =
                new JButton("Transfer");

        JButton closeButton =
                new JButton("Close");

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(senderLabel);
        panel.add(senderBox);

        panel.add(receiverLabel);
        panel.add(receiverField);

        panel.add(amountLabel);
        panel.add(amountField);

        panel.add(descriptionLabel);
        panel.add(descriptionField);

        panel.add(transferButton);
        panel.add(closeButton);

        add(panel);

        // Load user's accounts
        loadAccounts();

        // Transfer
        transferButton.addActionListener(e -> {

            transferMoney();

        });

        // Close
        closeButton.addActionListener(e -> {

            dispose();

        });
    }

    // =====================================
    // LOAD USER ACCOUNTS
    // =====================================

    private void loadAccounts() {

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con = dbconnection.getConnection();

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

                senderBox.addItem(
                        accountId + " - " + accountNumber
                );
            }

            if (senderBox.getItemCount() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "You don't have any accounts."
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
    // TRANSFER MONEY
    // =====================================

    private void transferMoney() {

        if (senderBox.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select your account."
            );

            return;
        }

        String receiver =
                receiverField.getText().trim();

        if (receiver.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter receiver account number."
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
                descriptionField.getText().trim();

        // Get sender account ID
        String selected =
                senderBox.getSelectedItem()
                        .toString();

        String accountIdText =
                selected.substring(
                        0,
                        selected.indexOf(" - ")
                );

        int senderAccountId;

        try {

            senderAccountId =
                    Integer.parseInt(accountIdText);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid sender account."
            );

            return;
        }

        // =================================
        // SECURITY CHECK
        // =================================

        if (!isUserAccount(senderAccountId)) {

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

            transfer.transferMoney(
                    senderAccountId,
                    receiver,
                    amount,
                    description
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Transfer successful!\n\n"
                    + "Amount transferred: ₹"
                    + amount
            );

            receiverField.setText("");
            amountField.setText("");
            descriptionField.setText("");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Transfer failed!\n"
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================
    // CHECK USER ACCOUNT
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