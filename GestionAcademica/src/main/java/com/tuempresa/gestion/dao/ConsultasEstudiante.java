package com.tuempresa.gestion.dao;

import com.tuempresa.gestion.model.Estudiante;
import com.tuempresa.gestion.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasEstudiante {

    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS Estudiantes (" +
                "id_estudiante INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "apellido TEXT NOT NULL," +
                "correo TEXT UNIQUE," +
                "fecha_nacimiento TEXT)";
        try (Connection conn = ConexionBD.getConexion();
             Statement st = conn.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error crear tabla Estudiantes: " + e.getMessage());
        }
    }

    public boolean insertar(Estudiante e) {
        String sql = "INSERT INTO Estudiantes(nombre, apellido, correo, fecha_nacimiento) VALUES(?,?,?,?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getCorreo());
            ps.setString(4, e.getFechaNacimiento());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertar estudiante: " + ex.getMessage());
            return false;
        }
    }

    public List<Estudiante> listarTodos() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id_estudiante, nombre, apellido, correo, fecha_nacimiento FROM Estudiantes";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estudiante e = new Estudiante(
                        rs.getInt("id_estudiante"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("fecha_nacimiento")
                );
                lista.add(e);
            }
        } catch (SQLException ex) {
            System.err.println("Error listar estudiantes: " + ex.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Estudiante e) {
        String sql = "UPDATE Estudiantes SET nombre=?, apellido=?, correo=?, fecha_nacimiento=? WHERE id_estudiante=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getCorreo());
            ps.setString(4, e.getFechaNacimiento());
            ps.setInt(5, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizar estudiante: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM Estudiantes WHERE id_estudiante=?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error eliminar estudiante: " + ex.getMessage());
            return false;
        }
    }
}
