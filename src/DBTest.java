import java.sql.Connection;

public class DBTest {
    public static void main(String[] args) {
        System.out.println("Testing DB connection using DBConnection.getConnection()...");
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("SUCCESS: Connected to the database.");
            } else {
                System.out.println("FAIL: Connection was null or closed.");
            }
        } catch (Exception e) {
            System.out.println("ERROR: Exception while connecting to DB: " + e.getMessage());
        }
    }
}

