package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class withdraw {
	public static boolean withdrawMoney(
            int accountId,
            double amount,
            String description) {

        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
            return false;
        }

        Connection con = null;

        try {

            con = dbconnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed.");
                return false;
            }

            con.setAutoCommit(false);
            String balanceSql =
                    "SELECT balance FROM accounts "
                    + "WHERE account_id = ?";

            PreparedStatement balancePs =
                    con.prepareStatement(balanceSql);

            balancePs.setInt(1, accountId);

            ResultSet rs = balancePs.executeQuery();

            if (!rs.next()) {

                System.out.println("Account not found.");
                con.rollback();
                con.close();

                return false;
            }

            double balance = rs.getDouble("balance");
            if (balance < amount) {

                System.out.println("Insufficient balance.");
                con.rollback();
                con.close();

                return false;
            }

            // Subtract amount from balance
            String updateSql =
                    "UPDATE accounts "
                    + "SET balance = balance - ? "
                    + "WHERE account_id = ?";

            PreparedStatement updatePs =
                    con.prepareStatement(updateSql);

            updatePs.setDouble(1, amount);
            updatePs.setInt(2, accountId);

            updatePs.executeUpdate();
            String transactionSql =
                    "INSERT INTO transactions "
                    + "(account_id, transaction_type, amount, description) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement transactionPs =
                    con.prepareStatement(transactionSql);

            transactionPs.setInt(1, accountId);
            transactionPs.setString(2, "WITHDRAW");
            transactionPs.setDouble(3, amount);
            transactionPs.setString(4, description);

            transactionPs.executeUpdate();

            // Save both operations
            con.commit();

            System.out.println("Withdrawal successful!");
            System.out.println("Amount withdrawn: " + amount);
            System.out.println("Remaining balance: " + (balance - amount));

            con.close();

            return true;
        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception rollbackError) {
                rollbackError.printStackTrace();
            }

            System.out.println("Withdrawal failed!");
            e.printStackTrace();

            return false;
        }
    }
}
