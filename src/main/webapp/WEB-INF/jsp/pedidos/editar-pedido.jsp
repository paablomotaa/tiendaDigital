<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.iesbelen.tiendadigital.model.Pedido" %>
<%@ page import="java.util.Optional" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar pedido</title>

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

        .formulario {
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .campo {
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #343a40;
            font-weight: bold;
        }

        input, textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
            font-size: 14px;
        }

        textarea {
            resize: vertical;
            min-height: 100px;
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
            border: none;
            border-radius: 5px;
            cursor: pointer;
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
    <p>Editar pedido</p>
</header>

<main>

    <h2>Modificar pedido</h2>

    <%
        Optional<Pedido> resultado =
            (Optional<Pedido>) request.getAttribute("pedido");

        if (resultado != null && resultado.isPresent()) {

            Pedido pedido = resultado.get();
    %>

    <div class="formulario">

        <form action="<%= request.getContextPath() %>/tienda/pedidos"
              method="post">

            <input type="hidden" name="__method__" value="put">

            <input type="hidden"
                   name="codigo"
                   value="<%= pedido.getId() %>">

            <div class="campo">
                <label for="idUsuario">ID usuario:</label>

                <input type="number" min="0"
                       id="idUsuario"
                       name="idUsuario"
                       value="<%= pedido.getIdUsuario() %>"
                       required>
            </div>

            <div class="campo">
                <label for="fecha">Fecha:</label>

                <input type="datetime-local"
                       id="fecha"
                       name="fecha"
                       value="<%= pedido.getFecha() %>"
                       required>
            </div>

            <div class="campo">
                <label for="estado">Estado:</label>

                <select id="estado" name="estado">
                    <option value="pendiente" <%= "pendiente".equals(pedido.getEstado()) ? "selected" : "" %>>Pendiente</option>
                    <option value="enviado" <%= "enviado".equals(pedido.getEstado()) ? "selected" : "" %>>Enviado</option>
                    <option value="entregado" <%= "entregado".equals(pedido.getEstado()) ? "selected" : "" %>>Entregado</option>
                </select>
            </div>

            <div class="campo">
                <label for="total">Total:</label>

                <input type="number" step="0.01" min="0"
                       id="total"
                       name="total"
                       value="<%= pedido.getTotal() %>"
                       required>
            </div>

            <div class="botones">

                <button type="submit" class="boton">
                    Guardar cambios
                </button>

                <a class="boton boton-volver"
                   href="<%= request.getContextPath() %>/tienda/pedidos">
                    Cancelar
                </a>

            </div>

        </form>

    </div>

    <%
        } else {
    %>

        <p>No se ha encontrado el registro que quieres editar.</p>

        <a class="boton boton-volver"
           href="<%= request.getContextPath() %>/tienda/pedidos">
            Volver
        </a>

    <%
        }
    %>

</main>

<footer>
    <p>Proyecto Tienda Digital - DAW</p>
</footer>

</body>
</html>
