<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.example.lab10.DTO.EventoListadoDTO" %>
<html>
<head><title>Eventos</title></head>
<body>
<h1>Listado de Eventos</h1>
<a href="eventos?action=new">Añadir Evento</a><br><br>
<table border="1" cellpadding="5">
    <tr><th>Título</th><th>Descripción</th><th>Fecha</th><th>Lugar</th><th>Acción</th></tr>
    <% List<EventoListadoDTO> lista = (List<EventoListadoDTO>) request.getAttribute("listaEventos");
        if (lista != null) { for (EventoListadoDTO e : lista) { %>
    <tr>
        <td><%= e.getTitulo() %></td>
        <td><%= e.getDescripcion() %></td>
        <td><%= e.getFecha() %></td>
        <td><%= e.getLugar() %></td>
        <td>
            <form action="eventos" method="post" onsubmit="return confirm('¿Eliminar?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= e.getIdEvento() %>">
                <button type="submit">Eliminar</button>
            </form>
        </td>
    </tr>
    <% }} %>
</table>
</body>
</html>