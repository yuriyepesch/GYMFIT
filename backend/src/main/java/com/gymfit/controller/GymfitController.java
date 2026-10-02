package com.gymfit.controller;

import com.gymfit.Usuario;
import com.gymfit.UsuarioDAO;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.gymfit.Reserva;
import com.gymfit.ReservaDAO;
@CrossOrigin(origins = "https://solid-palm-tree-jr7rv97qggr7hvg-5500.app.github.dev")
@RestController
public class GymfitController {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();

    @GetMapping("/api")
    public String inicio() {
        return "GYMFIT Backend funcionando correctamente";
    }

    @GetMapping("/api/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    @PostMapping("/api/usuarios")
    public String crearUsuario(@RequestBody Usuario usuario) {

        boolean resultado = usuarioDAO.insertarUsuario(usuario);

        if (resultado) {
            return "Usuario creado correctamente";
        }

        return "No fue posible crear el usuario";
    }

    @PutMapping("/api/usuarios/{id}")
    public String actualizarUsuario(
            @PathVariable int id,
            @RequestBody Usuario usuario) {

        usuario.setIdUsuario(id);

        boolean resultado = usuarioDAO.actualizarUsuario(usuario);

        if (resultado) {
            return "Usuario actualizado correctamente";
        }

        return "No fue posible actualizar el usuario";
    }

    @DeleteMapping("/api/usuarios/{id}")
    public String eliminarUsuario(@PathVariable int id) {

        boolean resultado = usuarioDAO.eliminarUsuario(id);

        if (resultado) {
            return "Usuario eliminado correctamente";
        }

        return "No fue posible eliminar el usuario";
    }
  @PostMapping("/api/reservas")
public String crearReserva(@RequestBody Reserva reserva) {

    if (reserva.getIdUsuario() <= 0) {
        return "Usuario no válido";
    }

    if (reserva.getIdClase() <= 0) {
        return "Clase no válida";
    }

    if (reserva.getFechaReserva() == null) {
        reserva.setFechaReserva(java.time.LocalDate.now());
    }

    boolean resultado = reservaDAO.insertarReserva(reserva);

    if (resultado) {
        return "Reserva registrada correctamente";
    }

    return "No fue posible registrar la reserva";
}
    @PostMapping("/api/login")
    public String iniciarSesion(@RequestBody Usuario usuario) {

        Usuario usuarioEncontrado =
                usuarioDAO.buscarPorCredenciales(
                        usuario.getCorreo(),
                        usuario.getContrasena()
                );

        if (usuarioEncontrado != null) {
            return "Inicio de sesión correcto";
        }

        return "Correo o contraseña incorrectos";
    }
}
