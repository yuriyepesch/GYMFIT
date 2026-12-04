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

        // Cargar .env si existe (entorno local)
        Path archivoEnv = Path.of(".env");

        if (Files.exists(archivoEnv)) {
            try (InputStream input = Files.newInputStream(archivoEnv)) {
                propiedades.load(input);
            } catch (IOException e) {
                System.err.println("Error al leer el archivo .env");
            }
        }

        // Las variables del sistema tienen prioridad sobre .env
        URL = obtenerVariable("GYMFIT_DB_URL", propiedades);
        USUARIO = obtenerVariable("GYMFIT_DB_USER", propiedades);
        CONTRASENA = obtenerVariable("GYMFIT_DB_PASSWORD", propiedades);

        if (URL != null && USUARIO != null && CONTRASENA != null) {
            System.out.println("Configuración de base de datos cargada.");
        } else {
            System.err.println("Faltan variables de configuración de la base de datos.");
        }
    }

    private static String obtenerVariable(String nombre, Properties propiedades) {

        String valor = System.getenv(nombre);

        if (valor == null || valor.isBlank()) {
            valor = propiedades.getProperty(nombre);
        }

        return (valor == null || valor.isBlank()) ? null : valor.trim();
    }

    public static Connection conectar() {

        if (URL == null || USUARIO == null || CONTRASENA == null) {
            System.err.println("No se puede conectar: faltan variables de configuración.");
            return null;
        }

        try {
            Connection conexion = DriverManager.getConnection(
                URL,
                USUARIO,
                CONTRASENA
            );

            System.out.println("Conexión a la base de datos exitosa.");
            return conexion;

        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos.");
            System.err.println(e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {

        Connection conexion = conectar();

        if (conexion != null) {
            System.out.println("¡GYMFIT está conectado a Aiven correctamente!");

            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión.");
            }
        }
    }
}
