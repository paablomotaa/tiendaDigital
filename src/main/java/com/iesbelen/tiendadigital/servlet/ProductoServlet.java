package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.Optional;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.iesbelen.tiendadigital.dao.CategoriaDAO;
import com.iesbelen.tiendadigital.dao.CategoriaDAOImpl;
import com.iesbelen.tiendadigital.dao.ProductoDAO;
import com.iesbelen.tiendadigital.dao.ProductoDAOImpl;
import com.iesbelen.tiendadigital.model.Producto;

@WebServlet(name = "productosServlet", value = "/tienda/productos/*")
public class ProductoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher;

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || "/".equals(pathInfo)) {

            ProductoDAO prodDAO = new ProductoDAOImpl();

            request.setAttribute("listaProductos", prodDAO.getAll());

            dispatcher = request.getRequestDispatcher(
                    "/WEB-INF/jsp/productos/productos.jsp");

        } else {

            pathInfo = pathInfo.replaceAll("/$", "");

            String[] pathParts = pathInfo.split("/");

            if (pathParts.length == 2 && "crear".equals(pathParts[1])) {

                CategoriaDAO catDAO = new CategoriaDAOImpl();
                request.setAttribute("listaCategorias", catDAO.getAll());

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/productos/crear-producto.jsp");

            } else if (pathParts.length == 2) {


                ProductoDAO prodDAO = new ProductoDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[1]);

                    Optional<Producto> producto = prodDAO.find(id);

                    request.setAttribute("producto", producto);

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/productos/detalle-producto.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/productos/productos.jsp");
                }

            } else if (pathParts.length == 3 && "editar".equals(pathParts[1])) {

                ProductoDAO prodDAO = new ProductoDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[2]);

                    request.setAttribute("producto", prodDAO.find(id));

                    CategoriaDAO catDAO = new CategoriaDAOImpl();
                    request.setAttribute("listaCategorias", catDAO.getAll());

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/productos/editar-producto.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/productos/productos.jsp");
                }

            } else {

                System.out.println("Opción GET no soportada.");

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/productos/productos.jsp");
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
            ProductoDAO prodDAO = new ProductoDAOImpl();

            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            String categoria = request.getParameter("categoria");
            String stock = request.getParameter("stock");
            String precio = request.getParameter("precio");

            Producto nuevoProducto = new Producto();

            nuevoProducto.setNombre(nombre);
            nuevoProducto.setDescripcion(descripcion);
            nuevoProducto.setIdCategoria(Integer.parseInt(categoria));
            nuevoProducto.setStock(Integer.parseInt(stock));
            nuevoProducto.setPrecio(Double.parseDouble(precio));

            prodDAO.create(nuevoProducto);

        } else if ("put".equalsIgnoreCase(__method__)) {


            doPut(request, response);

        } else if ("delete".equalsIgnoreCase(__method__)) {


            doDelete(request, response);

        } else {

            System.out.println("Opción POST no soportada.");
        }

        response.sendRedirect(request.getContextPath() + "/tienda/productos");
    }


    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProductoDAO prodDAO = new ProductoDAOImpl();

        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String categoria = request.getParameter("categoria");
        String stock = request.getParameter("stock");
        String precio = request.getParameter("precio");

        Producto producto = new Producto();

        try {
            int id = Integer.parseInt(codigo);

            producto.setId(id);
            producto.setNombre(nombre);
            producto.setDescripcion(descripcion);
            producto.setIdCategoria(Integer.parseInt(categoria));
            producto.setStock(Integer.parseInt(stock));
            producto.setPrecio(Double.parseDouble(precio));

            prodDAO.update(producto);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProductoDAO prodDAO = new ProductoDAOImpl();

        String codigo = request.getParameter("codigo");

        try {
            int id = Integer.parseInt(codigo);

            prodDAO.delete(id);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
}

