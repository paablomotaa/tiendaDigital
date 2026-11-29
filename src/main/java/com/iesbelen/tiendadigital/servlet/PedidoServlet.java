package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.iesbelen.tiendadigital.dao.PedidoDAO;
import com.iesbelen.tiendadigital.dao.PedidoDAOImpl;
import com.iesbelen.tiendadigital.model.Pedido;

@WebServlet(name = "pedidosServlet", value = "/tienda/pedidos/*")
public class PedidoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher;

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || "/".equals(pathInfo)) {

            PedidoDAO pedDAO = new PedidoDAOImpl();
            request.setAttribute("listaPedidos", pedDAO.getAll());

            dispatcher = request.getRequestDispatcher(
                    "/WEB-INF/jsp/pedidos/pedidos.jsp");

        } else {

            pathInfo = pathInfo.replaceAll("/$", "");

            String[] pathParts = pathInfo.split("/");

            if (pathParts.length == 2 && "crear".equals(pathParts[1])) {
                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/pedidos/crear-pedido.jsp");

            } else if (pathParts.length == 2) {
                PedidoDAO pedDAO = new PedidoDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[1]);

                    Optional<Pedido> pedido = pedDAO.find(id);

                    request.setAttribute("pedido", pedido);

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/pedidos/detalle-pedido.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/pedidos/pedidos.jsp");
                }

            } else if (pathParts.length == 3 && "editar".equals(pathParts[1])) {

                PedidoDAO pedDAO = new PedidoDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[2]);

                    request.setAttribute("pedido", pedDAO.find(id));

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/pedidos/editar-pedido.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/pedidos/pedidos.jsp");
                }

            } else {

                System.out.println("Opción GET no soportada.");

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/pedidos/pedidos.jsp");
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
            PedidoDAO pedDAO = new PedidoDAOImpl();

            String idUsuario = request.getParameter("idUsuario");
            String fecha = request.getParameter("fecha");
            String estado = request.getParameter("estado");
            String total = request.getParameter("total");

            Pedido nuevoPedido = new Pedido();

            nuevoPedido.setIdUsuario(Integer.parseInt(idUsuario));
            nuevoPedido.setFecha(LocalDateTime.parse(fecha));
            nuevoPedido.setEstado(estado);
            nuevoPedido.setTotal(Double.parseDouble(total));

            pedDAO.create(nuevoPedido);

        } else if ("put".equalsIgnoreCase(__method__)) {
            doPut(request, response);

        } else if ("delete".equalsIgnoreCase(__method__)) {
            doDelete(request, response);

        } else {

            System.out.println("Opción POST no soportada.");
        }

        response.sendRedirect(request.getContextPath() + "/tienda/pedidos");
    }
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PedidoDAO pedDAO = new PedidoDAOImpl();

        String codigo = request.getParameter("codigo");
        String idUsuario = request.getParameter("idUsuario");
        String fecha = request.getParameter("fecha");
        String estado = request.getParameter("estado");
        String total = request.getParameter("total");

        Pedido pedido = new Pedido();

        try {
            int id = Integer.parseInt(codigo);

            pedido.setId(id);
            pedido.setIdUsuario(Integer.parseInt(idUsuario));
            pedido.setFecha(LocalDateTime.parse(fecha));
            pedido.setEstado(estado);
            pedido.setTotal(Double.parseDouble(total));

            pedDAO.update(pedido);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PedidoDAO pedDAO = new PedidoDAOImpl();

        String codigo = request.getParameter("codigo");

        try {
            int id = Integer.parseInt(codigo);

            pedDAO.delete(id);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
}
