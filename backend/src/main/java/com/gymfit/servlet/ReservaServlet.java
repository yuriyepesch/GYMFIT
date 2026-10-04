package com.gymfit.servlet;

import com.gymfit.ConexionBD;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/reservas")
public class ReservaServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/reserva.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String idUsuario = request.getParameter("idUsuario");
        String idClase = request.getParameter("idClase");

        String sql = """
            INSERT INTO reservas
            (id_usuario, id_clase, fecha_reserva)
            VALUES (?, ?, CURRENT_DATE)
            """;

        try (
            Connection conexion = ConexionBD.conectar();
            PreparedStatement statement =
                    conexion.prepareStatement(sql)
        ) {

            statement.setInt(1, Integer.parseInt(idUsuario));
            statement.setInt(2, Integer.parseInt(idClase));

            int filas = statement.executeUpdate();

            response.setContentType("text/html;charset=UTF-8");

            if (filas > 0) {
                response.getWriter().println("""
                    <html>
                        <head>
                            <title>GYMFIT - Reserva</title>
                        </head>
                        <body>
                            <h1>GYMFIT</h1>
                            <h2>Reserva registrada correctamente</h2>
                            <p>La reserva fue guardada en la base de datos.</p>
                        </body>
                    </html>
                    """);
            }

        } catch (Exception e) {

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println("""
                <html>
                    <head>
                        <title>GYMFIT - Error</title>
                    </head>
                    <body>
                        <h1>Error al registrar la reserva</h1>
                    </body>
                </html>
                """);

            e.printStackTrace();
        }
    }
}