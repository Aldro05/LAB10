package com.example.lab10.DAO;

import com.example.lab10.Bean.Usuario;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO {


    private static final String URL = "jdbc:mysql://localhost:3306/lab10_eventos";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static final String SQL_LISTAR_TODOS = "SELECT id_usuario, nombres, apellidos FROM usuario ORDER BY apellidos, nombres ASC";

    private Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Error driver MySQL", e);
        }
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        try (Connection conn = this.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_LISTAR_TODOS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setNombres(rs.getString("nombres"));
                u.setApellidos(rs.getString("apellidos"));
                lista.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}