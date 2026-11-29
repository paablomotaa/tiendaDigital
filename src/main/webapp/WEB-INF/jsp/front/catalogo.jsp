<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.iesbelen.tiendadigital.model.Producto" %>
<%@ page import="com.iesbelen.tiendadigital.model.Categoria" %>
<% String titulo = "Catálogo"; %>
<%@ include file="_header.jspf" %>
<%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    List<Categoria> categorias = (List<Categoria>) request.getAttribute("categorias");
    int idCategoria = (Integer) request.getAttribute("idCategoria");
    String q = (String) request.getAttribute("q");
    String volver = (String) request.getAttribute("volver");
%>

<section class="hero">
    <h1>Tecnología al mejor precio</h1>
    <p>Informática, móviles y audio con envío rápido.</p>
</section>

<div class="filtros">
    <a class="chip <%= idCategoria == 0 ? "activo" : "" %>" href="<%= ctx %>/catalogo">Todas</a>
    <% for (Categoria c : categorias) { %>
        <a class="chip <%= idCategoria == c.getId() ? "activo" : "" %>"
           href="<%= ctx %>/catalogo?categoria=<%= c.getId() %>"><%= Web.esc(c.getNombre()) %></a>
    <% } %>

    <form class="buscador" action="<%= ctx %>/catalogo" method="get">
        <% if (idCategoria > 0) { %><input type="hidden" name="categoria" value="<%= idCategoria %>"><% } %>
        <input type="search" name="q" placeholder="Buscar productos…" value="<%= Web.esc(q) %>">
        <button class="boton pequeno" type="submit">Buscar</button>
    </form>
</div>

<% if (productos.isEmpty()) { %>
    <div class="panel vacio">No se han encontrado productos.</div>
<% } else { %>
<div class="grid">
    <% for (Producto p : productos) {
           String ini = p.getNombre() == null || p.getNombre().isEmpty() ? "?" : p.getNombre().substring(0, 1).toUpperCase();
    %>
    <article class="tarjeta">
        <div class="imagen cat-<%= p.getIdCategoria() % 6 %>"><%= Web.esc(ini) %></div>
        <div class="cuerpo">
            <h3><a href="<%= ctx %>/catalogo/<%= p.getId() %>"><%= Web.esc(p.getNombre()) %></a></h3>
            <div class="desc"><%= Web.esc(p.getDescripcion()) %></div>
            <div class="precio"><%= Web.eur(p.getPrecio()) %></div>
            <% if (p.getStock() <= 0) { %>
                <div class="stock agotado">Agotado</div>
            <% } else if (p.getStock() <= 5) { %>
                <div class="stock bajo">¡Quedan solo <%= p.getStock() %>!</div>
            <% } else { %>
                <div class="stock">En stock</div>
            <% } %>

            <form action="<%= ctx %>/carrito" method="post">
                <input type="hidden" name="accion" value="agregar">
                <input type="hidden" name="idProducto" value="<%= p.getId() %>">
                <input type="hidden" name="cantidad" value="1">
                <input type="hidden" name="volver" value="<%= Web.esc(volver) %>">
                <button class="boton" type="submit" <%= p.getStock() <= 0 ? "disabled" : "" %>>Añadir al carrito</button>
            </form>
        </div>
    </article>
    <% } %>
</div>
<% } %>

<%@ include file="_footer.jspf" %>
