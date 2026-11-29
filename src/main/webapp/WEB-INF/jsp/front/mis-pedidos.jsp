<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.iesbelen.tiendadigital.model.Pedido" %>
<% String titulo = "Mis pedidos"; %>
<%@ include file="_header.jspf" %>
<%
    List<Pedido> pedidos = (List<Pedido>) request.getAttribute("pedidos");
%>

<h1>Mis pedidos</h1>

<% if (pedidos.isEmpty()) { %>
    <div class="panel vacio">
        <p>Todavía no has realizado ningún pedido.</p>
        <a class="boton" href="<%= ctx %>/catalogo">Ir al catálogo</a>
    </div>
<% } else { %>
<div class="panel tabla-scroll">
    <table class="tabla">
        <thead>
            <tr><th>Nº pedido</th><th>Fecha</th><th>Estado</th><th class="num">Total</th><th></th></tr>
        </thead>
        <tbody>
        <% for (Pedido p : pedidos) { %>
            <tr>
                <td>#<%= p.getId() %></td>
                <td><%= Web.fecha(p.getFecha()) %></td>
                <td><span class="estado <%= Web.esc(p.getEstado()) %>"><%= Web.esc(p.getEstado()) %></span></td>
                <td class="num"><%= Web.eur(p.getTotal()) %></td>
                <td><a class="boton pequeno" href="<%= ctx %>/mis-pedidos/<%= p.getId() %>">Ver</a></td>
            </tr>
        <% } %>
        </tbody>
    </table>
</div>
<% } %>

<%@ include file="_footer.jspf" %>
