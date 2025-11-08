package com.example.lab10.DAO;

import com.example.lab10.Bean.TicketTipo;
import com.example.lab10.DTO.TicketListadoDTO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketTipoDAO {


    private static final String URL = "jdbc:mysql://localhost:3306/lab10_eventos?serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";


    private static final String SQL_LISTAR_DTO =
            "SELECT t.id_ticket_tipo, e.titulo AS titulo_evento, e.descripcion AS descripcion_evento, " +
                    "       e.fecha AS fecha_evento, e.lugar AS lugar_evento, " +
                    "       t.nombre AS nombre_ticket, t.precio, t.cupo_disponible " +
                    "FROM ticket_tipo t " +
                    "INNER JOIN evento e ON t.id_evento = e.id_evento";

    private static final String SQL_INSERT =
            "INSERT INTO ticket_tipo (id_evento, nombre, precio, cupo_total, cupo_disponible) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_DELETE = "DELETE FROM ticket_tipo WHERE id_ticket_tipo = ?";

    private static final String SQL_LISTAR_PARA_RESERVA =
            "SELECT t.id_ticket_tipo, e.titulo, t.nombre " +
                    "FROM ticket_tipo t " +
                    "INNER JOIN evento e ON t.id_evento = e.id_evento " +
                    "WHERE e.fecha >= CURDATE() AND t.cupo_disponible > 0 " +
                    "ORDER BY e.fecha ASC";

    public List<TicketListadoDTO> listarTodosParaReserva() {
        List<TicketListadoDTO> lista = new ArrayList<>();
        try (Connection conn = this.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_LISTAR_PARA_RESERVA);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                TicketListadoDTO dto = new TicketListadoDTO();
                dto.setIdTicketTipo(rs.getInt("id_ticket_tipo"));

                dto.setTituloEvento(rs.getString("titulo"));
                dto.setNombreTicket(rs.getString("nombre"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    private Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar el driver MySQL", e);
        }
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }


    public List<TicketListadoDTO> listarTicketsDetallados() {
        List<TicketListadoDTO> lista = new ArrayList<>();

        try (Connection conn = this.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_LISTAR_DTO);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                TicketListadoDTO dto = new TicketListadoDTO();
                dto.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                dto.setTituloEvento(rs.getString("titulo_evento"));
                dto.setDescripcionEvento(rs.getString("descripcion_evento"));
                dto.setFechaEvento(rs.getDate("fecha_evento"));
                dto.setLugarEvento(rs.getString("lugar_evento"));
                dto.setNombreTicket(rs.getString("nombre_ticket"));
                dto.setPrecio(rs.getDouble("precio"));
                dto.setCupoDisponible(rs.getInt("cupo_disponible"));

                lista.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }


    public boolean crear(TicketTipo ticket) {
        boolean insertado = false;
        try (Connection conn = this.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {

            stmt.setInt(1, ticket.getIdEvento());
            stmt.setString(2, ticket.getNombre());
            stmt.setDouble(3, ticket.getPrecio());
            stmt.setInt(4, ticket.getCupoTotal());
            stmt.setInt(5, ticket.getCupoDisponible());

            insertado = stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return insertado;
    }


    public boolean eliminar(int idTicketTipo) {
        boolean eliminado = false;
        try (Connection conn = this.obtenerConexion();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {

            stmt.setInt(1, idTicketTipo);
            eliminado = stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return eliminado;
    }
}