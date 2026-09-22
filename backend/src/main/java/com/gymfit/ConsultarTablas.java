package com.gymfit;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConsultarTablas {

    public static void main(String[] args) {

        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            System.out.println("No se pudo conectar a la base de datos.");
            return;
        }

        try {

            Statement statement = conexion.createStatement();

            ResultSet resultado = statement.executeQuery("SHOW TABLES");

            System.out.println("=== TABLAS DE GYMFIT ===");

            while (resultado.next()) {
                System.out.println(resultado.getString(1));
            }

            resultado.close();
            statement.close();
            conexion.close();

            System.out.println("========================");
            System.out.println("Consulta realizada correctamente.");

        } catch (Exception e) {

            System.out.println("Error al consultar las tablas.");
            e.printStackTrace();
        }
    }
}