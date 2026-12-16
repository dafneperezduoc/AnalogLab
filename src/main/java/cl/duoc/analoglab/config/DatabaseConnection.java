package cl.duoc.analoglab.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Esta clase abre la conexión con MySQL.
// Los datos también se pueden cambiar desde las variables del sistema.
public final class DatabaseConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/laboratorio_analogico"
                    + "?useSSL=false&serverTimezone=UTC"
                    + "&allowPublicKeyRetrieval=true";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private DatabaseConnection() {
        // No es necesario crear objetos de esta clase.
    }

    // Abre una conexión nueva con la base de datos.
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                getEnvironmentValue("ANALOGLAB_DB_URL", DEFAULT_URL),
                getEnvironmentValue("ANALOGLAB_DB_USER", DEFAULT_USER),
                getEnvironmentValue("ANALOGLAB_DB_PASSWORD", DEFAULT_PASSWORD)
        );
    }

    private static String getEnvironmentValue(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
