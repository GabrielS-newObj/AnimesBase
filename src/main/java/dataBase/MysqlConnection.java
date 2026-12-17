package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class MysqlConnection {

    private static final String URL = "jdbc:mysql://localHost:3306/animesDB";
    private static final String USER = "<<user>>";
    private static final String PASSWORD = "<<password>>";

    private MysqlConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new SQLException("Connection with DataBase failed", e);
        }
    }
}
