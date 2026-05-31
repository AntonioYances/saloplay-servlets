<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.saloplay.model.Sport" %>
<%
  Sport sport = (Sport) request.getAttribute("sport");
  String error = (String) request.getAttribute("error");
  boolean editing = (sport != null && sport.getId() != null);
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title><%= editing ? "Editar" : "Crear" %> Deporte</title>
</head>
<body>
  <h1><%= editing ? "Editar" : "Crear" %> Deporte</h1>

  <% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
  <% } %>

  <form method="post" action="<%=request.getContextPath()%>/sports">
    <% if (editing) { %>
      <input type="hidden" name="id" value="<%= sport.getId() %>" />
    <% } %>

    <label>Nombre:</label>
    <input type="text" name="name" value="<%= editing ? sport.getName() : "" %>" required />

    <button type="submit"><%= editing ? "Actualizar" : "Guardar" %></button>
  </form>

  <p><a href="<%=request.getContextPath()%>/sports">Volver al listado</a></p>
</body>
</html>