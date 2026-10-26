package com.gymfit.controller;

import com.gymfit.ConexionBD;
import org.springframework.web.bind.annotation.*;
import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class CatalogoController {

    private List<Map<String, Object>> consultar(String sql) {
        List<Map<String, Object>> datos = new ArrayList<>();

        try (Connection cn = ConexionBD.conectar()) {
            if (cn == null) {
                throw new IllegalStateException("No hay conexión con la base de datos");
            }

            try (PreparedStatement ps = cn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();

                while (rs.next()) {
                    Map<String, Object> fila = new LinkedHashMap<>();
                    for (int i = 1; i <= meta.getColumnCount(); i++) {
                        fila.put(meta.getColumnLabel(i), rs.getObject(i));
                    }
                    datos.add(fila);
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al consultar el catálogo", e);
        }

        return datos;
    }

    @GetMapping("/clases")
    public List<Map<String, Object>> clases() {
        return consultar("""
            SELECT id_clase, nombre, horario, cupos, id_entrenador
            FROM clases ORDER BY id_clase
            """);
    }

    @GetMapping("/planes")
    public List<Map<String, Object>> planes() {
        return consultar("""
            SELECT id_plan, nombre, precio, descripcion
            FROM planes ORDER BY id_plan
            """);
    }

    @GetMapping("/entrenadores")
    public List<Map<String, Object>> entrenadores() {
        return consultar("""
            SELECT id_entrenador, nombre, especialidad, correo
            FROM entrenadores ORDER BY id_entrenador
            """);
    }
}
