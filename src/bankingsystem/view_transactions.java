package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class view_transactions {
	 public static void viewTransactions() {

	        try {

	            Connection con = dbconnection.getConnection();

	            String sql =
	                    "SELECT id, account_id, transaction_type, "
	                    + "amount, description, transaction_date "
	                    + "FROM transactions "
	                    + "ORDER BY transaction_date DESC";

	            PreparedStatement ps =
	                    con.prepareStatement(sql);

	            ResultSet rs = ps.executeQuery();

	            System.out.println("==================================================");
	            System.out.println("                 TRANSACTION HISTORY");
	            System.out.println("==================================================");
	            while (rs.next()) {

	                int id =
	                        rs.getInt("id");

	                int accountId =
	                        rs.getInt("account_id");

	                String type =
	                        rs.getString("transaction_type");

	                double amount =
	                        rs.getDouble("amount");

	                String description =
	                        rs.getString("description");

	                String date =
	                        rs.getString("transaction_date");

	                System.out.println(
	                        "Transaction ID : " + id
	                );

	                System.out.println(
	                        "Account ID     : " + accountId
	                );

	                System.out.println(
	                        "Type           : " + type
	                );
	                System.out.println(
	                        "Amount         : " + amount
	                );

	                System.out.println(
	                        "Description    : " + description
	                );

	                System.out.println(
	                        "Date           : " + date
	                );

	                System.out.println(
	                        "--------------------------------------------------"
	                );
	            }

	            con.close();

	        } catch (Exception e) {

	            System.out.println(
	                    "Failed to view transactions!"
	            );

	            e.printStackTrace();
	        }
	    }
}
