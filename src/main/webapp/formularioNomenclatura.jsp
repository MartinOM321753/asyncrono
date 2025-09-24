<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>${nomenclatura != null ? "Editar Nomenclatura" : "Nueva Nomenclatura"}</title>
  <!-- Bootstrap 5 CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

  <div class="card shadow-sm mx-auto" style="max-width: 600px;">
    <div class="card-body">
      <h3 class="card-title mb-4 text-center">
        ${nomenclatura != null ? "Editar Nomenclatura" : "Nueva Nomenclatura"}
      </h3>

      <form action="NomenclaturaServlet" method="post" class="row g-3">
        <c:if test="${nomenclatura != null}">
          <input type="hidden" name="id" value="${nomenclatura.id}"/>
        </c:if>

        <div class="col-12">
          <label class="form-label">Generación</label>
          <select name="id_generacion" class="form-select" required>
            <c:forEach var="g" items="${generaciones}">
              <option value="${g.id}"
                      <c:if test="${nomenclatura != null && g.id == nomenclatura.id_generacion}">selected</c:if>>
                  ${g.generacion}
              </option>
            </c:forEach>
          </select>
        </div>

        <div class="col-md-6">
          <label class="form-label">Valor</label>
          <input type="number" name="valor" class="form-control"
                 value="${nomenclatura != null ? nomenclatura.valor : ''}" required>
        </div>

        <div class="col-md-6">
          <label class="form-label">Nomenclatura</label>
          <input type="text" name="nomenclatura" class="form-control"
                 value="${nomenclatura != null ? nomenclatura.nomenclatura : ''}" required>
        </div>

        <div class="col-12 text-center mt-3">
          <button type="submit" class="btn btn-primary">Guardar</button>
          <a href="NomenclaturaServlet?accion=listar" class="btn btn-secondary ms-2">Volver</a>
        </div>
      </form>
    </div>
  </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
