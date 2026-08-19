package bankingsystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class dbconnection {

    public static Connection getConnection() {

        try {

            String url =
                    "jdbc:mysql://localhost:3306/banking_system";

            String username =
                    "root";

            String password =
                    System.getenv("BANKING_DB_PASSWORD");

            if (password == null || password.isEmpty()) {

                System.out.println(
                        "Database password is not configured."
                );

                return null;
            }

            Connection con =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            return con;

        } catch (Exception e) {

            System.out.println(
                    "Database connection failed"
            );

            e.printStackTrace();

            return null;
        }
    }
}