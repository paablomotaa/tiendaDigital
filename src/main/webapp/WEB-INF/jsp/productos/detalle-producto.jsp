<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.iesbelen.tiendadigital.model.Producto" %>
<%@ page import="java.util.Optional" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle de producto</title>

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
            width: 80%;
            max-width: 600px;
            margin: 40px auto;
        }

        h2 {
            color: #333;
            margin-bottom: 25px;
        }

        .detalle {
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .campo {
            margin-bottom: 20px;
            padding-bottom: 15px;
            border-bottom: 1px solid #ddd;
        }

        .campo strong {
            display: block;
            color: #343a40;
            margin-bottom: 8px;
        }

        .campo p {
            color: #666;
            margin: 0;
        }

        .botones {
            display: flex;
            gap: 10px;
            margin-top: 25px;
        }

        .boton {
            display: inline-block;
            padding: 10px 18px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 14px;
        }

        .boton:hover {
            background-color: #0056b3;
        }

        .boton-volver {
            background-color: #6c757d;
        }

        .boton-volver:hover {
            background-color: #545b62;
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
    <p>Información del producto</p>
</header>

<main>

    <h2>Detalle de producto</h2>

    <div class="detalle">

        <%
            Optional<Producto> resultado =
                (Optional<Producto>) request.getAttribute("producto");

            if (resultado != null && resultado.isPresent()) {

                Producto producto = resultado.get();
        %>

            <div class="campo">
                <strong>ID:</strong>
                <p><%= producto.getId() %></p>
            </div>

            <div class="campo">
                <strong>Nombre:</strong>
                <p><%= producto.getNombre() %></p>
            </div>

            <div class="campo">
                <strong>Descripción:</strong>
                <p><%= producto.getDescripcion() %></p>
            </div>

            <div class="campo">
                <strong>ID categoría:</strong>
                <p><%= producto.getIdCategoria() %></p>
            </div>

            <div class="campo">
                <strong>Stock:</strong>
                <p><%= producto.getStock() %></p>
            </div>

            <div class="campo">
                <strong>Precio:</strong>
                <p><%= producto.getPrecio() %></p>
            </div>

            <div class="botones">

                <a class="boton"
                   href="<%= request.getContextPath() %>/tienda/productos/editar/<%= producto.getId() %>">
                    Editar
                </a>

                <a class="boton boton-volver"
                   href="<%= request.getContextPath() %>/tienda/productos">
                    Volver
                </a>

            </div>

        <%
            } else {
        %>

            <p>No se ha encontrado el registro.</p>

            <a class="boton boton-volver"
               href="<%= request.getContextPath() %>/tienda/productos">
                Volver
            </a>

        <%
            }
        %>

    </div>

</main>

<footer>
    <p>Proyecto Tienda Digital - DAW</p>
</footer>

</body>
</html>
