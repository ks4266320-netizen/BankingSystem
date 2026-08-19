package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;
public class account {
	public static boolean createAccount(int userId) {

        try {

            Connection con = dbconnection.getConnection();

            // Generate a 10-digit account number
            Random random = new Random();
            String accountNumber = String.format(
                    "%010d",
                    random.nextLong(1_000_000_000L, 10_000_000_000L)
            );

            String sql =
                    "INSERT INTO accounts (user_id, account_number, balance) "
                    + "VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setString(2, accountNumber);
            ps.setDouble(3, 0.00);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Account created successfully!"
                );
                System.out.println(
                        "Account Number: " + accountNumber
                );

                con.close();

                return true;
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Account creation failed!");
            e.printStackTrace();
        }

        return false;
    }
}
