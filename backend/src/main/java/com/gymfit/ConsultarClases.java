package com.gymfit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultarClases {

    public static void main(String[] args) {

        String sql = "SELECT id_clase, nombre, horario, cupos FROM clases ORDER BY id_clase";

        try (
            Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql);
            ResultSet resultado = statement.executeQuery()
        ) {

            System.out.println("=== CLASES GYMFIT ===");

            while (resultado.next()) {

                System.out.println(
                    "ID: " +
                    resultado.getInt("id_clase") +
                    " | Nombre: " +
                    resultado.getString("nombre") +
                    " | Horario: " +
                    resultado.getString("horario") +
                    " | Cupos: " +
                    resultado.getInt("cupos")
                );
            }

            System.out.println("====================");
            System.out.println("Consulta de clases realizada correctamente.");

        } catch (Exception e) {

            System.out.println("Error al consultar clases:");
            System.out.println(e.getMessage());
        }
    }
}