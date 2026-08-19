package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class viewtransactiongui extends JFrame {

    private int userId;
    private JTextArea transactionArea;

    public viewtransactiongui(int userId) {

        this.userId = userId;

        setTitle("Banking System - My Transactions");
        setSize(750, 500);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        JLabel title = new JLabel(
                "MY TRANSACTIONS",
                SwingConstants.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        transactionArea = new JTextArea();

        transactionArea.setEditable(false);

        transactionArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        JScrollPane scrollPane =
                new JScrollPane(transactionArea);

        JButton refreshButton =
                new JButton("Refresh");

        JButton closeButton =
                new JButton("Close");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        loadTransactions();

        refreshButton.addActionListener(e -> {
            loadTransactions();
        });

        closeButton.addActionListener(e -> {
            dispose();
        });
    }

    private void loadTransactions() {

        transactionArea.setText("");

        String sql =
                "SELECT t.id, t.account_id, "
                + "t.transaction_type, t.amount, "
                + "t.description, t.transaction_date "
                + "FROM transactions t "
                + "INNER JOIN accounts a "
                + "ON t.account_id = a.account_id "
                + "WHERE a.user_id = ? "
                + "ORDER BY t.transaction_date DESC";

        try (
                Connection con =
                        dbconnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                StringBuilder data =
                        new StringBuilder();

                boolean found = false;

                data.append(
                        String.format(
                                "%-5s %-12s %-18s %-12s%n",
                                "ID",
                                "ACCOUNT",
                                "TYPE",
                                "AMOUNT"
                        )
                );

                data.append(
                        "------------------------------------------------------------\n"
                );

                while (rs.next()) {

                    found = true;

                    int id =
                            rs.getInt("id");

                    int accountId =
                            rs.getInt("account_id");

                    String type =
                            rs.getString(
                                    "transaction_type"
                            );

                    double amount =
                            rs.getDouble("amount");

                    String description =
                            rs.getString(
                                    "description"
                            );

                    Timestamp date =
                            rs.getTimestamp(
                                    "transaction_date"
                            );

                    data.append(
                            String.format(
                                    "%-5d %-12d %-18s ₹%-10.2f%n",
                                    id,
                                    accountId,
                                    type,
                                    amount
                            )
                    );

                    data.append(
                            "Date: "
                    );

                    data.append(date);

                    data.append("\n");

                    if (description != null
                            && !description.isEmpty()) {

                        data.append(
                                "Description: "
                        );

                        data.append(
                                description
                        );

                        data.append("\n");
                    }

                    data.append("\n");
                }

                if (!found) {

                    transactionArea.setText(
                            "You don't have any transactions."
                    );

                } else {

                    transactionArea.setText(
                            data.toString()
                    );
                }
            }

        } catch (SQLException e) {

            transactionArea.setText(
                    "Unable to load transactions.\n\n"
                    + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}