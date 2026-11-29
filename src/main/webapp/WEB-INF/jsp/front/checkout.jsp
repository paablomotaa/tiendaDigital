<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.iesbelen.tiendadigital.model.LineaCarrito" %>
<% String titulo = "Finalizar compra"; %>
<%@ include file="_header.jspf" %>
<%
    List<LineaCarrito> lineas = (List<LineaCarrito>) request.getAttribute("lineas");
    double total = (Double) request.getAttribute("total");
%>

<h1>Finalizar compra</h1>

<div class="panel">
    <p>Pedido a nombre de <strong><%= Web.esc(usuarioSesion.getUsuario()) %></strong>. Revisa el resumen antes de confirmar.</p>

    <div class="tabla-scroll">
    <table class="tabla">
        <thead>
            <tr><th>Producto</th><th class="num">Precio</th><th class="num">Cantidad</th><th class="num">Subtotal</th></tr>
        </thead>
        <tbody>
        <% for (LineaCarrito l : lineas) { %>
            <tr>
                <td><%= Web.esc(l.getProducto().getNombre()) %></td>
                <td class="num"><%= Web.eur(l.getProducto().getPrecio()) %></td>
                <td class="num"><%= l.getCantidad() %></td>
                <td class="num"><%= Web.eur(l.getSubtotal()) %></td>
            </tr>
        <% } %>
        </tbody>
    </table>
    </div>

    <div class="resumen">
        <span>Total a pagar:</span>
        <span class="total"><%= Web.eur(total) %></span>
    </div>

    <form class="acciones" style="justify-content:flex-end" action="<%= ctx %>/checkout" method="post">
        <a class="boton secundario" href="<%= ctx %>/carrito">Volver al carrito</a>
        <button class="boton" type="submit">Confirmar pedido</button>
    </form>
</div>

<%@ include file="_footer.jspf" %>
