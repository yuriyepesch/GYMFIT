package com.gymfit;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                System.out.println("No se pudo establecer la conexión.");
                return;
            }

            try (Statement statement = conexion.createStatement()) {

                // Tabla usuarios
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS usuarios (
                        id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        correo VARCHAR(150) NOT NULL UNIQUE,
                        contraseña VARCHAR(255) NOT NULL,
                        id_plan INT
                    )
                """);

                // Tabla planes
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS planes (
                        id_plan INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(50) NOT NULL,
                        precio DECIMAL(10,2) NOT NULL,
                        descripcion VARCHAR(255)
                    )
                """);

                // Tabla entrenadores
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS entrenadores (
                        id_entrenador INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        especialidad VARCHAR(100),
                        correo VARCHAR(150)
                    )
                """);

                // Tabla clases
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS clases (
                        id_clase INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        horario VARCHAR(50),
                        cupos INT,
                        id_entrenador INT,
                        FOREIGN KEY (id_entrenador)
                            REFERENCES entrenadores(id_entrenador)
                    )
                """);

                // Tabla reservas
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS reservas (
                        id_reserva INT AUTO_INCREMENT PRIMARY KEY,
                        id_usuario INT NOT NULL,
                        id_clase INT NOT NULL,
                        fecha_reserva DATE NOT NULL,
                        FOREIGN KEY (id_usuario)
                            REFERENCES usuarios(id_usuario),
                        FOREIGN KEY (id_clase)
                            REFERENCES clases(id_clase)
                    )
                """);

                // Tabla contactos
                statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS contactos (
                        id_contacto INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        correo VARCHAR(150) NOT NULL,
                        mensaje TEXT NOT NULL
                    )
                """);

                // Insertar planes si no existen
                statement.executeUpdate("""
                    INSERT INTO planes (nombre, precio, descripcion)
                    SELECT 'Básico', 59900.00, 'Plan básico de GYMFIT'
                    WHERE NOT EXISTS (
                        SELECT 1 FROM planes WHERE nombre = 'Básico'
                    )
                """);

                statement.executeUpdate("""
                    INSERT INTO planes (nombre, precio, descripcion)
                    SELECT 'Premium', 89900.00, 'Plan premium de GYMFIT'
                    WHERE NOT EXISTS (
                        SELECT 1 FROM planes WHERE nombre = 'Premium'
                    )
                """);

                statement.executeUpdate("""
                    INSERT INTO planes (nombre, precio, descripcion)
                    SELECT 'VIP', 129900.00, 'Plan VIP de GYMFIT'
                    WHERE NOT EXISTS (
                        SELECT 1 FROM planes WHERE nombre = 'VIP'
                    )
                """);

                System.out.println("Planes iniciales verificados correctamente.");

                // Insertar entrenadores si no existen
                statement.executeUpdate("""
                    INSERT INTO entrenadores (nombre, especialidad, correo)
                    SELECT 'Carlos Martínez', 'CrossFit', 'carlos@gymfit.com'
                    WHERE NOT EXISTS (
                        SELECT 1 FROM entrenadores
                        WHERE correo = 'carlos@gymfit.com'
                    )
                """);

                statement.executeUpdate("""
                    INSERT INTO entrenadores (nombre, especialidad, correo)
                    SELECT 'Laura Gómez', 'Spinning', 'laura@gymfit.com'
                    WHERE NOT EXISTS (
                        SELECT 1 FROM entrenadores
                        WHERE correo = 'laura@gymfit.com'
                    )
                """);

                statement.executeUpdate("""
                    INSERT INTO entrenadores (nombre, especialidad, correo)
                    SELECT 'Andrés Pérez', 'Yoga', 'andres@gymfit.com'
                    WHERE NOT EXISTS (
                        SELECT 1 FROM entrenadores
                        WHERE correo = 'andres@gymfit.com'
                    )
                """);

                // Relacionar entrenadores con sus clases
                statement.executeUpdate("""
                    UPDATE clases c
                    JOIN entrenadores e
                      ON e.especialidad = c.nombre
                    SET c.id_entrenador = e.id_entrenador
                    WHERE c.id_entrenador IS NULL
                """);

                System.out.println(
                    "Entrenadores verificados y clases relacionadas correctamente."
                );

                System.out.println("Tablas de GYMFIT creadas correctamente.");
            }

        } catch (Exception e) {
            System.out.println("Error al inicializar GYMFIT.");
            e.printStackTrace();
        }
    }
}