package bankingsystem;

import javax.swing.*;
import java.awt.*;

public class dashboardgui extends JFrame {

    private int userId;

    public dashboardgui(int userId) {

        this.userId = userId;

        setTitle("Banking System - Dashboard");

        setSize(500, 600);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        // ==========================
        // MAIN PANEL
        // ==========================

        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(9, 1, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 50, 30, 50
                )
        );

        // ==========================
        // TITLE
        // ==========================

        JLabel title =
                new JLabel(
                        "BANKING SYSTEM",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        // ==========================
        // BUTTONS
        // ==========================

        JButton accountButton =
                new JButton("Create Account");

        JButton depositButton =
                new JButton("Deposit");

        JButton withdrawButton =
                new JButton("Withdraw");

        JButton transferButton =
                new JButton("Transfer Money");

        JButton viewAccountButton =
                new JButton("View Accounts");

        JButton transactionButton =
                new JButton("View Transactions");

        JButton deleteAccountButton =
                new JButton("Delete Account");

        JButton logoutButton =
                new JButton("Logout");

        // ==========================
        // ADD COMPONENTS
        // ==========================

        panel.add(title);

        panel.add(accountButton);

        panel.add(depositButton);

        panel.add(withdrawButton);

        panel.add(transferButton);

        panel.add(viewAccountButton);

        panel.add(transactionButton);

        panel.add(deleteAccountButton);

        panel.add(logoutButton);

        add(panel);

        // ==================================================
        // CREATE ACCOUNT
        // ==================================================

        accountButton.addActionListener(e -> {

            new accountgui(userId).setVisible(true);

        });

        // ==================================================
        // DEPOSIT
        // ==================================================

        depositButton.addActionListener(e -> {

            new depositgui(userId).setVisible(true);

        });

        // ==================================================
        // WITHDRAW
        // ==================================================

        withdrawButton.addActionListener(e -> {

            new withdrawgui(userId).setVisible(true);

        });

        // ==================================================
        // TRANSFER
        // ==================================================

        transferButton.addActionListener(e -> {

            new transfergui(userId).setVisible(true);

        });

        // ==================================================
        // VIEW ACCOUNTS
        // ==================================================
        viewAccountButton.addActionListener(e -> {

            new viewaccountgui(userId).setVisible(true);

        });
        // ==================================================
        // VIEW TRANSACTIONS
        // ==================================================

        transactionButton.addActionListener(e -> {

            new viewtransactiongui(userId).setVisible(true);

        });

        // ==================================================
        // DELETE ACCOUNT
        // ==================================================

        deleteAccountButton.addActionListener(e -> {

            new deleteaccountgui(userId).setVisible(true);

        });
        // ==================================================
        // LOGOUT
        // ==================================================

        logoutButton.addActionListener(e -> {

            int result =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );

            if (result == JOptionPane.YES_OPTION) {

                // Close dashboard
                dispose();

                // Open login GUI
                new logingui().setVisible(true);
            }
        });
    }

    // ==========================
    // TEST DASHBOARD
    // ==========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new dashboardgui(1).setVisible(true);

        });
    }
}