<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.saloplay.model.Sport" %>
<%
  List<Sport> sports = (List<Sport>) request.getAttribute("sports");
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Deportes - Saloplay</title>
</head>
<body>
  <h1>Listado de Deportes</h1>

  <p><a href="<%=request.getContextPath()%>/sports?action=new">Crear nuevo deporte</a></p>

  <table border="1" cellpadding="8">
    <tr>
      <th>ID</th>
      <th>Nombre</th>
      <th>Acciones</th>
    </tr>
    <% if (sports != null) {
        for (Sport s : sports) { %>
      <tr>
        <td><%= s.getId() %></td>
        <td><%= s.getName() %></td>
        <td>
          <a href="<%=request.getContextPath()%>/sports?action=edit&id=<%= s.getId() %>">Editar</a>
          |
          <a href="<%=request.getContextPath()%>/sports?action=delete&id=<%= s.getId() %>"
             onclick="return confirm('¿Seguro que deseas eliminar?');">Eliminar</a>
        </td>
      </tr>
    <% } } %>
  </table>
</body>
</html>