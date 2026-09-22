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

    private static String URL;
    private static String USUARIO;
    private static String CONTRASENA;

    static {
        cargarVariables();
    }

    private static void cargarVariables() {

        Properties propiedades = new Properties();

        try {
            Path archivoEnv = Path.of(".env");

            if (!Files.exists(archivoEnv)) {
                System.out.println("No se encontró el archivo .env");
                return;
            }

            try (InputStream input = Files.newInputStream(archivoEnv)) {
                propiedades.load(input);
            }

            URL = propiedades.getProperty("GYMFIT_DB_URL");
            USUARIO = propiedades.getProperty("GYMFIT_DB_USER");
            CONTRASENA = propiedades.getProperty("GYMFIT_DB_PASSWORD");

            System.out.println("Variables de conexión cargadas.");

        } catch (IOException e) {
            System.out.println("Error al leer el archivo .env");
            e.printStackTrace();
        }
    }

    public static Connection conectar() {

        try {

            if (URL == null || USUARIO == null || CONTRASENA == null) {
                System.out.println("Faltan variables de conexión en el archivo .env");
                return null;
            }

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
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
