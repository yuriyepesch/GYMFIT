package com.gymfit;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CrearClases {

    public static void main(String[] args) {

        String sql = """
            INSERT INTO clases (nombre, horario, cupos, id_entrenador)
            VALUES (?, ?, ?, NULL)
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            String[][] clases = {
                {"CrossFit", "08:00 AM", "20"},
                {"Spinning", "10:00 AM", "20"},
                {"Yoga", "06:00 PM", "20"}
            };

            for (String[] clase : clases) {

                statement.setString(1, clase[0]);
                statement.setString(2, clase[1]);
                statement.setInt(3, Integer.parseInt(clase[2]));

                statement.executeUpdate();

                System.out.println(
                    "Clase creada: " + clase[0]
                );
            }

            System.out.println("Clases creadas correctamente.");

        } catch (Exception e) {

            System.out.println("Error al crear clases:");
            System.out.println(e.getMessage());
        }
    }
}