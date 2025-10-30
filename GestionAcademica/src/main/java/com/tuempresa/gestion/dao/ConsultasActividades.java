package com.tuempresa.gestion.dao;

import com.tuempresa.gestion.model.ActividadExtraCurricular;
import com.tuempresa.gestion.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasActividades {

    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS ActividadesExtraCurriculares (" +
                "id_actividad INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "descripcion TEXT," +
                "fecha_inicio DATE," +
                "fecha_fin DATE," +
                "id_estudiante INTEGER NOT NULL," +
                "id_profesor INTEGER," +   // permite NULL para ON DELETE SET NULL
                "FOREIGN KEY (id_estudiante) REFERENCES Estudiantes(id_estudiante) ON UPDATE CASCADE ON DELETE CASCADE," +
                "FOREIGN KEY (id_profesor) REFERENCES Profesores(id_profesor) ON UPDATE CASCADE ON DELETE SET NULL" +
                ")";
        try (Connection conn = ConexionBD.getConexion(); // asume tu ConexionBD existente
             Statement st = conn.createStatement()) {
            // Asegurarse que las foreign keys están activadas en SQLite
            st.execute("PRAGMA foreign_keys = ON");
            st.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error crear tabla ActividadesExtraCurriculares: " + e.getMessage());
        }
    }

    public boolean insertar(ActividadExtraCurricular a) {
        String sql = "INSERT INTO ActividadesExtraCurriculares(nombre, descripcion, fecha_inicio, fecha_fin, id_estudiante, id_profesor) VALUES(?,?,?,?,?,?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getDescripcion());
            ps.setString(3, a.getFechaInicio());
            ps.setString(4, a.getFechaFin());
            ps.setInt(5, a.getIdEstudiante());
            if (a.getIdProfesor() == null) ps.setNull(6, Types.INTEGER);
            else ps.setInt(6, a.getIdProfesor());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertar actividad: " + ex.getMessage());
            return false;
        }
    }

    public List<ActividadExtraCurricular> listarTodos() {
        List<ActividadExtraCurricular> lista = new ArrayList<>();
        String sql = "SELECT id_actividad, nombre, descripcion, fecha_inicio, fecha_fin, id_estudiante, id_profesor FROM ActividadesExtraCurriculares";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ActividadExtraCurricular a = new ActividadExtraCurricular(
                        rs.getInt("id_actividad"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("fecha_inicio"),
                        rs.getString("fecha_fin"),
                        rs.getInt("id_estudiante"),
                        rs.getObject("id_profesor") == null ? null : rs.getInt("id_profesor")
                );
                lista.add(a);
            }
        } catch (SQLException ex) {
            System.err.println("Error listar actividades: " + ex.getMessage());
        }
        return lista;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM ActividadesExtraCurriculares WHERE id_actividad=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error eliminar actividad: " + ex.getMessage());
            return false;
        }
    }

    // JOIN para mostrar actividad con estudiante y profesor
    public List<String> listarConNombres() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT a.id_actividad, a.nombre, a.fecha_inicio, a.fecha_fin, " +
                "e.nombre || ' ' || e.apellido AS estudiante, " +
                "p.nombre || ' ' || p.apellido AS profesor " +
                "FROM ActividadesExtraCurriculares a " +
                "LEFT JOIN Estudiantes e ON a.id_estudiante = e.id_estudiante " +
                "LEFT JOIN Profesores p ON a.id_profesor = p.id_profesor";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String fila = rs.getInt("id_actividad") + " - " +
                        rs.getString("nombre") + " | " +
                        rs.getString("estudiante") + " | " +
                        (rs.getString("profesor") != null ? rs.getString("profesor") : "Sin profesor") + " | " +
                        rs.getString("fecha_inicio") + " -> " + rs.getString("fecha_fin");
                lista.add(fila);
            }
        } catch (SQLException ex) {
            System.err.println("Error listarJoin actividades: " + ex.getMessage());
        }
        return lista;
    }
}
