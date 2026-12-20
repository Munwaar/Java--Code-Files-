import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ScrollableResultSetDemo {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        String sql = "SELECT * FROM students ORDER BY id";

        try (Connection con =
                DriverManager.getConnection(url, username, password);

             PreparedStatement ps = con.prepareStatement(
                 sql,
                 ResultSet.TYPE_SCROLL_INSENSITIVE,
                 ResultSet.CONCUR_READ_ONLY
             );

             ResultSet rs = ps.executeQuery()) {

            // Move to first record
            if (rs.first()) {
                System.out.println("First Student: " +
                    rs.getString("name"));
            }

            // Move to last record
            if (rs.last()) {
                System.out.println("Last Student: " +
                    rs.getString("name"));
            }

            // Move to previous record
            if (rs.previous()) {
                System.out.println("Previous Student: " +
                    rs.getString("name"));
            }

            // Move to second record
            if (rs.absolute(2)) {
                System.out.println("Second Student: " +
                    rs.getString("name"));
            }

            // Display total records
            rs.last();
            System.out.println("Total Students: " + rs.getRow());

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}
