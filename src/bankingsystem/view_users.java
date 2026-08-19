package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class view_users {
	 public static void viewUsers() {

	        try {

	            Connection con = dbconnection.getConnection();

	            String sql =
	                    "SELECT id, username, failed_attempts, locked, created_at "
	                    + "FROM users";

	            PreparedStatement ps =
	                    con.prepareStatement(sql);

	            ResultSet rs = ps.executeQuery();

	            System.out.println("---------------------------------------------");
	            System.out.println("                ALL USERS");
	            System.out.println("---------------------------------------------");
	            while (rs.next()) {

	                int id =
	                        rs.getInt("id");

	                String username =
	                        rs.getString("username");

	                int failedAttempts =
	                        rs.getInt("failed_attempts");

	                boolean locked =
	                        rs.getBoolean("locked");

	                String createdAt =
	                        rs.getString("created_at");

	                System.out.println(
	                        "User ID        : " + id
	                );

	                System.out.println(
	                        "Username       : " + username
	                );

	                System.out.println(
	                        "Failed Attempts: " + failedAttempts
	                );

	                System.out.println(
	                        "Locked         : " + locked
	                );

	                System.out.println(
	                        "Created At     : " + createdAt);
	                System.out.println("---------------------------------------------");
	            }

	            con.close();

	        } catch (Exception e) {

	            System.out.println("Failed to view users!");
	            e.printStackTrace();
	        }
	    }
}
