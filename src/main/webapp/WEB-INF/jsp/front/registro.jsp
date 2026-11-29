<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% String titulo = "Crear cuenta"; %>
<%@ include file="_header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
    String usuarioIntroducido = (String) request.getAttribute("usuarioIntroducido");
    String redirect = (String) request.getAttribute("redirect");
    String sufijo = redirect == null || redirect.isEmpty() ? "" : "?redirect=" + java.net.URLEncoder.encode(redirect, "UTF-8");
%>

<div class="panel estrecho">
    <h1>Crear cuenta</h1>

    <% if (error != null) { %>
        <div class="flash error" style="width:auto;margin:0 0 16px"><%= Web.esc(error) %></div>
    <% } %>

    <form action="<%= ctx %>/registro" method="post">
        <% if (redirect != null) { %><input type="hidden" name="redirect" value="<%= Web.esc(redirect) %>"><% } %>

        <div class="campo">
            <label for="usuario">Usuario</label>
            <input type="text" id="usuario" name="usuario" value="<%= Web.esc(usuarioIntroducido) %>" minlength="3" maxlength="45" required autofocus>
        </div>

        <div class="campo">
            <label for="contrasena">Contraseña (mínimo 4 caracteres)</label>
            <input type="password" id="contrasena" name="contrasena" minlength="4" required>
        </div>

        <div class="campo">
            <label for="repetir">Repite la contraseña</label>
            <input type="password" id="repetir" name="repetir" minlength="4" required>
        </div>

        <button class="boton" type="submit" style="width:100%">Registrarme</button>
    </form>

    <p style="text-align:center;margin-bottom:0">¿Ya tienes cuenta? <a href="<%= ctx %>/login<%= sufijo %>">Inicia sesión</a></p>
</div>

<%@ include file="_footer.jspf" %>
