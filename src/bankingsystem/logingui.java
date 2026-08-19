package bankingsystem;

import javax.swing.*;
import java.awt.*;

public class logingui extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public logingui() {

        setTitle("Banking System - Login");
        setSize(400, 300);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();

        panel.setLayout(
                new GridLayout(4, 2, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 30, 30, 30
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
        JButton loginButton =
                new JButton("Login");

        JButton registerButton =
                new JButton("Register");

        // Add components
        panel.add(usernameLabel);
        panel.add(usernameField);

        panel.add(passwordLabel);
        panel.add(passwordField);

        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);

        // ==========================
        // LOGIN BUTTON
        // ==========================

        loginButton.addActionListener(e -> {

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

                // Call login backend
                int userId =
                        login.loginUser(
                                username,
                                password
                        );

                // Successful login
                if (userId != -1) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Login successful!"
                    );

                    // Close login window
                    dispose();

                    // Open dashboard
                    new dashboardgui(userId)
                            .setVisible(true);

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid username or password"
                    );
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login failed!\n"
                        + ex.getMessage()
                );

                ex.printStackTrace();
            }
        });

        // ==========================
        // REGISTER BUTTON
        // ==========================

        registerButton.addActionListener(e -> {

            dispose();

            new registergui()
                    .setVisible(true);
        });
    }

    // ==========================
    // MAIN METHOD
    // ==========================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new logingui()
                    .setVisible(true);

        });
    }
}