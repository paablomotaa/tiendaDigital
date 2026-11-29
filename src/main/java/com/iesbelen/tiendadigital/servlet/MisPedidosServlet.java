package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.iesbelen.tiendadigital.dao.DetallePedidoDAOImpl;
import com.iesbelen.tiendadigital.dao.PedidoDAO;
import com.iesbelen.tiendadigital.dao.PedidoDAOImpl;
import com.iesbelen.tiendadigital.dao.ProductoDAO;
import com.iesbelen.tiendadigital.dao.ProductoDAOImpl;
import com.iesbelen.tiendadigital.model.DetallePedido;
import com.iesbelen.tiendadigital.model.Pedido;
import com.iesbelen.tiendadigital.model.Producto;
import com.iesbelen.tiendadigital.model.Usuario;
import com.iesbelen.tiendadigital.util.Web;

@WebServlet(name = "misPedidosServlet", value = "/mis-pedidos/*")
public class MisPedidosServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuario");

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login?redirect=%2Fmis-pedidos");
            return;
        }

        PedidoDAO pedidoDAO = new PedidoDAOImpl();
        String pathInfo = request.getPathInfo();

        if (pathInfo == null || pathInfo.replaceAll("/$", "").length() <= 1) {
            request.setAttribute("pedidos", pedidoDAO.getByUsuario(usuario.getId()));
            request.getRequestDispatcher("/WEB-INF/jsp/front/mis-pedidos.jsp").forward(request, response);
            return;
        }

        String[] partes = pathInfo.replaceAll("/$", "").split("/");
        int id = partes.length == 2 ? Web.entero(partes[1], -1) : -1;

        Optional<Pedido> pedido = id > 0 ? pedidoDAO.find(id) : Optional.empty();

        if (!pedido.isPresent() || pedido.get().getIdUsuario() != usuario.getId()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        ProductoDAO productoDAO = new ProductoDAOImpl();
        List<DetallePedido> detalles = new DetallePedidoDAOImpl().getByPedido(id);
        List<String> nombres = new ArrayList<>();
        for (DetallePedido d : detalles) {
            Optional<Producto> p = productoDAO.find(d.getIdProducto());
            nombres.add(p.isPresent() ? p.get().getNombre() : "Producto #" + d.getIdProducto());
        }

        request.setAttribute("pedido", pedido.get());
        request.setAttribute("detalles", detalles);
        request.setAttribute("nombres", nombres);
        request.getRequestDispatcher("/WEB-INF/jsp/front/pedido.jsp").forward(request, response);
    }
}
