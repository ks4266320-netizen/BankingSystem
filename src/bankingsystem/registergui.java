package bankingsystem;

import javax.swing.*;
import java.awt.*;

public class registergui extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public registergui() {

        setTitle("Banking System - Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(3, 2, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        40, 30, 40, 30
                )
        );

        // Username
        JLabel usernameLabel =
                new JLabel("Username:");

        usernameField =
                new JTextField();

        // Password
        JLabel passwordLabel =
                new JLabel("Password:");

        passwordField =
                new JPasswordField();

        // Buttons
        JButton registerButton =
                new JButton("Register");

        JButton backButton =
                new JButton("Back");

        // Add components
        panel.add(usernameLabel);
        panel.add(usernameField);

        panel.add(passwordLabel);
        panel.add(passwordField);

        panel.add(registerButton);
        panel.add(backButton);

        add(panel);

        // ==========================
        // REGISTER BUTTON
        // ==========================

        registerButton.addActionListener(e -> {

            String username =
                    usernameField.getText().trim();

            String password =
                    new String(
                            passwordField.getPassword()
                    );

            // Check empty fields
            if (username.isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter username and password"
                );

                return;
            }

            try {

                // Call backend registration
                register.registeruser(
                        username,
                        password
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Registration successful!"
                );

                // Clear fields
                usernameField.setText("");
                passwordField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration failed!\n"
                        + ex.getMessage()
                );

                ex.printStackTrace();
            }
        });

        // ==========================
        // BACK BUTTON
        // ==========================

        backButton.addActionListener(e -> {

            dispose();

            new logingui().setVisible(true);
        });
    }

    // ==========================
    // MAIN METHOD
    // ==========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new registergui().setVisible(true);

        });
    }
}