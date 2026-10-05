package com.gymfit.controller;

import com.gymfit.Reserva;
import com.gymfit.ReservaDAO;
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

import java.time.LocalDate;
import java.util.List;

/**
 * Controlador principal del módulo web GYMFIT.
 *
 * Gestiona las solicitudes HTTP relacionadas con usuarios,
 * reservas e inicio de sesión.
 *
 * El controlador utiliza Spring Boot y expone servicios REST
 * para comunicarse con el frontend del proyecto.
 */
@CrossOrigin(origins = "https://solid-palm-tree-jr7rv97qggr7hvg-5500.app.github.dev")
@RestController
public class GymfitController {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();

    /**
     * Verifica que el backend de GYMFIT se encuentre funcionando.
     *
     * @return mensaje de confirmación del backend.
     */
    @GetMapping("/api")
    public String inicio() {
        return "GYMFIT Backend funcionando correctamente";
    }

    /**
     * Consulta todos los usuarios registrados.
     *
     * @return lista de usuarios.
     */
    @GetMapping("/api/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioDAO.listarUsuarios();
    }

    /**
     * Registra un nuevo usuario.
     *
     * @param usuario información del usuario recibida en formato JSON.
     * @return mensaje indicando el resultado de la operación.
     */
    @PostMapping("/api/usuarios")
    public String crearUsuario(@RequestBody Usuario usuario) {

        boolean resultado = usuarioDAO.insertarUsuario(usuario);

        if (resultado) {
            return "Usuario creado correctamente";
        }

        return "No fue posible crear el usuario";
    }

    /**
     * Actualiza la información de un usuario existente.
     *
     * @param id identificador del usuario.
     * @param usuario información actualizada.
     * @return mensaje indicando el resultado de la operación.
     */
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

    /**
     * Elimina un usuario mediante su identificador.
     *
     * @param id identificador del usuario.
     * @return mensaje indicando el resultado de la operación.
     */
    @DeleteMapping("/api/usuarios/{id}")
    public String eliminarUsuario(@PathVariable int id) {

        boolean resultado = usuarioDAO.eliminarUsuario(id);

        if (resultado) {
            return "Usuario eliminado correctamente";
        }

        return "No fue posible eliminar el usuario";
    }

    /**
     * Registra una nueva reserva de clase.
     *
     * Valida el usuario y la clase antes de realizar
     * la operación en la base de datos.
     *
     * @param reserva información de la reserva.
     * @return mensaje indicando el resultado de la operación.
     */
    @PostMapping("/api/reservas")
    public String crearReserva(@RequestBody Reserva reserva) {

        // Validación del usuario.
        if (reserva.getIdUsuario() <= 0) {
            return "Usuario no válido";
        }

        // Validación de la clase.
        if (reserva.getIdClase() <= 0) {
            return "Clase no válida";
        }

        // Si no se recibe fecha, se asigna la fecha actual.
        if (reserva.getFechaReserva() == null) {
            reserva.setFechaReserva(LocalDate.now());
        }

        boolean resultado = reservaDAO.insertarReserva(reserva);

        if (resultado) {
            return "Reserva registrada correctamente";
        }

        return "No fue posible registrar la reserva";
    }

    /**
     * Permite iniciar sesión utilizando correo y contraseña.
     *
     * @param usuario objeto que contiene las credenciales.
     * @return mensaje indicando si las credenciales son correctas.
     */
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