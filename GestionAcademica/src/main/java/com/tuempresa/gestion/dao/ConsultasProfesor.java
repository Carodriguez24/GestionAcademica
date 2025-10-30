package com.tuempresa.gestion.dao;

import com.tuempresa.gestion.model.Profesor;
import com.tuempresa.gestion.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasProfesor {

    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS Profesores (" +
                "id_profesor INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "apellido TEXT NOT NULL," +
                "especialidad TEXT)";
        try (Connection conn = ConexionBD.getConexion();
             Statement st = conn.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error crear tabla Profesores: " + e.getMessage());
        }
    }

    public boolean insertar(Profesor p) {
        String sql = "INSERT INTO Profesores(nombre, apellido, especialidad) VALUES(?,?,?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getEspecialidad());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertar profesor: " + ex.getMessage());
            return false;
        }
    }

    public List<Profesor> listarTodos() {
        List<Profesor> lista = new ArrayList<>();
        String sql = "SELECT id_profesor, nombre, apellido, especialidad FROM Profesores";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Profesor p = new Profesor(
                        rs.getInt("id_profesor"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("especialidad")
                );
                lista.add(p);
            }
        } catch (SQLException ex) {
            System.err.println("Error listar profesores: " + ex.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Profesor p) {
        String sql = "UPDATE Profesores SET nombre=?, apellido=?, especialidad=? WHERE id_profesor=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getEspecialidad());
            ps.setInt(4, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizar profesor: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Profesores WHERE id_profesor=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error eliminar profesor: " + ex.getMessage());
            return false;
        }
    }
}
