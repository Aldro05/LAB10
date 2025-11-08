package com.example.lab10.Servlets;

import java.io.IOException;
import java.util.List;

import com.example.lab10.Bean.TicketTipo;
import com.example.lab10.DAO.EventoDAO;
import com.example.lab10.DAO.TicketTipoDAO;
import com.example.lab10.DTO.TicketListadoDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/tickets")
public class TicketServlet extends HttpServlet {

    private TicketTipoDAO ticketDAO = new TicketTipoDAO();
    private EventoDAO eventoDAO = new EventoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accion = req.getParameter("action");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "new":
                req.setAttribute("listaEventos", eventoDAO.listarTodos());
                req.getRequestDispatcher("ticket-form.jsp").forward(req, resp);
                break;

            default:

                List<TicketListadoDTO> lista = ticketDAO.listarTicketsDetallados();
                req.setAttribute("listaTickets", lista);
                req.getRequestDispatcher("ticket-list.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accion = req.getParameter("action");

        if ("create".equals(accion)) {
            try {

                int idEvento = Integer.parseInt(req.getParameter("id_evento"));
                String nombre = req.getParameter("nombre");
                double precio = Double.parseDouble(req.getParameter("precio"));
                int cupoTotal = Integer.parseInt(req.getParameter("cupo_total"));
                int cupoDisponible = Integer.parseInt(req.getParameter("cupo_disponible"));

                if (precio < 0 || cupoTotal < 0 || cupoDisponible < 0 || cupoDisponible > cupoTotal) {
                    req.setAttribute("error", "Datos inválidos: verifique precios y cupos.");

                    req.setAttribute("listaEventos", eventoDAO.listarTodos());
                    req.getRequestDispatcher("ticket-form.jsp").forward(req, resp);
                    return;
                }

                TicketTipo nuevoTicket = new TicketTipo();
                nuevoTicket.setIdEvento(idEvento);
                nuevoTicket.setNombre(nombre);
                nuevoTicket.setPrecio(precio);
                nuevoTicket.setCupoTotal(cupoTotal);
                nuevoTicket.setCupoDisponible(cupoDisponible);

                ticketDAO.crear(nuevoTicket);
                resp.sendRedirect("tickets");

            } catch (NumberFormatException e) {
                req.setAttribute("error", "Formato de número incorrecto.");
                req.setAttribute("listaEventos", eventoDAO.listarTodos());
                req.getRequestDispatcher("ticket-form.jsp").forward(req, resp);
            }

        } else if ("delete".equals(accion)) {
            try {
                int idTicket = Integer.parseInt(req.getParameter("id"));
                ticketDAO.eliminar(idTicket);
            } catch (Exception e) {
                e.printStackTrace();
            }
            resp.sendRedirect("tickets");

        } else {
            resp.sendRedirect("tickets");
        }
    }
}