<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% String titulo = "Acceso denegado"; %>
<%@ include file="_header.jspf" %>

<div class="panel vacio">
    <h1>403 · Acceso denegado</h1>
    <p>Esta zona es solo para administradores.</p>
    <a class="boton" href="<%= ctx %>/catalogo">Volver a la tienda</a>
</div>

<%@ include file="_footer.jspf" %>
