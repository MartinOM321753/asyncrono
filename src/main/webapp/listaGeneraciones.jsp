<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>${generacion != null ? "Editar Generación" : "Nueva Generación"}</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

    <div class="card shadow-sm mx-auto" style="max-width: 600px;">
        <div class="card-body">
            <h3 class="card-title mb-4 text-center">
                ${generacion != null ? "Editar Generación" : "Nueva Generación"}
            </h3>

            <form action="GeneracionServlet" method="post" class="row g-3">
                <c:if test="${generacion != null}">
                    <input type="hidden" name="id" value="${generacion.id}"/>
                </c:if>

                <div class="col-12">
                    <label class="form-label">Generación</label>
                    <input type="text" name="generacion" class="form-control"
                           value="${generacion != null ? generacion.generacion : ''}" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Fecha Inicio</label>
                    <input type="date" name="fecha_inicio" class="form-control"
                           value="${generacion != null ? generacion.fecha_inicio : ''}" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Fecha Fin</label>
                    <input type="date" name="fecha_fin" class="form-control"
                           value="${generacion != null ? generacion.fecha_fin : ''}" required>
                </div>

                <div class="col-12 text-center mt-3">
                    <button type="submit" class="btn btn-primary">
                        Guardar
                    </button>
                    <a href="index.jsp" class="btn btn-secondary ms-2">Volver</a>
                </div>
            </form>
        </div>
    </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
