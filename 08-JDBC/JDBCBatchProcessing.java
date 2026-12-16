import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCBatchProcessing {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        String sql = "INSERT INTO students (name, age) VALUES (?, ?)";

        try (Connection con =
                DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            con.setAutoCommit(false);

            ps.setString(1, "Arun");
            ps.setInt(2, 20);
            ps.addBatch();

            ps.setString(1, "Rahul");
            ps.setInt(2, 21);
            ps.addBatch();

            ps.setString(1, "Vikram");
            ps.setInt(2, 22);
            ps.addBatch();

            int[] results = ps.executeBatch();

            con.commit();

            System.out.println("Batch executed successfully!");
            System.out.println("Records processed: " + results.length);

        } catch (SQLException e) {

            System.out.println("Batch processing failed.");
            System.out.println(e.getMessage());
        }
    }
}
