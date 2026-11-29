package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.iesbelen.tiendadigital.dao.PedidoDAO;
import com.iesbelen.tiendadigital.dao.PedidoDAOImpl;
import com.iesbelen.tiendadigital.dao.ProductoDAOImpl;
import com.iesbelen.tiendadigital.dao.StockInsuficienteException;
import com.iesbelen.tiendadigital.model.Carrito;
import com.iesbelen.tiendadigital.model.DetallePedido;
import com.iesbelen.tiendadigital.model.LineaCarrito;
import com.iesbelen.tiendadigital.model.Pedido;
import com.iesbelen.tiendadigital.model.Usuario;

@WebServlet(name = "checkoutServlet", value = "/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Carrito carrito = Carrito.de(session);

        if (carrito.isVacio()) {
            session.setAttribute("flash", "Tu carrito está vacío.");
            response.sendRedirect(request.getContextPath() + "/catalogo");
            return;
        }

        if (session.getAttribute("usuario") == null) {
            session.setAttribute("flash", "Para finalizar la compra inicia sesión o crea una cuenta.");
            response.sendRedirect(request.getContextPath() + "/login?redirect=%2Fcheckout");
            return;
        }

        List<LineaCarrito> lineas = carrito.lineas(new ProductoDAOImpl());
        request.setAttribute("lineas", lineas);
        request.setAttribute("total", Carrito.total(lineas));
        request.getRequestDispatcher("/WEB-INF/jsp/front/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuario");

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login?redirect=%2Fcheckout");
            return;
        }

        Carrito carrito = Carrito.de(session);
        List<LineaCarrito> lineas = carrito.lineas(new ProductoDAOImpl());

        if (lineas.isEmpty()) {
            session.setAttribute("flash", "Tu carrito está vacío.");
            response.sendRedirect(request.getContextPath() + "/catalogo");
            return;
        }

        for (LineaCarrito l : lineas) {
            if (l.isSinStock()) {
                session.setAttribute("flash", "No hay stock suficiente de «" + l.getProducto().getNombre()
                        + "» (disponible: " + l.getProducto().getStock() + "). Ajusta la cantidad.");
                response.sendRedirect(request.getContextPath() + "/carrito");
                return;
            }
        }

        Pedido pedido = new Pedido();
        pedido.setIdUsuario(usuario.getId());
        pedido.setFecha(LocalDateTime.now().withNano(0));
        pedido.setEstado("pendiente");
        pedido.setTotal(Carrito.total(lineas));

        List<DetallePedido> detalles = new ArrayList<>();
        for (LineaCarrito l : lineas) {
            DetallePedido d = new DetallePedido();
            d.setIdProducto(l.getProducto().getId());
            d.setCantidad(l.getCantidad());
            d.setPrecioUnitario(l.getProducto().getPrecio());
            detalles.add(d);
        }

        PedidoDAO pedidoDAO = new PedidoDAOImpl();

        try {
            if (!pedidoDAO.crearConDetalles(pedido, detalles)) {
                session.setAttribute("flash", "No se pudo registrar el pedido. Inténtalo de nuevo.");
                response.sendRedirect(request.getContextPath() + "/carrito");
                return;
            }
        } catch (StockInsuficienteException e) {
            session.setAttribute("flash", "Alguno de los productos se ha agotado mientras comprabas. Revisa el carrito.");
            response.sendRedirect(request.getContextPath() + "/carrito");
            return;
        }

        carrito.vaciar();
        session.setAttribute("flash", "¡Pedido realizado correctamente! Gracias por tu compra.");
        response.sendRedirect(request.getContextPath() + "/mis-pedidos/" + pedido.getId());
    }
}
