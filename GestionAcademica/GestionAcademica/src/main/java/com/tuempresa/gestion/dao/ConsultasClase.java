package com.tuempresa.gestion.dao;

import com.tuempresa.gestion.model.ClaseAsignada;
import com.tuempresa.gestion.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasClase {

    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS ClasesAsignadas (" +
                "id_clase INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_estudiante INTEGER NOT NULL," +
                "id_profesor INTEGER NOT NULL," +
                "nombre_clase TEXT NOT NULL," +
                "horario TEXT," +
                "FOREIGN KEY (id_estudiante) REFERENCES Estudiantes(id_estudiante)," +
                "FOREIGN KEY (id_profesor) REFERENCES Profesores(id_profesor))";
        try (Connection conn = ConexionBD.getConexion();
             Statement st = conn.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error crear tabla ClasesAsignadas: " + e.getMessage());
        }
    }

    public boolean insertar(ClaseAsignada c) {
        String sql = "INSERT INTO ClasesAsignadas(id_estudiante, id_profesor, nombre_clase, horario) VALUES(?,?,?,?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdEstudiante());
            ps.setInt(2, c.getIdProfesor());
            ps.setString(3, c.getNombreClase());
            ps.setString(4, c.getHorario());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertar clase: " + ex.getMessage());
            return false;
        }
    }

    public List<ClaseAsignada> listarTodos() {
        List<ClaseAsignada> lista = new ArrayList<>();
        String sql = "SELECT id_clase, id_estudiante, id_profesor, nombre_clase, horario FROM ClasesAsignadas";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ClaseAsignada c = new ClaseAsignada(
                        rs.getInt("id_clase"),
                        rs.getInt("id_estudiante"),
                        rs.getInt("id_profesor"),
                        rs.getString("nombre_clase"),
                        rs.getString("horario")
                );
                lista.add(c);
            }
        } catch (SQLException ex) {
            System.err.println("Error listar clases: " + ex.getMessage());
        }
        return lista;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM ClasesAsignadas WHERE id_clase=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error eliminar clase: " + ex.getMessage());
            return false;
        }
    }

    /**
     * JOIN: mostrar clases con nombre de estudiante y profesor
     */
    public List<String> listarConNombres() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT c.id_clase, c.nombre_clase, c.horario, " +
                "e.nombre || ' ' || e.apellido AS estudiante, " +
                "p.nombre || ' ' || p.apellido AS profesor " +
                "FROM ClasesAsignadas c " +
                "JOIN Estudiantes e ON c.id_estudiante = e.id_estudiante " +
                "JOIN Profesores p ON c.id_profesor = p.id_profesor";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String fila = rs.getInt("id_clase") + " - " +
                        rs.getString("nombre_clase") + " | " +
                        rs.getString("estudiante") + " | " +
                        rs.getString("profesor") + " | " +
                        rs.getString("horario");
                lista.add(fila);
            }
        } catch (SQLException ex) {
            System.err.println("Error listarJoin clases: " + ex.getMessage());
        }
        return lista;
    }
}
