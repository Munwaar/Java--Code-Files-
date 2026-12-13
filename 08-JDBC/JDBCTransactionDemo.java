import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCTransactionDemo {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        try (Connection con =
                DriverManager.getConnection(url, username, password)) {

            con.setAutoCommit(false);

            try {
                String sql =
                    "INSERT INTO students (name, age) VALUES (?, ?)";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, "Arun");
                    ps.setInt(2, 20);
                    ps.executeUpdate();

                    ps.setString(1, "Rahul");
                    ps.setInt(2, 21);
                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("Transaction committed!");
                System.out.println("Both students inserted successfully.");

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Transaction failed!");
                System.out.println("Changes rolled back.");
                System.out.println(e.getMessage());
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
                               }
