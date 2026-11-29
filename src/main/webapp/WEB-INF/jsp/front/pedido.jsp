<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.iesbelen.tiendadigital.model.Pedido" %>
<%@ page import="com.iesbelen.tiendadigital.model.DetallePedido" %>
<%
    Pedido pedido = (Pedido) request.getAttribute("pedido");
    List<DetallePedido> detalles = (List<DetallePedido>) request.getAttribute("detalles");
    List<String> nombres = (List<String>) request.getAttribute("nombres");
    String titulo = "Pedido #" + pedido.getId();
%>
<%@ include file="_header.jspf" %>

<p><a href="<%= ctx %>/mis-pedidos">← Mis pedidos</a></p>

<h1>Pedido #<%= pedido.getId() %></h1>

<div class="panel">
    <p>
        Fecha: <strong><%= Web.fecha(pedido.getFecha()) %></strong> ·
        Estado: <span class="estado <%= Web.esc(pedido.getEstado()) %>"><%= Web.esc(pedido.getEstado()) %></span>
    </p>

    <div class="tabla-scroll">
    <table class="tabla">
        <thead>
            <tr><th>Producto</th><th class="num">Precio unitario</th><th class="num">Cantidad</th><th class="num">Subtotal</th></tr>
        </thead>
        <tbody>
        <% for (int i = 0; i < detalles.size(); i++) {
               DetallePedido d = detalles.get(i); %>
            <tr>
                <td><%= Web.esc(nombres.get(i)) %></td>
                <td class="num"><%= Web.eur(d.getPrecioUnitario()) %></td>
                <td class="num"><%= d.getCantidad() %></td>
                <td class="num"><%= Web.eur(d.getPrecioUnitario() * d.getCantidad()) %></td>
            </tr>
        <% } %>
        </tbody>
    </table>
    </div>

    <div class="resumen">
        <span>Total:</span>
        <span class="total"><%= Web.eur(pedido.getTotal()) %></span>
    </div>
</div>

<%@ include file="_footer.jspf" %>
