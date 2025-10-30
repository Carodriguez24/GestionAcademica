package com.tuempresa.gestion.dao;

import com.tuempresa.gestion.model.Nota;
import com.tuempresa.gestion.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultasNotas {

    public void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS Notas (" +
                "id_nota INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_estudiante INTEGER NOT NULL, " +
                "id_clase INTEGER NOT NULL, " +
                "nota REAL NOT NULL, " +
                "comentario TEXT, " +
                "FOREIGN KEY (id_estudiante) REFERENCES Estudiantes(id_estudiante), " +
                "FOREIGN KEY (id_clase) REFERENCES ClasesAsignadas(id_clase))";
        try (Connection conn = ConexionBD.getConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error creando tabla Notas: " + e.getMessage());
        }
    }

    public void insertarNota(Nota n) {
        String sql = "INSERT INTO Notas (id_estudiante, id_clase, nota, comentario) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, n.getIdEstudiante());
            ps.setInt(2, n.getIdClase());
            ps.setDouble(3, n.getNota());
            ps.setString(4, n.getComentario());
            ps.executeUpdate();
            System.out.println("Nota insertada correctamente.");
        } catch (SQLException e) {
            System.err.println("Error insertando nota: " + e.getMessage());
        }
    }

    public List<String> listarNotasConJOIN() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT n.id_nota, e.nombre || ' ' || e.apellido AS estudiante, " +
                "c.nombre_clase AS clase, n.nota, n.comentario " +
                "FROM Notas n " +
                "JOIN Estudiantes e ON n.id_estudiante = e.id_estudiante " +
                "JOIN ClasesAsignadas c ON n.id_clase = c.id_clase";
        try (Connection conn = ConexionBD.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String fila = rs.getInt("id_nota") + " | " +
                        rs.getString("estudiante") + " | " +
                        rs.getString("clase") + " | " +
                        rs.getDouble("nota") + " | " +
                        rs.getString("comentario");
                lista.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error en JOIN de Notas: " + e.getMessage());
        }
        return lista;
    }
}
