<%@ page import="java.util.List" %>
<%@ page import="com.example.lab10.Bean.Evento" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Crear Ticket</title></head>
<body>
<h2>Nuevo Ticket</h2>
<% if (request.getAttribute("error") != null) { %>
<p style="color:red"><%= request.getAttribute("error") %></p>
<% } %>

<form action="tickets" method="post">
    <input type="hidden" name="action" value="create">

    Evento: <select name="id_evento" required>
    <% List<Evento> evs = (List<Evento>) request.getAttribute("listaEventos");
        if (evs != null) { for (Evento e : evs) { %>
    <option value="<%= e.getIdEvento() %>"><%= e.getTitulo() %></option>
    <% }} %>
</select><br><br>

    Nombre: <input type="text" name="nombre" required><br><br>
    Precio: <input type="number" step="0.01" name="precio" required><br><br>
    Cupo Total: <input type="number" name="cupo_total" required><br><br>
    Cupo Disp.: <input type="number" name="cupo_disponible" required><br><br>

    <button type="submit">Guardar</button>
</form>
</body>
</html>