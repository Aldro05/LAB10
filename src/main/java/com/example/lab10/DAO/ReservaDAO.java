package com.example.lab10.DAO;

import com.example.lab10.DTO.ReservaListadoDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ReservaDAO {


    private static final String URL = "jdbc:mysql://localhost:3306/lab10_eventos?serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private Connection obtenerConexion() throws SQLException {
        try { Class.forName(DRIVER); } catch (ClassNotFoundException e) { throw new RuntimeException(e); }
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }


    private static final String SQL_LISTAR =
            "SELECT r.id_item, e.titulo, e.fecha, u.nombres, u.apellidos, u.email, t.nombre AS nombre_ticket, r.cantidad " +
                    "FROM reserva_item r " +
                    "JOIN ticket_tipo t ON r.id_ticket_tipo = t.id_ticket_tipo " +
                    "JOIN evento e ON t.id_evento = e.id_evento " +
                    "JOIN usuario u ON r.id_usuario = u.id_usuario";

    private static final String SQL_INSERT = "INSERT INTO reserva_item (id_usuario, id_ticket_tipo, cantidad, agregado_en) VALUES (?, ?, ?, NOW())";
    private static final String SQL_DELETE = "DELETE FROM reserva_item WHERE id_item = ?";
    private static final String SQL_UPDATE_CUPO = "UPDATE ticket_tipo SET cupo_disponible = cupo_disponible - ? WHERE id_ticket_tipo = ?";
    private static final String SQL_GET_CUPO = "SELECT cupo_disponible FROM ticket_tipo WHERE id_ticket_tipo = ?";


    public List<ReservaListadoDTO> listarReservas() {
        List<ReservaListadoDTO> lista = new ArrayList<>();
        try (Connection conn = obtenerConexion(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(SQL_LISTAR)) {
            while (rs.next()) {
                ReservaListadoDTO dto = new ReservaListadoDTO();
                dto.setIdReservaItem(rs.getInt("id_item"));
                dto.setTituloEvento(rs.getString("titulo"));
                dto.setFechaEvento(rs.getDate("fecha"));
                dto.setNombreUsuario(rs.getString("nombres"));
                dto.setApellidoUsuario(rs.getString("apellidos"));
                dto.setEmailUsuario(rs.getString("email"));
                dto.setNombreTicket(rs.getString("nombre_ticket"));
                dto.setCantidadReservas(rs.getInt("cantidad"));
                lista.add(dto);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }

    // Método para crear reserva con transacción (importante para actualizar cupo)
    public String crearReserva(int idUsuario, int idTicket, int cantidad) {
        try (Connection conn = obtenerConexion()) {
            conn.setAutoCommit(false);


            int cupoActual = 0;
            try (PreparedStatement ps = conn.prepareStatement(SQL_GET_CUPO)) {
                ps.setInt(1, idTicket);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) cupoActual = rs.getInt(1);
            }

            if (cupoActual < cantidad) {
                conn.rollback();
                return "No hay cupo suficiente.";
            }


            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
                ps.setInt(1, idUsuario);
                ps.setInt(2, idTicket);
                ps.setInt(3, cantidad);
                ps.executeUpdate();
            }


            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_CUPO)) {
                ps.setInt(1, cantidad);
                ps.setInt(2, idTicket);
                ps.executeUpdate();
            }

            conn.commit();
            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            return "Error en base de datos: " + e.getMessage();
        }
    }

    public void eliminarReserva(int idReserva) {
        try (Connection conn = obtenerConexion(); PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, idReserva);
            ps.executeUpdate();

        } catch (SQLException e) { e.printStackTrace(); }
    }
}