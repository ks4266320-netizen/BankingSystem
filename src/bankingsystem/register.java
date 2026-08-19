package bankingsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.security.MessageDigest;
public class register {
	public static void registeruser(String username,String password) {
		try {
			MessageDigest md=MessageDigest.getInstance("SHA-256");
			byte[] hash=md.digest(password.getBytes());
			StringBuilder hex =new StringBuilder();
			for(Byte b:hash) {
				hex.append(String.format("%02x",b));
			}
			String passwordHash=hex.toString();
			Connection con=dbconnection.getConnection();
			String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("User registered successfully!");
            }

            con.close();

        } catch (Exception e) {

            System.out.println("Registration failed!");
            System.out.println(e);
        }
		}
	}

