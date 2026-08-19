package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class viewaccountgui extends JFrame {

    private int userId;

    private JTextArea accountArea;

    public viewaccountgui(int userId) {

        this.userId = userId;

        setTitle("Banking System - My Accounts");
        setSize(600, 450);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        // ==========================
        // MAIN PANEL
        // ==========================

        JPanel panel =
                new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        // ==========================
        // TITLE
        // ==========================

        JLabel title =
                new JLabel(
                        "MY ACCOUNTS",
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
        // TEXT AREA
        // ==========================

        accountArea =
                new JTextArea();

        accountArea.setEditable(false);

        accountArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        14
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(accountArea);

        // ==========================
        // BUTTONS
        // ==========================

        JButton refreshButton =
                new JButton("Refresh");

        JButton closeButton =
                new JButton("Close");

        JPanel buttonPanel =
                new JPanel();

        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);

        // ==========================
        // ADD COMPONENTS
        // ==========================

        panel.add(
                title,
                BorderLayout.NORTH
        );

        panel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        panel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(panel);

        // ==========================
        // REFRESH
        // ==========================

        refreshButton.addActionListener(e -> {

            loadAccounts();

        });

        // ==========================
        // CLOSE
        // ==========================

        closeButton.addActionListener(e -> {

            dispose();

        });

        // Load accounts automatically
        loadAccounts();
    }

    // ==========================
    // LOAD USER ACCOUNTS
    // ==========================

    private void loadAccounts() {

        accountArea.setText("");

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {

            con =
                    dbconnection.getConnection();

            if (con == null) {

                accountArea.setText(
                        "Database connection failed."
                );

                return;
            }

            // IMPORTANT:
            // Only get accounts belonging
            // to the logged-in user.

            String sql =
                    "SELECT * FROM accounts "
                    + "WHERE user_id = ?";

            ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    userId
            );

            rs =
                    ps.executeQuery();

            StringBuilder data =
                    new StringBuilder();

            boolean found = false;

            // ==========================
            // READ ACCOUNTS
            // ==========================

            while (rs.next()) {

                found = true;

                data.append(
                        "Account ID     : "
                );

                data.append(
                        rs.getInt("account_id")
                );

                data.append("\n");

                data.append(
                        "User ID        : "
                );

                data.append(
                        rs.getInt("user_id")
                );

                data.append("\n");

                // Account number
                try {

                    data.append(
                            "Account Number : "
                    );

                    data.append(
                            rs.getString(
                                    "account_number"
                            )
                    );

                    data.append("\n");

                } catch (SQLException ex) {

                    // Column doesn't exist
                }

                // Balance
                try {

                    data.append(
                            "Balance        : ₹"
                    );

                    data.append(
                            rs.getBigDecimal(
                                    "balance"
                            )
                    );

                    data.append("\n");

                } catch (SQLException ex) {

                    // Column doesn't exist
                }

                data.append(
                        "--------------------------------"
                );

                data.append("\n\n");
            }

            // ==========================
            // NO ACCOUNTS
            // ==========================

            if (!found) {

                accountArea.setText(
                        "You don't have any accounts."
                );

            } else {

                accountArea.setText(
                        data.toString()
                );
            }

        } catch (SQLException ex) {

            accountArea.setText(
                    "Unable to load accounts.\n\n"
                    + ex.getMessage()
            );

            ex.printStackTrace();

        } finally {

            try {

                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }

                if (con != null) {
                    con.close();
                }

            } catch (SQLException ex) {

                ex.printStackTrace();
            }
        }
    }
}