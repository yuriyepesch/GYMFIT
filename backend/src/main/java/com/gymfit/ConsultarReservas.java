package com.gymfit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultarReservas {

    public static void main(String[] args) {

        String sql = "SELECT * FROM reservas";

        try (
            Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql);
            ResultSet resultado = statement.executeQuery()
        ) {

            System.out.println("=== RESERVAS GYMFIT ===");

            while (resultado.next()) {

                System.out.println(
                    "ID reserva: " +
                    resultado.getInt("id_reserva") +
                    " | Usuario: " +
                    resultado.getInt("id_usuario") +
                    " | Clase: " +
                    resultado.getInt("id_clase")
                );
            }

            System.out.println("=======================");
            System.out.println("Consulta de reservas realizada correctamente.");

        } catch (Exception e) {

            System.out.println("Error al consultar reservas:");
            System.out.println(e.getMessage());
        }
    }
}