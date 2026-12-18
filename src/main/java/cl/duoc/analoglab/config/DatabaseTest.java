package cl.duoc.analoglab.config;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection()) {

            System.out.println("¡Conexión exitosa con MySQL!");
            System.out.println("Base de datos: "
                    + connection.getCatalog());

        } catch (SQLException e) {

            System.out.println("Error al conectar con MySQL:");
            e.printStackTrace();
        }
    }
}
