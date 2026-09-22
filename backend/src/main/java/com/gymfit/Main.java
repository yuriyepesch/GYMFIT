package com.gymfit;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // 1. CONSULTAR
        System.out.println("=== USUARIOS ACTUALES ===");

        List<Usuario> usuarios = usuarioDAO.listarUsuarios();

        for (Usuario u : usuarios) {
            System.out.println(u);
        }

        // 2. ACTUALIZAR
        Usuario usuarioActualizado = new Usuario(
                1,
                "Carlos Perez Actualizado",
                "carlos.actualizado@gymfit.com",
                "654321",
                2
        );

        boolean actualizado =
                usuarioDAO.actualizarUsuario(usuarioActualizado);

        if (actualizado) {
            System.out.println("\nUsuario actualizado correctamente.");
        }

        // 3. CONSULTAR DESPUÉS DE ACTUALIZAR
        System.out.println("\n=== USUARIO DESPUÉS DE ACTUALIZAR ===");

        usuarios = usuarioDAO.listarUsuarios();

        for (Usuario u : usuarios) {
            System.out.println(u);
        }

        // 4. ELIMINAR
        boolean eliminado = usuarioDAO.eliminarUsuario(1);

        if (eliminado) {
            System.out.println("\nUsuario eliminado correctamente.");
        }

        // 5. CONSULTAR DESPUÉS DE ELIMINAR
        System.out.println("\n=== USUARIOS DESPUÉS DE ELIMINAR ===");

        usuarios = usuarioDAO.listarUsuarios();

        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }
}