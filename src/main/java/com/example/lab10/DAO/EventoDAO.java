package com.example.lab10.DAO;

import com.example.lab10.Bean.Evento;
import com.example.lab10.DTO.EventoListadoDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {


    private static final String URL = "jdbc:mysql://localhost:3306/lab10_eventos?serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";



    private static final String SQL_LISTAR_TODOS = "SELECT id_evento, titulo FROM evento ORDER BY titulo ASC";

    private static final String SQL_LISTAR_DTO = "SELECT id_evento, titulo, descripcion, fecha, lugar FROM evento ORDER BY fecha DESC";

    private static final String SQL_INSERT = "INSERT INTO evento (titulo, descripcion, fecha, lugar) VALUES (?, ?, ?, ?)";

    private static final String SQL_DELETE = "DELETE FROM evento WHERE id_evento = ?";


    private Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar el driver MySQL", e);
        }
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }


    public List<Evento> listarTodos() {
        List<Evento> lista = new ArrayList<>();
        try (Connection conn = this.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_LISTAR_TODOS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Evento evento = new Evento();
                evento.setIdEvento(rs.getInt("id_evento"));
                evento.setTitulo(rs.getString("titulo"));
                lista.add(evento);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }


    public List<EventoListadoDTO> listarEventosDTO() {
        List<EventoListadoDTO> lista = new ArrayList<>();
        try (Connection conn = obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_LISTAR_DTO);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                EventoListadoDTO dto = new EventoListadoDTO();
                dto.setIdEvento(rs.getInt("id_evento"));
                dto.setTitulo(rs.getString("titulo"));
                dto.setDescripcion(rs.getString("descripcion"));
                dto.setFecha(rs.getDate("fecha"));
                dto.setLugar(rs.getString("lugar"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }


    public void crear(Evento evento) {
        try (Connection conn = obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {

            stmt.setString(1, evento.getTitulo());
            stmt.setString(2, evento.getDescripcion());

            stmt.setDate(3, new java.sql.Date(evento.getFecha().getTime()));
            stmt.setString(4, evento.getLugar());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int idEvento) {
        try (Connection conn = obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {

            stmt.setInt(1, idEvento);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}