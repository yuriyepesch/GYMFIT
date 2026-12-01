package com.gymfit;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UsuarioDAO {

    private final PasswordEncoder encoder =
            new BCryptPasswordEncoder();

    private boolean esHashBCrypt(String valor) {
        return valor != null &&
            (valor.startsWith("$2a$") ||
             valor.startsWith("$2b$") ||
             valor.startsWith("$2y$"));
    }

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
            statement.setString(3,
                encoder.encode(usuario.getContrasena()));
            statement.setInt(4, usuario.getIdPlan());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
            return false;
        }
    }

    public Usuario buscarPorCorreo(String correo) {

        String sql = """
            SELECT id_usuario, nombre, correo, contraseña, id_plan
            FROM usuarios
            WHERE correo = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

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
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }

        return null;
    }

    public Usuario buscarPorCredenciales(
            String correo, String contrasena) {

        Usuario usuario = buscarPorCorreo(correo);

        if (usuario == null || contrasena == null) {
            return null;
        }

        String almacenada = usuario.getContrasena();
        boolean coincide;

        if (esHashBCrypt(almacenada)) {
            coincide = encoder.matches(contrasena, almacenada);
        } else {
            // Compatibilidad temporal con cuentas antiguas.
            coincide = contrasena.equals(almacenada);

            // Convertir la contraseña antigua a BCrypt al iniciar sesión.
            if (coincide) {
                actualizarContrasenaHash(
                    usuario.getIdUsuario(),
                    encoder.encode(contrasena)
                );
            }
        }

        return coincide ? usuario : null;
    }

    private void actualizarContrasenaHash(
            int idUsuario, String hash) {

        String sql = """
            UPDATE usuarios
            SET contraseña = ?
            WHERE id_usuario = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setString(1, hash);
            statement.setInt(2, idUsuario);
            statement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al proteger contraseña: " + e.getMessage());
        }
    }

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
                usuarios.add(new Usuario(
                    resultado.getInt("id_usuario"),
                    resultado.getString("nombre"),
                    resultado.getString("correo"),
                    resultado.getString("contraseña"),
                    resultado.getInt("id_plan")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios: " + e.getMessage());
        }

        return usuarios;
    }

    public boolean actualizarUsuario(Usuario usuario) {

        String sql = """
            UPDATE usuarios
            SET nombre = ?, correo = ?, contraseña = ?, id_plan = ?
            WHERE id_usuario = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            String contrasena = usuario.getContrasena();

            statement.setString(1, usuario.getNombre());
            statement.setString(2, usuario.getCorreo());
            statement.setString(3,
                esHashBCrypt(contrasena)
                    ? contrasena
                    : encoder.encode(contrasena));
            statement.setInt(4, usuario.getIdPlan());
            statement.setInt(5, usuario.getIdUsuario());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarUsuario(int idUsuario) {

        String sql = """
            DELETE FROM usuarios WHERE id_usuario = ?
        """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement statement = conexion.prepareStatement(sql)) {

            statement.setInt(1, idUsuario);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
}
