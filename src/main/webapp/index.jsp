<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Panel Principal</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

    <div class="text-center mb-5">
        <h2 class="fw-bold">Panel Principal</h2>
        <p class="text-muted">Selecciona la sección que deseas administrar</p>
    </div>

    <div class="row justify-content-center g-4">
        <!-- Card para Generaciones -->
        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5 class="card-title">Generaciones</h5>
                    <p class="card-text">Administra todas las generaciones registradas.</p>
                    <a href="GeneracionServlet?accion=listar" class="btn btn-primary">Ir a Generaciones</a>
                </div>
            </div>
        </div>

        <!-- Card para Nomenclaturas -->
        <div class="col-md-4">
            <div class="card shadow-sm h-100">
                <div class="card-body text-center">
                    <h5 class="card-title">Nomenclaturas</h5>
                    <p class="card-text">Administra las nomenclaturas existentes.</p>
                    <a href="NomenclaturaServlet?accion=listar" class="btn btn-success">Ir a Nomenclaturas</a>
                </div>
            </div>
        </div>
    </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
