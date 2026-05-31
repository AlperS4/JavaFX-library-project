package bg.tu_varna.sit.f24621727.task1.zad1.DB;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initDatabase() {
        String sql = """
                CREATE TABLE IF NOT EXISTS books (
                    id IDENTITY PRIMARY KEY,
                    title VARCHAR(255) NOT NULL,
                    author VARCHAR(255),
                    genre VARCHAR(50),
                    cover VARCHAR(50),
                    available BOOLEAN,
                    description TEXT
                )
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}