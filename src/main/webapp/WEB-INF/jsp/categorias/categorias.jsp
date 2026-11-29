
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.iesbelen.tiendadigital.model.Categoria" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de categorías</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f2f2;
            margin: 0;
        }

        header {
            background-color: #343a40;
            color: white;
            padding: 20px;
            text-align: center;
        }

        main {
            width: 85%;
            margin: 40px auto;
        }

        h2 {
            color: #333;
            margin-bottom: 25px;
        }

        .acciones {
            margin-bottom: 20px;
        }

        .boton {
            display: inline-block;
            padding: 10px 18px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            border: none;
            cursor: pointer;
            font-size: 14px;
        }

        .boton:hover {
            background-color: #0056b3;
        }

        .boton-eliminar {
            background-color: #dc3545;
        }

        .boton-eliminar:hover {
            background-color: #bd2130;
        }

        .tabla-contenedor {
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 14px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }

        th {
            background-color: #343a40;
            color: white;
        }

        tr:hover {
            background-color: #f5f5f5;
        }

        .acciones-tabla {
            display: flex;
            gap: 8px;
            flex-wrap: wrap;
        }

        .volver {
            display: inline-block;
            margin-top: 25px;
            color: #007bff;
            text-decoration: none;
        }

        .volver:hover {
            text-decoration: underline;
        }

        footer {
            text-align: center;
            margin-top: 50px;
            padding: 15px;
            color: #777;
        }
    </style>
</head>

<body>

<header>
    <h1>Tienda Digital</h1>
    <p>Gestión de categorías</p>
</header>

<main>

    <h2>Listado de categorías</h2>

    <div class="acciones">
        <a class="boton"
           href="<%= request.getContextPath() %>/tienda/categorias/crear">
            + Nueva categoría
        </a>
    </div>

    <div class="tabla-contenedor">

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Descripción</th>
                    <th>Acciones</th>
                </tr>
            </thead>

            <tbody>

                <%
                    List<Categoria> listaCategorias =
                        (List<Categoria>) request.getAttribute("listaCategorias");

                    if (listaCategorias != null && !listaCategorias.isEmpty()) {

                        for (Categoria categoria : listaCategorias) {
                %>

                <tr>
                    <td><%= categoria.getId() %></td>
                    <td><%= categoria.getNombre() %></td>
                    <td><%= categoria.getDescripcion() %></td>

                    <td>
                        <div class="acciones-tabla">

                            <a class="boton"
                               href="<%= request.getContextPath() %>/tienda/categorias/<%= categoria.getId() %>">
                                Ver
                            </a>

                            <a class="boton"
                               href="<%= request.getContextPath() %>/tienda/categorias/editar/<%= categoria.getId() %>">
                                Editar
                            </a>

                            <form action="<%= request.getContextPath() %>/tienda/categorias"
                                  method="post"
                                  onsubmit="return confirm('¿Estás seguro de eliminar esta categoría?');">

                                <input type="hidden" name="__method__" value="delete">
                                <input type="hidden" name="codigo" value="<%= categoria.getId() %>">

                                <button type="submit" class="boton boton-eliminar">
                                    Eliminar
                                </button>

                            </form>

                        </div>
                    </td>
                </tr>

                <%
                        }

                    } else {
                %>

                <tr>
                    <td colspan="4" style="text-align: center;">
                        No hay categorías registradas.
                    </td>
                </tr>

                <%
                    }
                %>

            </tbody>
        </table>

    </div>

    <a class="volver" href="<%= request.getContextPath() %>/tienda">
        ← Volver al menú principal
    </a>

</main>

<footer>
    <p>Proyecto Tienda Digital - DAW</p>
</footer>

</body>
</html>

