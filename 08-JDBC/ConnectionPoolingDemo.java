import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionPoolingDemo {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);

        config.setMaximumPoolSize(5);
        config.setMinimumIdle(2);

        try (HikariDataSource dataSource =
                new HikariDataSource(config)) {

            // Get a connection from the pool
            try (Connection con = dataSource.getConnection()) {

                System.out.println("Database connected!");
                System.out.println("Connection obtained from pool.");

            }

            System.out.println("Connection returned to pool.");

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}
