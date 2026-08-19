package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class delete_account {
	public static boolean deleteAccount(int accountId) {

        Connection con = null;

        try {

            con = dbconnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed.");
                return false;
            }

            con.setAutoCommit(false);

            // 1. Check whether account exists
            String checkSql =
                    "SELECT balance, account_number "
                    + "FROM accounts "
                    + "WHERE account_id = ? "
                    + "FOR UPDATE";
            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setInt(1, accountId);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {

                System.out.println("Account not found.");

                con.rollback();
                con.close();

                return false;
            }

            double balance =
                    rs.getDouble("balance");

            String accountNumber =
                    rs.getString("account_number");
            if (balance > 0) {

                System.out.println(
                        "Cannot delete account."
                );

                System.out.println(
                        "Current balance: " + balance
                );

                System.out.println(
                        "Please withdraw or transfer the remaining money first."
                );

                con.rollback();
                con.close();

                return false;
            }
            String transactionSql =
                    "DELETE FROM transactions "
                    + "WHERE account_id = ?";

            PreparedStatement transactionPs =
                    con.prepareStatement(transactionSql);

            transactionPs.setInt(1, accountId);

            transactionPs.executeUpdate();
            String deleteSql =
                    "DELETE FROM accounts "
                    + "WHERE account_id = ?";

            PreparedStatement deletePs =
                    con.prepareStatement(deleteSql);

            deletePs.setInt(1, accountId);

            int rows =
                    deletePs.executeUpdate();

            if (rows > 0) {

                con.commit();

                System.out.println(
                        "Account deleted successfully!"
                );

                System.out.println(
                        "Account Number: "
                        + accountNumber
                );

                con.close();

                return true;
            }
            con.rollback();
            con.close();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception rollbackError) {
                rollbackError.printStackTrace();
            }

            System.out.println("Account deletion failed!");
            e.printStackTrace();
        }

        return false;
    }

}
