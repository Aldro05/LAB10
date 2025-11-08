package com.example.lab10.Servlets;

import java.io.IOException;
import java.util.List;

import com.example.lab10.Bean.TicketTipo;
import com.example.lab10.DAO.EventoDAO;
import com.example.lab10.DAO.ReservaDAO;
import com.example.lab10.DAO.TicketTipoDAO;
import com.example.lab10.DAO.UsuarioDAO;
import com.example.lab10.DTO.TicketListadoDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/reservas")
public class ReservaServlet extends HttpServlet {
    private ReservaDAO reservaDAO = new ReservaDAO();

    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private TicketTipoDAO ticketDAO = new TicketTipoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":

                req.setAttribute("listaUsuarios", usuarioDAO.listarTodos());

                req.setAttribute("listaTickets", ticketDAO.listarTodosParaReserva());
                req.getRequestDispatcher("reserva-form.jsp").forward(req, resp);
                break;
            default:
                req.setAttribute("listaReservas", reservaDAO.listarReservas());
                req.getRequestDispatcher("reserva-list.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("create".equals(action)) {
            int idUsuario = Integer.parseInt(req.getParameter("id_usuario"));
            int idTicket = Integer.parseInt(req.getParameter("id_ticket"));
            int cantidad = Integer.parseInt(req.getParameter("cantidad"));

            String error = reservaDAO.crearReserva(idUsuario, idTicket, cantidad);
            if (error != null) {
                req.setAttribute("error", error);

                req.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                req.setAttribute("listaTickets", ticketDAO.listarTodosParaReserva());
                req.getRequestDispatcher("reserva-form.jsp").forward(req, resp);
            } else {
                resp.sendRedirect("reservas");
            }
        } else if ("delete".equals(action)) {
            reservaDAO.eliminarReserva(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect("reservas");
        }
    }
}