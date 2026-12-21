import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdatableResultSetDemo {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        String sql = "SELECT id, name, age FROM students ORDER BY id";

        try (Connection con =
                DriverManager.getConnection(url, username, password);

             PreparedStatement ps = con.prepareStatement(
                 sql,
                 ResultSet.TYPE_SCROLL_SENSITIVE,
                 ResultSet.CONCUR_UPDATABLE
             );

             ResultSet rs = ps.executeQuery()) {

            if (rs.first()) {

                // Update the first student's age
                rs.updateInt("age", 25);
                rs.updateRow();

                System.out.println("Student updated successfully!");

                System.out.println(
                    rs.getString("name") + " - " +
                    rs.getInt("age")
                );

            } else {
                System.out.println("No student records found.");
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}
