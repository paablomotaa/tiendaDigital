
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Tienda Digital</title>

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
            margin: 40px auto;
        }

        h2 {
            color: #333;
            margin-bottom: 25px;
        }

        .apartados {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 20px;
        }

        .apartado {
            background-color: white;
            padding: 25px;
            border-radius: 8px;
            text-align: center;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .apartado h3 {
            color: #343a40;
        }

        .apartado p {
            color: #666;
            font-size: 14px;
        }

        .apartado a {
            display: inline-block;
            margin-top: 10px;
            padding: 9px 18px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .apartado a:hover {
            background-color: #0056b3;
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
    <p>Panel de gestión · Sesión de <strong><%= com.iesbelen.tiendadigital.util.Web.esc(((com.iesbelen.tiendadigital.model.Usuario) session.getAttribute("usuario")).getUsuario()) %></strong></p>
    <div>
        <a style="color:#9ec5fe" href="<%= request.getContextPath() %>/catalogo">Ver tienda</a> ·
        <form action="<%= request.getContextPath() %>/logout" method="post" style="display:inline">
            <button type="submit" style="background:none;border:none;color:#9ec5fe;cursor:pointer;font:inherit;padding:0;text-decoration:underline">Cerrar sesión</button>
        </form>
    </div>
</header>

<main>

    <h2>Menú principal</h2>

    <div class="apartados">

        <div class="apartado">
            <h3>Productos</h3>
            <p>Consultar y gestionar los productos.</p>
            <a href="<%= request.getContextPath() %>/tienda/productos">Acceder</a>
        </div>

        <div class="apartado">
            <h3>Categorías</h3>
            <p>Gestionar las categorías de la tienda.</p>
            <a href="<%= request.getContextPath() %>/tienda/categorias">Acceder</a>
        </div>

        <div class="apartado">
            <h3>Usuarios</h3>
            <p>Consultar y gestionar los usuarios.</p>
            <a href="<%= request.getContextPath() %>/tienda/usuarios">Acceder</a>
        </div>

        <div class="apartado">
            <h3>Pedidos</h3>
            <p>Consultar los pedidos realizados.</p>
            <a href="<%= request.getContextPath() %>/tienda/pedidos">Acceder</a>
        </div>

        <div class="apartado">
            <h3>Detalles de pedido</h3>
            <p>Consultar los productos de cada pedido.</p>
            <a href="<%= request.getContextPath() %>/tienda/detalle-pedidos">Acceder</a>
        </div>


    </div>

</main>

<footer>
    <p>Proyecto Tienda Digital - DAW</p>
</footer>

</body>
</html>
