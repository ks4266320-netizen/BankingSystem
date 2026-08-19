package bankingsystem;

import javax.swing.*;
import java.awt.*;

public class accountgui extends JFrame {

    private int userId;

    private JTextField accountNumberField;

    public accountgui(int userId) {

        this.userId = userId;

        setTitle("Banking System - Create Account");
        setSize(450, 300);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(3, 2, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        40, 30, 40, 30
                )
        );

        JLabel userIdLabel =
                new JLabel("User ID:");

        JLabel userIdValue =
                new JLabel(String.valueOf(userId));

        JLabel accountNumberLabel =
                new JLabel("Account Number:");

        accountNumberField =
                new JTextField();

        JButton createButton =
                new JButton("Create Account");

        JButton closeButton =
                new JButton("Close");

        panel.add(userIdLabel);
        panel.add(userIdValue);

        panel.add(
                accountNumberLabel
        );

        panel.add(
                accountNumberField
        );

        panel.add(
                createButton
        );

        panel.add(
                closeButton
        );

        add(panel);

        // ==========================
        // CREATE ACCOUNT
        // ==========================

        createButton.addActionListener(e -> {

            String accountNumber =
                    accountNumberField
                            .getText()
                            .trim();

            if (accountNumber.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter account number."
                );

                return;
            }

            try {

                /*
                 * IMPORTANT:
                 * Use the logged-in user's ID.
                 */

                account.createAccount(userId);

                JOptionPane.showMessageDialog(
                        this,
                        "Account created successfully!"
                );

                accountNumberField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Account creation failed!\n"
                        + ex.getMessage()
                );

                ex.printStackTrace();
            }
        });

        // ==========================
        // CLOSE
        // ==========================

        closeButton.addActionListener(e -> {

            dispose();

        });
    }
}