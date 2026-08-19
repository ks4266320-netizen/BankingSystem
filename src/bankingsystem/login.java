package bankingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;

public class login {

    public static int loginUser(String username, String password) {

        Connection con = null;

        try {

            con = dbconnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return -1;
            }

            // Get user information
            String sql =
                    "SELECT id, password_hash, failed_attempts, locked "
                    + "FROM users "
                    + "WHERE username = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            // User does not exist
            if (!rs.next()) {

                System.out.println("Invalid username or password.");

                con.close();

                return -1;
            }

            // Get user ID
            int userId = rs.getInt("id");

            String storedHash =
                    rs.getString("password_hash");

            int failedAttempts =
                    rs.getInt("failed_attempts");

            boolean locked =
                    rs.getBoolean("locked");

            // Check if account is locked
            if (locked) {

                System.out.println(
                        "Account is locked!"
                );

                con.close();

                return -1;
            }

            // Hash entered password
            String enteredHash =
                    hashPassword(password);

            // Check password
            if (enteredHash.equals(storedHash)) {

                // Reset failed attempts
                String resetSql =
                        "UPDATE users "
                        + "SET failed_attempts = 0 "
                        + "WHERE id = ?";

                PreparedStatement resetPs =
                        con.prepareStatement(resetSql);

                resetPs.setInt(1, userId);

                resetPs.executeUpdate();

                System.out.println(
                        "Login successful!"
                );

                System.out.println(
                        "Welcome, " + username + "!"
                );

                con.close();

                // Return logged-in user's ID
                return userId;

            } else {

                failedAttempts++;

                if (failedAttempts >= 3) {

                    // Lock account
                    String lockSql =
                            "UPDATE users "
                            + "SET failed_attempts = ?, locked = 1 "
                            + "WHERE id = ?";

                    PreparedStatement lockPs =
                            con.prepareStatement(lockSql);

                    lockPs.setInt(1, failedAttempts);
                    lockPs.setInt(2, userId);

                    lockPs.executeUpdate();

                    System.out.println(
                            "Account locked after 3 failed attempts!"
                    );

                } else {

                    // Increase failed attempts
                    String updateSql =
                            "UPDATE users "
                            + "SET failed_attempts = ? "
                            + "WHERE id = ?";

                    PreparedStatement updatePs =
                            con.prepareStatement(updateSql);

                    updatePs.setInt(1, failedAttempts);
                    updatePs.setInt(2, userId);

                    updatePs.executeUpdate();

                    System.out.println(
                            "Invalid username or password."
                    );

                    System.out.println(
                            "Failed attempts: "
                            + failedAttempts
                            + "/3"
                    );
                }

                con.close();

                return -1;
            }

        } catch (Exception e) {

            System.out.println("Login failed!");
            e.printStackTrace();

            return -1;
        }
    }

    // Password hashing
    public static String hashPassword(String password)
            throws Exception {

        MessageDigest md =
                MessageDigest.getInstance("SHA-256");

        byte[] hash =
                md.digest(password.getBytes("UTF-8"));

        StringBuilder hexString =
                new StringBuilder();

        for (byte b : hash) {

            String hex =
                    Integer.toHexString(0xff & b);

            if (hex.length() == 1) {
                hexString.append('0');
            }

            hexString.append(hex);
        }

        return hexString.toString();
    }
}