<%@ page import="java.util.List" %>
<%@ page import="com.example.lab10.DTO.ReservaListadoDTO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Reservas</title></head>
<body>
<h1>Listado de Reservas</h1>
<p><a href="reservas?action=new">Añadir Nueva Reserva</a></p>
<p><a href="tickets">Ir a Tickets</a></p> <table border="1" cellpadding="5">
    <thead>
    <tr>
        <th>Evento</th>
        <th>Fecha</th>
        <th>Usuario</th>
        <th>Email</th>
        <th>Ticket Reservado</th>
        <th>Cantidad</th>
        <th>Acción</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<ReservaListadoDTO> lista = (List<ReservaListadoDTO>) request.getAttribute("listaReservas");
        if (lista != null && !lista.isEmpty()) {
            for (ReservaListadoDTO r : lista) {
    %>
    <tr>
        <td><%= r.getTituloEvento() %></td>
        <td><%= r.getFechaEvento() %></td>
        <td><%= r.getNombreUsuario() + " " + r.getApellidoUsuario() %></td>
        <td><%= r.getEmailUsuario() %></td>
        <td><%= r.getNombreTicket() %></td>
        <td><%= r.getCantidadReservas() %></td>
        <td>
            <form action="reservas" method="post" onsubmit="return confirm('¿Cancelar esta reserva?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= r.getIdReservaItem() %>">
                <button type="submit">Cancelar</button>
            </form>
        </td>
    </tr>
    <%      }
    } else { %>
    <tr><td colspan="7" align="center">No hay reservas registradas.</td></tr>
    <%  } %>
    </tbody>
</table>
</body>
</html>