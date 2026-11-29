<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.iesbelen.tiendadigital.model.LineaCarrito" %>
<% String titulo = "Carrito"; %>
<%@ include file="_header.jspf" %>
<%
    List<LineaCarrito> lineas = (List<LineaCarrito>) request.getAttribute("lineas");
    double total = (Double) request.getAttribute("total");
    boolean hayProblemasStock = false;
    for (LineaCarrito l : lineas) {
        if (l.isSinStock()) { hayProblemasStock = true; }
    }
%>

<h1>Tu carrito</h1>

<% if (lineas.isEmpty()) { %>
    <div class="panel vacio">
        <p>Tu carrito está vacío.</p>
        <a class="boton" href="<%= ctx %>/catalogo">Ir al catálogo</a>
    </div>
<% } else { %>

<% if (hayProblemasStock) { %>
    <div class="flash error" style="width:auto;margin:0 0 16px">
        Algún producto supera el stock disponible. Ajusta las cantidades antes de continuar.
    </div>
<% } %>

<div class="panel">
    <div class="tabla-scroll">
    <table class="tabla">
        <thead>
            <tr>
                <th>Producto</th>
                <th class="num">Precio</th>
                <th>Cantidad</th>
                <th class="num">Subtotal</th>
                <th></th>
            </tr>
        </thead>
        <tbody>
        <% for (LineaCarrito l : lineas) { %>
            <tr>
                <td>
                    <a href="<%= ctx %>/catalogo/<%= l.getProducto().getId() %>"><%= Web.esc(l.getProducto().getNombre()) %></a>
                    <% if (l.isSinStock()) { %>
                        <div class="stock agotado">Solo quedan <%= l.getProducto().getStock() %> en stock</div>
                    <% } %>
                </td>
                <td class="num"><%= Web.eur(l.getProducto().getPrecio()) %></td>
                <td>
                    <form class="cantidad-form" action="<%= ctx %>/carrito" method="post">
                        <input type="hidden" name="accion" value="actualizar">
                        <input type="hidden" name="idProducto" value="<%= l.getProducto().getId() %>">
                        <input type="number" name="cantidad" value="<%= l.getCantidad() %>" min="0" max="<%= l.getProducto().getStock() %>">
                        <button class="boton pequeno secundario" type="submit">Actualizar</button>
                    </form>
                </td>
                <td class="num"><%= Web.eur(l.getSubtotal()) %></td>
                <td>
                    <form action="<%= ctx %>/carrito" method="post">
                        <input type="hidden" name="accion" value="quitar">
                        <input type="hidden" name="idProducto" value="<%= l.getProducto().getId() %>">
                        <button class="boton pequeno peligro" type="submit">Quitar</button>
                    </form>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
    </div>

    <div class="resumen">
        <span>Total:</span>
        <span class="total"><%= Web.eur(total) %></span>
    </div>

    <div class="acciones" style="justify-content:flex-end">
        <a class="boton secundario" href="<%= ctx %>/catalogo">Seguir comprando</a>

        <form action="<%= ctx %>/carrito" method="post" onsubmit="return confirm('¿Vaciar el carrito?');">
            <input type="hidden" name="accion" value="vaciar">
            <button class="boton peligro" type="submit">Vaciar carrito</button>
        </form>

        <% if (hayProblemasStock) { %>
            <button class="boton" type="button" disabled>Finalizar compra</button>
        <% } else { %>
            <a class="boton" href="<%= ctx %>/checkout">Finalizar compra</a>
        <% } %>
    </div>
</div>

<% } %>

<%@ include file="_footer.jspf" %>
