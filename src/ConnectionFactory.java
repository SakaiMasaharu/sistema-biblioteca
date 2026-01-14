
package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static Connection connection;

    private static final String URL = "jdbc:postgresql://ep-snowy-hat-ac4h2lm0-pooler.sa-east-1.aws.neon.tech:5432/biblioteca?sslmode=require";

    private static final String USER = "neondb_owner";
    private static final String PASSWORD = "npg_loMtJXLOY03P";

    private ConnectionFactory() {
        // construtor privado (Singleton)
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
            return connection;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao obter conexão com o banco", e);
        }
    }
}