package com.tuempresa.gestion.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:academia.db";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
