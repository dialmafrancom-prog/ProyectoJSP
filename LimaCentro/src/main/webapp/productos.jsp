<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="etiquetas" uri="/WEB-INF/etiquetas.tld" %>

<%-- Formato numérico fijo: S/ 1,234.50 --%>
<fmt:setLocale value="en_US" />

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Ferretería Lima Centro | Productos</title>

    <!-- Bootstrap -->

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
        rel="stylesheet">

    <style>

        body {
            background-color: #f4f1ec;
            font-family: Arial, sans-serif;
        }

        .navbar {
            background-color: #3b2a1a;
        }

        .card {
            border: none;
            border-radius: 16px;
        }

        .table thead th {
            background-color: #3b2a1a;
            color: white;
            padding: 15px;
        }

        .table td {
            padding: 15px;
            vertical-align: middle;
        }

        .indicador {
            font-size: 32px;
            font-weight: bold;
        }

    </style>

</head>

<body>

    <!-- Barra superior -->

    <nav class="navbar navbar-dark shadow-sm">

        <div class="container">

            <span class="navbar-brand fw-bold">
                FERRETERÍA LIMA CENTRO
            </span>

            <span class="text-white-50">
                Java Web | JSTL | Custom Tags
            </span>

        </div>

    </nav>

    <main class="container py-5">

        <!-- Custom Tag sin atributos -->

        <etiquetas:tagBanner />

        <!-- Custom Tag con atributos -->

        <div class="mb-4">

            <etiquetas:tagTitulo
                text="Control de productos"
                nivel="1"
                color="warning" />

            <p class="text-secondary mb-0">
                Consulta del inventario de la ferretería
            </p>

        </div>

        <!-- Cálculo de indicadores -->

        <c:set var="porReponer" value="${0}" />
        <c:set var="valorInventario" value="${0}" />

        <c:forEach items="${data}" var="p">

            <c:if test="${p.stock le p.stockMinimo}">
                <c:set var="porReponer" value="${porReponer + 1}" />
            </c:if>

            <c:set var="valorInventario"
                   value="${valorInventario + (p.stock * p.precio)}" />

        </c:forEach>

        <!-- Indicadores -->

        <div class="row g-3 mb-4">

            <div class="col-md-4">
                <div class="card shadow-sm p-4">
                    <span class="text-secondary">Productos registrados</span>
                    <div class="indicador text-primary">
                        ${fn:length(data)}
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card shadow-sm p-4">
                    <span class="text-secondary">Productos por reponer</span>
                    <div class="indicador text-danger">
                        ${porReponer}
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="card shadow-sm p-4">
                    <span class="text-secondary">Valor del inventario</span>
                    <div class="indicador text-success">
                        S/ <fmt:formatNumber value="${valorInventario}"
                                             pattern="#,##0.00" />
                    </div>
                </div>
            </div>

        </div>

        <!-- Mensaje de error -->

        <c:if test="${not empty error}">

            <div class="alert alert-danger">
                <c:out value="${error}" />
            </div>

        </c:if>

        <!-- Tarjeta del listado -->

        <div class="card shadow-sm">

            <div class="card-body p-4">

                <div class="d-flex justify-content-between align-items-center mb-4">

                    <etiquetas:tagTitulo
                        text="Listado de productos"
                        nivel="5"
                        color="dark" />

                    <a class="btn btn-warning"
                       href="${pageContext.request.contextPath}/ProductoServlet">
                        Actualizar listado
                    </a>

                </div>

                <div class="table-responsive">

                    <table class="table table-hover align-middle">

                        <thead>

                            <tr>
                                <th>ID</th>
                                <th>Código</th>
                                <th>Producto</th>
                                <th>Categoría</th>
                                <th>Proveedor</th>
                                <th>Precio</th>
                                <th>Stock</th>
                                <th>Estado</th>
                            </tr>

                        </thead>

                        <tbody>

                            <c:forEach items="${data}" var="p">

                                <tr>

                                    <td>${p.idProducto}</td>

                                    <td>
                                        <span class="fw-bold text-primary">
                                            <c:out value="${p.codigo}" />
                                        </span>
                                    </td>

                                    <td>
                                        <div class="fw-semibold">
                                            <c:out value="${p.nombre}" />
                                        </div>
                                        <small class="text-secondary">
                                            <c:out value="${p.descripcion}" />
                                        </small>
                                    </td>

                                    <td>
                                        <c:out value="${p.categoria}" />
                                    </td>

                                    <td>
                                        <c:out value="${p.proveedor}" />
                                    </td>

                                    <td>
                                        S/ <fmt:formatNumber value="${p.precio}"
                                                             pattern="#,##0.00" />
                                    </td>

                                    <td>
                                        ${p.stock}
                                        <small class="text-secondary">
                                            (mín. ${p.stockMinimo})
                                        </small>
                                    </td>

                                    <td>
                                        <etiquetas:tagStock
                                            stock="${p.stock}"
                                            minimo="${p.stockMinimo}" />
                                    </td>

                                </tr>

                            </c:forEach>

                            <!-- Tabla sin registros -->

                            <c:if test="${empty data and empty error}">

                                <tr>
                                    <td colspan="8"
                                        class="text-center text-secondary py-4">
                                        No existen productos registrados.
                                    </td>
                                </tr>

                            </c:if>

                        </tbody>

                    </table>

                </div>

            </div>

            <div class="card-footer bg-white text-secondary text-center py-3">
                Ferretería Lima Centro | MVC - DAO - JDBC - JSTL
            </div>

        </div>

    </main>

</body>

</html>