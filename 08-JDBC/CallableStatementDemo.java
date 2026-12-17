import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CallableStatementDemo {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || username == null || password == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        String procedure = "{CALL GetStudents()}";

        try (Connection con =
                DriverManager.getConnection(url, username, password);
             CallableStatement cs = con.prepareCall(procedure)) {

            boolean hasResults = cs.execute();

            if (hasResults) {
                try (ResultSet rs = cs.getResultSet()) {

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("id") + " - " +
                            rs.getString("name") + " - " +
                            rs.getInt("age")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
