import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCCrudOperations {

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

            // CREATE
            String insert = "INSERT INTO students (name, age) VALUES (?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insert)) {
                ps.setString(1, "Munwaar");
                ps.setInt(2, 18);
                ps.executeUpdate();
                System.out.println("Student inserted!");
            }

            // READ
            String select = "SELECT * FROM students";

            try (PreparedStatement ps = con.prepareStatement(select);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    System.out.println(
                        rs.getInt("id") + " - " +
                        rs.getString("name") + " - " +
                        rs.getInt("age")
                    );
                }
            }

            // UPDATE
            String update =
                "UPDATE students SET age = ? WHERE name = ?";

            try (PreparedStatement ps = con.prepareStatement(update)) {
                ps.setInt(1, 19);
                ps.setString(2, "Munwaar");
                ps.executeUpdate();
                System.out.println("Student updated!");
            }

            // DELETE
            String delete = "DELETE FROM students WHERE name = ?";

            try (PreparedStatement ps = con.prepareStatement(delete)) {
                ps.setString(1, "Munwaar");
                ps.executeUpdate();
                System.out.println("Student deleted!");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
