package com.example.lab10.Servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.example.lab10.Bean.Evento;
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

@WebServlet("/eventos")
public class EventoServlet extends HttpServlet {
    private EventoDAO eventoDAO = new EventoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("new".equals(action)) {
            req.getRequestDispatcher("evento-form.jsp").forward(req, resp);
        } else {
            req.setAttribute("listaEventos", eventoDAO.listarEventosDTO());
            req.getRequestDispatcher("evento-list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("create".equals(action)) {
            try {
                String titulo = req.getParameter("titulo");
                String descripcion = req.getParameter("descripcion");
                String lugar = req.getParameter("lugar");

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date fecha = sdf.parse(req.getParameter("fecha"));


                if (fecha.before(new Date())) {
                    req.setAttribute("error", "La fecha del evento no puede ser en el pasado.");
                    req.getRequestDispatcher("evento-form.jsp").forward(req, resp);
                    return;
                }


                Calendar calEvento = Calendar.getInstance(); calEvento.setTime(fecha);
                Calendar calHoy = Calendar.getInstance();
                calHoy.set(Calendar.HOUR_OF_DAY, 0); calHoy.set(Calendar.MINUTE, 0); calHoy.set(Calendar.SECOND, 0); calHoy.set(Calendar.MILLISECOND, 0);

                if (calEvento.before(calHoy)) {
                    req.setAttribute("error", "La fecha del evento debe ser futura.");
                    req.getRequestDispatcher("evento-form.jsp").forward(req, resp);
                    return;
                }

                Evento evento = new Evento();
                evento.setTitulo(titulo);
                evento.setDescripcion(descripcion);
                evento.setFecha(fecha);
                evento.setLugar(lugar);
                eventoDAO.crear(evento);
                resp.sendRedirect("eventos");

            } catch (ParseException e) {
                e.printStackTrace();
            }
        } else if ("delete".equals(action)) {
            eventoDAO.eliminar(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect("eventos");
        }
    }
}