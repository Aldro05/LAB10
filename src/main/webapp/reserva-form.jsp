<%@ page import="java.util.List" %>
<%@ page import="com.example.lab10.Bean.Usuario" %>
<%@ page import="com.example.lab10.DTO.TicketListadoDTO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Nueva Reserva</title></head>
<body>
<h2>Añadir Reserva</h2>
<% if (request.getAttribute("error") != null) { %>
<p style="color:red; font-weight:bold;"><%= request.getAttribute("error") %></p>
<% } %>

<form action="reservas" method="post">
    <input type="hidden" name="action" value="create">

    <p>
        <label>Usuario:</label><br>
        <select name="id_usuario" required>
            <option value="">-- Seleccione Usuario --</option>
            <%
                List<Usuario> usuarios = (List<Usuario>) request.getAttribute("listaUsuarios");
                if (usuarios != null) {
                    for (Usuario u : usuarios) {
            %>
            <option value="<%= u.getIdUsuario() %>">
                <%= u.getApellidos() + ", " + u.getNombres() %>
            </option>
            <%      }
            } %>
        </select>
    </p>

    <p>
        <label>Ticket a Reservar:</label><br>
        <select name="id_ticket" required>
            <option value="">-- Seleccione Evento y Ticket --</option>
            <%
                // Usamos TicketListadoDTO porque el método 'listarTodosParaReserva' devuelve eso
                List<TicketListadoDTO> tickets = (List<TicketListadoDTO>) request.getAttribute("listaTickets");
                if (tickets != null) {
                    for (TicketListadoDTO t : tickets) {
            %>
            <option value="<%= t.getIdTicketTipo() %>">
                <%= t.getTituloEvento() %> - <%= t.getNombreTicket() %>
            </option>
            <%      }
            } %>
        </select>
    </p>

    <p>
        <label>Cantidad:</label><br>
        <input type="number" name="cantidad" min="1" value="1" required>
    </p>

    <p>
        <button type="submit">Guardar Reserva</button>
        <a href="reservas">Cancelar</a>
    </p>
</form>
</body>
</html>