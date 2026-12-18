import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class ResultSetMetadataDemo {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        String sql = "SELECT * FROM students";

        try (Connection con =
                DriverManager.getConnection(url, username, password);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData metadata = rs.getMetaData();

            int columnCount = metadata.getColumnCount();

            System.out.println("Total Columns: " + columnCount);

            // Display column information
            for (int i = 1; i <= columnCount; i++) {

                System.out.println(
                    "Column " + i + ": " +
                    metadata.getColumnName(i) +
                    " | Type: " +
                    metadata.getColumnTypeName(i)
                );
            }

            // Display database records
            System.out.println("\nStudent Records:");

            while (rs.next()) {

                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(
                        rs.getString(i) + " "
                    );
                }

                System.out.println();
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
          }
