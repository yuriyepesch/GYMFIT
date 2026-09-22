package com.gymfit;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class ConexionBD {

    private static final String URL;
    private static final String USUARIO;
    private static final String CONTRASENA;

    static {
        Properties propiedades = new Properties();

        try (InputStream entrada = Files.newInputStream(Path.of(".env"))) {

            propiedades.load(entrada);

            URL = propiedades.getProperty("DB_URL");
            USUARIO = propiedades.getProperty("DB_USER");
            CONTRASENA = propiedades.getProperty("DB_PASSWORD");

        } catch (IOException e) {
            throw new RuntimeException("No se pudo leer el archivo .env", e);
        }
    }

    public static Connection conectar() {

        try {

            Connection conexion = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    CONTRASENA
            );

            System.out.println("Conexión a la base de datos exitosa.");

            return conexion;

        } catch (SQLException e) {

            System.out.println("Error al conectar con la base de datos.");
            System.out.println(e.getMessage());

            return null;
        }
    }

    public static void main(String[] args) {

        Connection conexion = conectar();

        if (conexion != null) {

            System.out.println(
                "¡GYMFIT está conectado a Aiven correctamente!"
            );

            try {

                conexion.close();

                System.out.println("Conexión cerrada correctamente.");

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }
}