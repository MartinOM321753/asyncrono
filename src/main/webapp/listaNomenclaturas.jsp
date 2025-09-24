<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Lista de Nomenclaturas</title>
  <!-- Bootstrap 5 CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

  <div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold">Nomenclaturas</h2>
    <a href="NomenclaturaServlet?accion=nuevo" class="btn btn-success">Nueva Nomenclatura</a>
  </div>

  <div class="table-responsive shadow-sm rounded">
    <table class="table table-striped table-hover align-middle">
      <thead class="table-dark">
      <tr>
        <th>Generación</th>
        <th>Valor</th>
        <th>Nomenclatura</th>
        <th>Acciones</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="n" items="${nomenclaturas}">
        <tr>

          <td>${n.id_generacion}</td>
          <td>${n.valor}</td>
          <td>${n.nomenclatura}</td>
          <td>
            <a href="NomenclaturaServlet?accion=editar&id=${n.id}" class="btn btn-sm btn-warning me-1">Editar</a>
            <a href="NomenclaturaServlet?accion=eliminar&id=${n.id}"
               class="btn btn-sm btn-danger"
               onclick="return confirm('¿Seguro que deseas eliminar esta nomenclatura?')">Eliminar</a>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>

  <div class="mt-4">
    <a href="index.jsp" class="btn btn-secondary">Volver al Inicio</a>
  </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
