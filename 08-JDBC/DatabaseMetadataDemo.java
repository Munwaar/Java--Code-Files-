import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseMetadataDemo {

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

            DatabaseMetaData metadata = con.getMetaData();

            System.out.println("Database Information");
            System.out.println("--------------------");

            System.out.println(
                "Database Name: " + metadata.getDatabaseProductName()
            );

            System.out.println(
                "Database Version: " + metadata.getDatabaseProductVersion()
            );

            System.out.println(
                "Driver Name: " + metadata.getDriverName()
            );

            System.out.println(
                "Driver Version: " + metadata.getDriverVersion()
            );

            System.out.println("\nAvailable Tables:");

            try (ResultSet tables =
                    metadata.getTables(null, null, "%", new String[]{"TABLE"})) {

                while (tables.next()) {
                    System.out.println(tables.getString("TABLE_NAME"));
                }
            }

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}
