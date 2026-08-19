package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class viewaccounts {
	public static void viewaccounts() {
try {
	Connection con=dbconnection.getConnection();
	String sql="select account_id,user_id,account_number,balance,created_at from accounts";
	PreparedStatement ps = con.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    System.out.println("---------------------------------------------");
    System.out.println("              ALL ACCOUNTS");
    System.out.println("---------------------------------------------");
    while (rs.next()) {

        int accountId =
                rs.getInt("account_id");

        int userId =
                rs.getInt("user_id");

        String accountNumber =
                rs.getString("account_number");

        double balance =
                rs.getDouble("balance");

        String createdAt =
                rs.getString("created_at");

        System.out.println(
                "Account ID     : " + accountId
        );

        System.out.println(
                "User ID        : " + userId
        );

        System.out.println(
                "Account Number : " + accountNumber
        );

        System.out.println(
                "Balance        : " + balance
        );
        System.out.println(
                "Created At     : " + createdAt
        );

        System.out.println("---------------------------------------------");
    }

    con.close();

} catch (Exception e) {

    System.out.println("Failed to view accounts!");
    e.printStackTrace();
}
}
}

