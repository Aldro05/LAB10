<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Nuevo Evento</title></head>
<body>
<h2>Nuevo Evento</h2>
<% if (request.getAttribute("error") != null) { %>
<p style="color:red"><%= request.getAttribute("error") %></p>
<% } %>
<form action="eventos" method="post">
    <input type="hidden" name="action" value="create">
    Título: <input type="text" name="titulo" required><br><br>
    Descripción: <textarea name="descripcion" required></textarea><br><br>
    Fecha: <input type="date" name="fecha" required><br><br>
    Lugar: <input type="text" name="lugar" required><br><br>
    <button type="submit">Guardar</button>
</form>
</body>
</html>