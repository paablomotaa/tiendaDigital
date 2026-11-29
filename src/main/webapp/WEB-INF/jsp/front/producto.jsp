<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.iesbelen.tiendadigital.model.Producto" %>
<%@ page import="com.iesbelen.tiendadigital.model.Categoria" %>
<%
    Producto p = (Producto) request.getAttribute("producto");
    Categoria categoria = (Categoria) request.getAttribute("categoria");
    String volver = (String) request.getAttribute("volver");
    String titulo = p.getNombre();
%>
<%@ include file="_header.jspf" %>

<p><a href="<%= ctx %>/catalogo">← Volver al catálogo</a></p>

<div class="panel ficha">
    <div class="imagen cat-<%= p.getIdCategoria() % 6 %>"><%= Web.esc(p.getNombre().substring(0, 1).toUpperCase()) %></div>

    <div>
        <h1><%= Web.esc(p.getNombre()) %></h1>
        <% if (categoria != null) { %>
            <p><a class="chip" href="<%= ctx %>/catalogo?categoria=<%= categoria.getId() %>"><%= Web.esc(categoria.getNombre()) %></a></p>
        <% } %>
        <p><%= Web.esc(p.getDescripcion()) %></p>
        <p class="precio"><%= Web.eur(p.getPrecio()) %></p>

        <% if (p.getStock() <= 0) { %>
            <p class="stock agotado">Producto agotado</p>
        <% } else { %>
            <p class="stock <%= p.getStock() <= 5 ? "bajo" : "" %>"><%= p.getStock() %> unidades disponibles</p>

            <form class="cantidad-form" action="<%= ctx %>/carrito" method="post">
                <input type="hidden" name="accion" value="agregar">
                <input type="hidden" name="idProducto" value="<%= p.getId() %>">
                <input type="hidden" name="volver" value="<%= Web.esc(volver) %>">
                <input type="number" name="cantidad" value="1" min="1" max="<%= p.getStock() %>">
                <button class="boton" type="submit">Añadir al carrito</button>
            </form>
        <% } %>
    </div>
</div>

<%@ include file="_footer.jspf" %>
