<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.iesbelen.tiendadigital.model.Pedido" %>
<%@ page import="java.util.Optional" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle de pedido</title>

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
    <p>Información del pedido</p>
</header>

<main>

    <h2>Detalle de pedido</h2>

    <div class="detalle">

        <%
            Optional<Pedido> resultado =
                (Optional<Pedido>) request.getAttribute("pedido");

            if (resultado != null && resultado.isPresent()) {

                Pedido pedido = resultado.get();
        %>

            <div class="campo">
                <strong>ID:</strong>
                <p><%= pedido.getId() %></p>
            </div>

            <div class="campo">
                <strong>ID usuario:</strong>
                <p><%= pedido.getIdUsuario() %></p>
            </div>

            <div class="campo">
                <strong>Fecha:</strong>
                <p><%= pedido.getFecha() %></p>
            </div>

            <div class="campo">
                <strong>Estado:</strong>
                <p><%= pedido.getEstado() %></p>
            </div>

            <div class="campo">
                <strong>Total:</strong>
                <p><%= pedido.getTotal() %></p>
            </div>

            <div class="botones">

                <a class="boton"
                   href="<%= request.getContextPath() %>/tienda/pedidos/editar/<%= pedido.getId() %>">
                    Editar
                </a>

                <a class="boton boton-volver"
                   href="<%= request.getContextPath() %>/tienda/pedidos">
                    Volver
                </a>

            </div>

        <%
            } else {
        %>

            <p>No se ha encontrado el registro.</p>

            <a class="boton boton-volver"
               href="<%= request.getContextPath() %>/tienda/pedidos">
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
