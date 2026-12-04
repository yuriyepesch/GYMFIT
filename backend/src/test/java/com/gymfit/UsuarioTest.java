package com.gymfit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void debeCrearUsuarioCorrectamente() {
        Usuario usuario = new Usuario(
            1, "Carlos Perez", "carlos@gmail.com", "123456", 2
        );

        assertEquals(1, usuario.getIdUsuario());
        assertEquals("Carlos Perez", usuario.getNombre());
        assertEquals("carlos@gmail.com", usuario.getCorreo());
        assertEquals("123456", usuario.getContrasena());
        assertEquals(2, usuario.getIdPlan());
    }

    @Test
    void debeModificarDatosDelUsuario() {
        Usuario usuario = new Usuario();

        usuario.setNombre("Ana");
        usuario.setCorreo("ana@gmail.com");
        usuario.setIdPlan(3);

        assertEquals("Ana", usuario.getNombre());
        assertEquals("ana@gmail.com", usuario.getCorreo());
        assertEquals(3, usuario.getIdPlan());
    }
}
