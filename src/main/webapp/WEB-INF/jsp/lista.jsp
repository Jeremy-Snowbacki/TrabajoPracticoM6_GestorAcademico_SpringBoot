<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel - Gestor Académico</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            padding: 20px;
        }
        .container {
            margin-top: 30px;
        }
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }
        .header h2 {
            color: #333;
            font-weight: 700;
        }
        .btn-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
        }
        .btn-custom:hover {
            background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
            color: white;
        }
        .table {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            overflow: hidden;
            margin-bottom: 40px;
        }
        .table thead {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        .section-title {
            margin-top: 40px;
            margin-bottom: 20px;
            color: #333;
            font-weight: 700;
        }
        .logout-btn {
            background-color: #dc3545;
            border: none;
        }
        .logout-btn:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h2>🎓 Gestor Académico</h2>
            <form action="/logout" method="post" style="display:inline;">
                <button type="submit" class="btn btn-danger logout-btn">Salir</button>
            </form>
        </div>

        <!-- SECCIÓN DE ESTUDIANTES -->
        <h3 class="section-title">👥 Lista de Estudiantes</h3>
        <div class="table-responsive">
            <table class="table table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Email</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="e" items="${estudiantes}">
                        <tr>
                            <td><strong>${e.id}</strong></td>
                            <td>${e.nombre}</td>
                            <td>${e.email}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        <a href="/estudiantes/nuevo" class="btn btn-primary btn-custom mb-4">+ Agregar Estudiante</a>

        <!-- SECCIÓN DE CURSOS -->
        <h3 class="section-title">📚 Lista de Cursos</h3>
        <div class="table-responsive">
            <table class="table table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Descripción</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="c" items="${cursos}">
                        <tr>
                            <td><strong>${c.id}</strong></td>
                            <td>${c.nombre}</td>
                            <td>${c.descripcion}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty cursos}">
                        <tr>
                            <td colspan="3" class="text-center text-muted">No hay cursos registrados</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
        <a href="/cursos/nuevo" class="btn btn-primary btn-custom">+ Agregar Curso</a>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
