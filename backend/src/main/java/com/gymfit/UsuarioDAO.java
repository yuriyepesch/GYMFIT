package com.gymfit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // INSERTAR USUARIO
    public boolean insertarUsuario(Usuario usuario) {

        String sql = """
            INSERT INTO usuarios
            (nombre, correo, contraseña, id_plan)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, usuario.getNombre());
            statement.setString(2, usuario.getCorreo());
            statement.setString(3, usuario.getContrasena());
            statement.setInt(4, usuario.getIdPlan());

            int filasAfectadas = statement.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println("Error al insertar usuario:");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // CONSULTAR TODOS LOS USUARIOS
    public List<Usuario> listarUsuarios() {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = """
            SELECT id_usuario, nombre, correo, contraseña, id_plan
            FROM usuarios
            ORDER BY id_usuario
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultado = statement.executeQuery()) {

            while (resultado.next()) {

                Usuario usuario = new Usuario(
                    resultado.getInt("id_usuario"),
                    resultado.getString("nombre"),
                    resultado.getString("correo"),
                    resultado.getString("contraseña"),
                    resultado.getInt("id_plan")
                );

                usuarios.add(usuario);
            }

        } catch (SQLException e) {

            System.out.println("Error al consultar usuarios:");
            System.out.println(e.getMessage());
        }

        return usuarios;
    }

    // ACTUALIZAR USUARIO
    public boolean actualizarUsuario(Usuario usuario) {

        String sql = """
            UPDATE usuarios
            SET nombre = ?,
                correo = ?,
                contraseña = ?,
                id_plan = ?
            WHERE id_usuario = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, usuario.getNombre());
            statement.setString(2, usuario.getCorreo());
            statement.setString(3, usuario.getContrasena());
            statement.setInt(4, usuario.getIdPlan());
            statement.setInt(5, usuario.getIdUsuario());

            int filasAfectadas = statement.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println("Error al actualizar usuario:");
            System.out.println(e.getMessage());

            return false;
        }
    }

    // ELIMINAR USUARIO
    public boolean eliminarUsuario(int idUsuario) {

        String sql = """
            DELETE FROM usuarios
            WHERE id_usuario = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idUsuario);

            int filasAfectadas = statement.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            System.out.println("Error al eliminar usuario:");
            System.out.println(e.getMessage());

            return false;
        }
    }
 // BUSCAR USUARIO PARA INICIO DE SESIÓN
    public Usuario buscarPorCredenciales(String correo, String contrasena) {

        String sql = """
            SELECT id_usuario, nombre, correo, contraseña, id_plan
            FROM usuarios
            WHERE correo = ? AND contraseña = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, correo);
            statement.setString(2, contrasena);

            try (ResultSet resultado = statement.executeQuery()) {

                if (resultado.next()) {

                    return new Usuario(
                        resultado.getInt("id_usuario"),
                        resultado.getString("nombre"),
                        resultado.getString("correo"),
                        resultado.getString("contraseña"),
                        resultado.getInt("id_plan")
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al buscar usuario:");
            System.out.println(e.getMessage());
        }

        return null;
    }
public Usuario buscarPorCorreo(String correo) {

    String sql = """
        SELECT id_usuario, nombre, correo, contraseña, id_plan
        FROM usuarios
        WHERE correo = ?
    """;

    try (
        Connection conexion = ConexionBD.conectar();
        PreparedStatement statement = conexion.prepareStatement(sql)
    ) {

        statement.setString(1, correo);

        try (ResultSet resultado = statement.executeQuery()) {

            if (resultado.next()) {

                return new Usuario(
                    resultado.getInt("id_usuario"),
                    resultado.getString("nombre"),
                    resultado.getString("correo"),
                    resultado.getString("contraseña"),
                    resultado.getInt("id_plan")
                );
            }
        }

    } catch (SQLException e) {

        System.out.println("Error al buscar usuario por correo:");
        System.out.println(e.getMessage());
    }

    return null;
}
}