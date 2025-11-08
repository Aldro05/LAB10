<%@ page import="java.util.List" %>
<%@ page import="com.example.lab10.DTO.TicketListadoDTO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Tickets</title></head>
<body>
<h1>Tickets</h1>
<a href="tickets?action=new">Crear Nuevo</a>
<br><br>
<table border="1" cellpadding="5">
    <thead>
    <tr>
        <th>Evento</th>
        <th>Lugar</th>
        <th>Ticket</th>
        <th>Precio</th>
        <th>Cupo Disp.</th>
        <th>Acción</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<TicketListadoDTO> lista = (List<TicketListadoDTO>) request.getAttribute("listaTickets");
        if (lista != null && !lista.isEmpty()) {
            for (TicketListadoDTO t : lista) {
    %>
    <tr>
        <td><%= t.getTituloEvento() %></td>
        <td><%= t.getLugarEvento() %></td>
        <td><%= t.getNombreTicket() %></td>
        <td><%= t.getPrecio() %></td>
        <td><%= t.getCupoDisponible() %></td>
        <td>
            <form action="tickets" method="post">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= t.getIdTicketTipo() %>">
                <button type="submit">Eliminar</button>
            </form>
        </td>
    </tr>
    <%      }
    } else { %>
    <tr><td colspan="6">Sin tickets.</td></tr>
    <%  } %>
    </tbody>
</table>
</body>
</html>