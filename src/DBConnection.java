import java.sql.Connection;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection {
    // Read connection info from environment variables with sensible defaults.
    private static final String URL = System.getenv().getOrDefault("DB_URL",
            "jdbc:mysql://localhost:3306/employmentdb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("DB_PASS", "yourpassword"); // change via env var
    private static final Logger LOGGER = Logger.getLogger(DBConnection.class.getName());

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (java.sql.SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to get DB connection. URL={0} user={1}", new Object[]{URL, USER});
            LOGGER.log(Level.SEVERE, "Exception while obtaining DB connection", e);
            return null;
        }
    }
}
