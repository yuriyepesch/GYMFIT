package com.gymfit.controller;

import com.gymfit.Reserva;
import com.gymfit.ReservaDAO;
import com.gymfit.Usuario;
import com.gymfit.UsuarioDAO;
import com.gymfit.config.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;
import java.util.Locale;

@RestController
public class GymfitController {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();
    private final JwtService jwtService;

    public GymfitController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @GetMapping("/api")
    public String inicio() {
        return "GYMFIT Backend funcionando correctamente";
    }

    // REGISTRO DE USUARIOS
    @PostMapping("/api/usuarios")
    public ResponseEntity<?> crearUsuario(
            @RequestBody Usuario usuario) {

        if (usuario == null ||
            usuario.getNombre() == null ||
            usuario.getCorreo() == null ||
            usuario.getContrasena() == null) {

            return ResponseEntity.badRequest().body(
                Map.of("mensaje", "Completa todos los campos.")
            );
        }

        String nombre = usuario.getNombre().trim();
        String correo = usuario.getCorreo()
            .trim().toLowerCase(Locale.ROOT);
        String contrasena = usuario.getContrasena();

        if (nombre.isBlank() ||
            !correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$") ||
            contrasena.length() < 8 ||
            contrasena.length() > 72) {

            return ResponseEntity.badRequest().body(
                Map.of("mensaje",
                    "Verifica el nombre, correo y contraseña. "
                    + "La contraseña debe tener entre 8 y 72 caracteres.")
            );
        }

        if (usuarioDAO.buscarPorCorreo(correo) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                Map.of("mensaje", "Este correo ya tiene una cuenta registrada.")
            );
        }

        usuario.setNombre(nombre);
        usuario.setCorreo(correo);

        boolean creado = usuarioDAO.insertarUsuario(usuario);

        if (!creado) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                Map.of("mensaje",
                    "No fue posible crear la cuenta. Verifica los datos.")
            );
        }

        Usuario registrado = usuarioDAO.buscarPorCorreo(correo);
        String token = jwtService.generarToken(registrado);

        return ResponseEntity.status(HttpStatus.CREATED).body(
            Map.of(
                "mensaje", "Cuenta creada correctamente.",
                "token", token,
                "idUsuario", registrado.getIdUsuario(),
                "nombre", registrado.getNombre(),
                "correo", registrado.getCorreo()
            )
        );
    }

    // INICIO DE SESIÓN
    @PostMapping("/api/login")
    public ResponseEntity<?> iniciarSesion(
            @RequestBody Usuario usuario) {

        if (usuario == null ||
            usuario.getCorreo() == null ||
            usuario.getContrasena() == null) {

            return ResponseEntity.badRequest().body(
                Map.of("mensaje", "Debes ingresar correo y contraseña.")
            );
        }

        String correo = usuario.getCorreo()
            .trim().toLowerCase(Locale.ROOT);

        Usuario encontrado = usuarioDAO.buscarPorCredenciales(
            correo,
            usuario.getContrasena()
        );

        if (encontrado == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                Map.of("mensaje", "Correo o contraseña incorrectos.")
            );
        }

        String token = jwtService.generarToken(encontrado);

        return ResponseEntity.ok(
            Map.of(
                "mensaje", "Inicio de sesión correcto.",
                "token", token,
                "idUsuario", encontrado.getIdUsuario(),
                "nombre", encontrado.getNombre(),
                "correo", encontrado.getCorreo()
            )
        );
    }

    // RESERVAS: SOLO USUARIOS AUTENTICADOS
    @PostMapping("/api/reservas")
    public ResponseEntity<?> crearReserva(
            @RequestBody Reserva reserva,
            Authentication authentication) {

        if (authentication == null ||
            !(authentication.getPrincipal() instanceof Integer)) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                Map.of("mensaje", "Debes iniciar sesión para reservar.")
            );
        }

        if (reserva == null || reserva.getIdClase() <= 0) {
            return ResponseEntity.badRequest().body(
                Map.of("mensaje", "Selecciona una clase válida.")
            );
        }

        // El ID procede del token, nunca del formulario.
        int idUsuario = (Integer) authentication.getPrincipal();

        reserva.setIdUsuario(idUsuario);

        if (reserva.getFechaReserva() == null) {
            reserva.setFechaReserva(LocalDate.now());
        }

        boolean resultado = reservaDAO.insertarReserva(reserva);

        if (resultado) {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of("mensaje", "Reserva registrada correctamente.")
            );
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
            Map.of("mensaje", "No fue posible registrar la reserva.")
        );
    }
}
