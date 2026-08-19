package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class deposit {
	 public static boolean depositMoney(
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

	            // Start database transaction
	            con.setAutoCommit(false);
	            String updateSql =
	                    "UPDATE accounts "
	                    + "SET balance = balance + ? "
	                    + "WHERE account_id = ?";

	            PreparedStatement updatePs =
	                    con.prepareStatement(updateSql);

	            updatePs.setDouble(1, amount);
	            updatePs.setInt(2, accountId);

	            int rows = updatePs.executeUpdate();

	            if (rows == 0) {
	                con.rollback();
	                System.out.println("Account not found.");
	                return false;
	            }
	            String transactionSql =
	                    "INSERT INTO transactions "
	                    + "(account_id, transaction_type, amount, description) "
	                    + "VALUES (?, ?, ?, ?)";

	            PreparedStatement transactionPs =
	                    con.prepareStatement(transactionSql);

	            transactionPs.setInt(1, accountId);
	            transactionPs.setString(2, "DEPOSIT");
	            transactionPs.setDouble(3, amount);
	            transactionPs.setString(4, description);

	            transactionPs.executeUpdate();
	            con.commit();

	            System.out.println("Deposit successful!");
	            System.out.println("Amount deposited: " + amount);

	            con.close();

	            return true;

	        } catch (Exception e) {

	            try {
	                if (con != null) {
	                    con.rollback();
	                }
	            } catch (Exception rollbackException) {
	                rollbackException.printStackTrace();
	            }

	            System.out.println("Deposit failed!");
	            e.printStackTrace();

	            return false;
	        }
	    }
	}
