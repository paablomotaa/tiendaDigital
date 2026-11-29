<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Nuevo usuario</title>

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
    <p>Crear usuario</p>
</header>

<main>

    <h2>Nuevo usuario</h2>

    <div class="formulario">

        <form action="<%= request.getContextPath() %>/tienda/usuarios"
              method="post">

            <div class="campo">
                <label for="usuario">Usuario:</label>

                <input type="text"
                       id="usuario"
                       name="usuario"
                       required>
            </div>

            <div class="campo">
                <label for="contrasena">Contraseña:</label>

                <input type="password"
                       id="contrasena"
                       name="contrasena"
                       required>
            </div>

            <div class="campo">
                <label for="rol">Rol:</label>

                <select id="rol" name="rol">
                    <option value="cliente">Cliente</option>
                    <option value="administrador">Administrador</option>
                </select>
            </div>

            <div class="botones">

                <button type="submit" class="boton">
                    Crear usuario
                </button>

                <a class="boton boton-volver"
                   href="<%= request.getContextPath() %>/tienda/usuarios">
                    Cancelar
                </a>

            </div>

        </form>

    </div>

</main>

<footer>
    <p>Proyecto Tienda Digital - DAW</p>
</footer>

</body>
</html>
