package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class delete_user {
	public static boolean deleteUser(int userId) {

        Connection con = null;

        try {

            con = dbconnection.getConnection();

            if (con == null) {
                System.out.println("Database connection failed!");
                return false;
            }

            con.setAutoCommit(false);

            // Check whether user exists
            String checkUser =
                    "SELECT username FROM users WHERE id = ?";

            PreparedStatement userPs =
                    con.prepareStatement(checkUser);

            userPs.setInt(1, userId);

            ResultSet userRs =
                    userPs.executeQuery();
            if (!userRs.next()) {

                System.out.println("User not found.");

                con.rollback();
                con.close();

                return false;
            }

            String username =
                    userRs.getString("username");

            // Check whether user has accounts
            String checkAccount =
                    "SELECT COUNT(*) FROM accounts WHERE user_id = ?";

            PreparedStatement accountPs =
                    con.prepareStatement(checkAccount);

            accountPs.setInt(1, userId);

            ResultSet accountRs =
                    accountPs.executeQuery();

            accountRs.next();

            int accountCount =
                    accountRs.getInt(1);
            if (accountCount > 0) {

                System.out.println(
                        "Cannot delete user: "
                        + username
                );

                System.out.println(
                        "This user still has "
                        + accountCount
                        + " account(s)."
                );

                System.out.println(
                        "Delete or close the accounts first."
                );

                con.rollback();
                con.close();

                return false;
            }
            String deleteSql =
                    "DELETE FROM users WHERE id = ?";

            PreparedStatement deletePs =
                    con.prepareStatement(deleteSql);

            deletePs.setInt(1, userId);

            deletePs.executeUpdate();

            con.commit();

            System.out.println(
                    "User deleted successfully!"
            );

            System.out.println(
                    "Username: " + username
            );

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

            System.out.println("User deletion failed!");
            e.printStackTrace();

            return false;
        }
    }
}
