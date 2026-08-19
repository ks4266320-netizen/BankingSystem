package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class transfer {
	 public static boolean transferMoney(
	            int senderAccountId,
	            String receiverAccountNumber,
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

	            // Start database transaction
	            con.setAutoCommit(false);
	            String senderSql =
	                    "SELECT balance, account_number "
	                    + "FROM accounts "
	                    + "WHERE account_id = ? "
	                    + "FOR UPDATE";

	            PreparedStatement senderPs =
	                    con.prepareStatement(senderSql);

	            senderPs.setInt(1, senderAccountId);

	            ResultSet senderRs =
	                    senderPs.executeQuery();

	            if (!senderRs.next()) {

	                System.out.println("Sender account not found.");

	                con.rollback();
	                con.close();

	                return false;
	            }

	            double senderBalance =
	                    senderRs.getDouble("balance");

	            String senderAccountNumber =
	                    senderRs.getString("account_number");
	            String receiverSql =
	                    "SELECT account_id, balance "
	                    + "FROM accounts "
	                    + "WHERE account_number = ? "
	                    + "FOR UPDATE";

	            PreparedStatement receiverPs =
	                    con.prepareStatement(receiverSql);

	            receiverPs.setString(1, receiverAccountNumber);

	            ResultSet receiverRs =
	                    receiverPs.executeQuery();

	            if (!receiverRs.next()) {

	                System.out.println("Receiver account not found.");

	                con.rollback();
	                con.close();

	                return false;
	            }
	            int receiverAccountId =
	                    receiverRs.getInt("account_id");

	            double receiverBalance =
	                    receiverRs.getDouble("balance");

	            if (senderAccountId == receiverAccountId) {

	                System.out.println(
	                        "You cannot transfer money to the same account."
	                );

	                con.rollback();
	                con.close();

	                return false;
	            }
	            if (senderBalance < amount) {

	                System.out.println("Insufficient balance.");

	                con.rollback();
	                con.close();

	                return false;
	            }
	            String deductSql =
	                    "UPDATE accounts "
	                    + "SET balance = balance - ? "
	                    + "WHERE account_id = ?";

	            PreparedStatement deductPs =
	                    con.prepareStatement(deductSql);

	            deductPs.setDouble(1, amount);
	            deductPs.setInt(2, senderAccountId);

	            deductPs.executeUpdate();
	            String addSql =
	                    "UPDATE accounts "
	                    + "SET balance = balance + ? "
	                    + "WHERE account_id = ?";

	            PreparedStatement addPs =
	                    con.prepareStatement(addSql);

	            addPs.setDouble(1, amount);
	            addPs.setInt(2, receiverAccountId);

	            addPs.executeUpdate();
	            String senderTransactionSql =
	                    "INSERT INTO transactions "
	                    + "(account_id, transaction_type, amount, description) "
	                    + "VALUES (?, ?, ?, ?)";

	            PreparedStatement senderTransactionPs =
	                    con.prepareStatement(senderTransactionSql);

	            senderTransactionPs.setInt(1, senderAccountId);
	            senderTransactionPs.setString(2, "TRANSFER_OUT");
	            senderTransactionPs.setDouble(3, amount);

	            senderTransactionPs.setString(
	                    4,
	                    "Transfer to account "
	                    + receiverAccountNumber
	                    + " - "
	                    + description
	            );

	            senderTransactionPs.executeUpdate();
	            PreparedStatement receiverTransactionPs =
	                    con.prepareStatement(senderTransactionSql);

	            receiverTransactionPs.setInt(1, receiverAccountId);
	            receiverTransactionPs.setString(2, "TRANSFER_IN");
	            receiverTransactionPs.setDouble(3, amount);

	            receiverTransactionPs.setString(
	                    4,
	                    "Transfer from account "
	                    + senderAccountNumber
	                    + " - "
	                    + description
	            );

	            receiverTransactionPs.executeUpdate();
	            con.commit();

	            System.out.println("--------------------------------");
	            System.out.println("Transfer successful!");
	            System.out.println("From Account : "
	                    + senderAccountNumber);
	            System.out.println("To Account   : "
	                    + receiverAccountNumber);
	            System.out.println("Amount       : "
	                    + amount);
	            System.out.println("New Balance  : "
	                    + (senderBalance - amount));
	            System.out.println("--------------------------------");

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

	            System.out.println("Transfer failed!");
	            e.printStackTrace();

	            return false;
	        }
	    }
}
