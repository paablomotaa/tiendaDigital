<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% String titulo = "Iniciar sesión"; %>
<%@ include file="_header.jspf" %>
<%
    String error = (String) request.getAttribute("error");
    String usuarioIntroducido = (String) request.getAttribute("usuarioIntroducido");
    String redirect = (String) request.getAttribute("redirect");
    String sufijo = redirect == null || redirect.isEmpty() ? "" : "?redirect=" + java.net.URLEncoder.encode(redirect, "UTF-8");
%>

<div class="panel estrecho">
    <h1>Iniciar sesión</h1>

    <% if (error != null) { %>
        <div class="flash error" style="width:auto;margin:0 0 16px"><%= Web.esc(error) %></div>
    <% } %>

    <form action="<%= ctx %>/login" method="post">
        <% if (redirect != null) { %><input type="hidden" name="redirect" value="<%= Web.esc(redirect) %>"><% } %>

        <div class="campo">
            <label for="usuario">Usuario</label>
            <input type="text" id="usuario" name="usuario" value="<%= Web.esc(usuarioIntroducido) %>" required autofocus>
        </div>

        <div class="campo">
            <label for="contrasena">Contraseña</label>
            <input type="password" id="contrasena" name="contrasena" required>
        </div>

        <button class="boton" type="submit" style="width:100%">Entrar</button>
    </form>

    <p style="text-align:center;margin-bottom:0">¿No tienes cuenta? <a href="<%= ctx %>/registro<%= sufijo %>">Regístrate</a></p>
</div>

<%@ include file="_footer.jspf" %>
