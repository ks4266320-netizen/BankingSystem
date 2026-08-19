package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class deleteaccountgui extends JFrame {

    private int userId;

    private JComboBox<String> accountBox;

    public deleteaccountgui(int userId) {

        this.userId = userId;

        setTitle("Banking System - Delete Account");
        setSize(500, 300);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        // ==========================
        // MAIN PANEL
        // ==========================

        JPanel panel =
                new JPanel(
                        new GridLayout(4, 1, 10, 10)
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
                        "DELETE ACCOUNT",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        // ==========================
        // ACCOUNT COMBO BOX
        // ==========================

        accountBox =
                new JComboBox<>();

        // ==========================
        // BUTTONS
        // ==========================

        JButton deleteButton =
                new JButton("Delete Account");

        JButton closeButton =
                new JButton("Close");

        // ==========================
        // ADD COMPONENTS
        // ==========================

        panel.add(title);
        panel.add(accountBox);
        panel.add(deleteButton);
        panel.add(closeButton);

        add(panel);

        // ==========================
        // LOAD ACCOUNTS
        // ==========================

        loadAccounts();

        // ==========================
        // DELETE BUTTON
        // ==========================

        deleteButton.addActionListener(e -> {

            deleteAccount();

        });

        // ==========================
        // CLOSE BUTTON
        // ==========================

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

            con =
                    dbconnection.getConnection();

            String sql =
                    "SELECT account_id, account_number "
                    + "FROM accounts "
                    + "WHERE user_id = ?";

            ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    userId
            );

            rs =
                    ps.executeQuery();

            while (rs.next()) {

                int accountId =
                        rs.getInt("account_id");

                String accountNumber =
                        rs.getString(
                                "account_number"
                        );

                accountBox.addItem(
                        accountId
                        + " - "
                        + accountNumber
                );
            }

            if (accountBox.getItemCount() == 0) {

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
    // DELETE ACCOUNT
    // =====================================

    private void deleteAccount() {

        if (accountBox.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an account."
            );

            return;
        }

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
                    "Invalid account."
            );

            return;
        }

        // ==========================
        // CONFIRMATION
        // ==========================

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete\n"
                        + "Account ID: "
                        + accountId
                        + "?\n\n"
                        + "This action cannot be undone.",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                );

        if (result != JOptionPane.YES_OPTION) {

            return;
        }

        // ==========================
        // DELETE
        // ==========================

        Connection con = null;
        PreparedStatement ps = null;

        try {

            con =
                    dbconnection.getConnection();

            /*
             * IMPORTANT:
             *
             * user_id = ?
             *
             * prevents a user from deleting
             * another user's account.
             */

            String sql =
                    "DELETE FROM accounts "
                    + "WHERE account_id = ? "
                    + "AND user_id = ?";

            ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    accountId
            );

            ps.setInt(
                    2,
                    userId
            );

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Account deleted successfully!"
                );

                accountBox.removeItem(
                        selected
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Account could not be deleted.\n"
                        + "You may not own this account."
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Account deletion failed!\n\n"
                    + e.getMessage()
            );

            e.printStackTrace();

        } finally {

            try {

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