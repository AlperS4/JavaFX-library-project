package bg.tu_varna.sit.f24621727.task1.zad1.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:h2:./data/developerdb";
    private static final String USER = "javafx";
    private static final String PASSWORD = "fxjava";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}