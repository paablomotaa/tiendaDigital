package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.Optional;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.iesbelen.tiendadigital.dao.DetallePedidoDAO;
import com.iesbelen.tiendadigital.dao.DetallePedidoDAOImpl;
import com.iesbelen.tiendadigital.model.DetallePedido;

@WebServlet(name = "detallePedidosServlet", value = "/tienda/detalle-pedidos/*")
public class DetallePedidoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher;

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || "/".equals(pathInfo)) {

            DetallePedidoDAO detDAO = new DetallePedidoDAOImpl();

            request.setAttribute("listaDetallesPedido", detDAO.getAll());

            dispatcher = request.getRequestDispatcher(
                    "/WEB-INF/jsp/detalle-pedidos/detalle-pedidos.jsp");

        } else {

            pathInfo = pathInfo.replaceAll("/$", "");

            String[] pathParts = pathInfo.split("/");

            if (pathParts.length == 2 && "crear".equals(pathParts[1])) {

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/detalle-pedidos/crear-detalle-pedido.jsp");

            } else if (pathParts.length == 2) {

                DetallePedidoDAO detDAO = new DetallePedidoDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[1]);

                    Optional<DetallePedido> detallePedido = detDAO.find(id);

                    request.setAttribute("detallePedido", detallePedido);

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/detalle-pedidos/detalle-detalle-pedido.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/detalle-pedidos/detalle-pedidos.jsp");
                }

            } else if (pathParts.length == 3 && "editar".equals(pathParts[1])) {

                DetallePedidoDAO detDAO = new DetallePedidoDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[2]);

                    request.setAttribute("detallePedido", detDAO.find(id));

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/detalle-pedidos/editar-detalle-pedido.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/detalle-pedidos/detalle-pedidos.jsp");
                }

            } else {

                System.out.println("Opción GET no soportada.");

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/detalle-pedidos/detalle-pedidos.jsp");
            }
        }

        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String __method__ = request.getParameter("__method__");

        if (__method__ == null) {
            DetallePedidoDAO detDAO = new DetallePedidoDAOImpl();

            String idPedido = request.getParameter("idPedido");
            String idProducto = request.getParameter("idProducto");
            String cantidad = request.getParameter("cantidad");
            String precioUnitario = request.getParameter("precioUnitario");

            DetallePedido nuevoDetalle = new DetallePedido();

            nuevoDetalle.setIdPedido(Integer.parseInt(idPedido));
            nuevoDetalle.setIdProducto(Integer.parseInt(idProducto));
            nuevoDetalle.setCantidad(Integer.parseInt(cantidad));
            nuevoDetalle.setPrecioUnitario(Double.parseDouble(precioUnitario));

            detDAO.create(nuevoDetalle);

        } else if ("put".equalsIgnoreCase(__method__)) {
            doPut(request, response);

        } else if ("delete".equalsIgnoreCase(__method__)) {
            doDelete(request, response);

        } else {

            System.out.println("Opción POST no soportada.");
        }

        response.sendRedirect(request.getContextPath() + "/tienda/detalle-pedidos");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DetallePedidoDAO detDAO = new DetallePedidoDAOImpl();

        String codigo = request.getParameter("codigo");
        String idPedido = request.getParameter("idPedido");
        String idProducto = request.getParameter("idProducto");
        String cantidad = request.getParameter("cantidad");
        String precioUnitario = request.getParameter("precioUnitario");

        DetallePedido detallePedido = new DetallePedido();

        try {
            int id = Integer.parseInt(codigo);

            detallePedido.setId(id);
            detallePedido.setIdPedido(Integer.parseInt(idPedido));
            detallePedido.setIdProducto(Integer.parseInt(idProducto));
            detallePedido.setCantidad(Integer.parseInt(cantidad));
            detallePedido.setPrecioUnitario(Double.parseDouble(precioUnitario));

            detDAO.update(detallePedido);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DetallePedidoDAO detDAO = new DetallePedidoDAOImpl();

        String codigo = request.getParameter("codigo");

        try {
            int id = Integer.parseInt(codigo);

            detDAO.delete(id);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
}
