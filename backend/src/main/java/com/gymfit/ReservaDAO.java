package com.gymfit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ReservaDAO {

    public boolean insertarReserva(Reserva reserva) {

        String sql = """
            INSERT INTO reservas
            (id_usuario, id_clase, fecha_reserva)
            VALUES (?, ?, ?)
        """;

        try (
            Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql)
        ) {

            statement.setInt(1, reserva.getIdUsuario());
            statement.setInt(2, reserva.getIdClase());
            statement.setDate(
                3,
                java.sql.Date.valueOf(reserva.getFechaReserva())
            );

            int filasAfectadas = statement.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println("Error al insertar reserva:");
            System.out.println(e.getMessage());

            return false;
        }
    }
}