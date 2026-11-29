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
import com.iesbelen.tiendadigital.model.Categoria;

@WebServlet(name = "categoriasServlet", value = "/tienda/categorias/*")
public class CategoriaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher;

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || "/".equals(pathInfo)) {

            CategoriaDAO catDAO = new CategoriaDAOImpl();

            request.setAttribute("listaCategorias", catDAO.getAll());

            dispatcher = request.getRequestDispatcher(
                    "/WEB-INF/jsp/categorias/categorias.jsp");

        } else {

            pathInfo = pathInfo.replaceAll("/$", "");

            String[] pathParts = pathInfo.split("/");

            if (pathParts.length == 2 && "crear".equals(pathParts[1])) {

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/categorias/crear-categoria.jsp");

            } else if (pathParts.length == 2) {


                CategoriaDAO catDAO = new CategoriaDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[1]);

                    Optional<Categoria> categoria = catDAO.find(id);

                    request.setAttribute("categoria", categoria);

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/categorias/detalle-categoria.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/categorias/categorias.jsp");
                }

            } else if (pathParts.length == 3 && "editar".equals(pathParts[1])) {

                CategoriaDAO catDAO = new CategoriaDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[2]);

                    request.setAttribute("categoria", catDAO.find(id));

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/categorias/editar-categoria.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/categorias/categorias.jsp");
                }

            } else {

                System.out.println("Opción GET no soportada.");

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/categorias/categorias.jsp");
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

            CategoriaDAO catDAO = new CategoriaDAOImpl();

            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");

            Categoria nuevaCategoria = new Categoria();

            nuevaCategoria.setNombre(nombre);
            nuevaCategoria.setDescripcion(descripcion);

            catDAO.create(nuevaCategoria);

        } else if ("put".equalsIgnoreCase(__method__)) {

            doPut(request, response);

        } else if ("delete".equalsIgnoreCase(__method__)) {

            doDelete(request, response);

        } else {

            System.out.println("Opción POST no soportada.");
        }

        response.sendRedirect(request.getContextPath() + "/tienda/categorias");
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CategoriaDAO catDAO = new CategoriaDAOImpl();

        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        Categoria categoria = new Categoria();

        try {
            int id = Integer.parseInt(codigo);

            categoria.setId(id);
            categoria.setNombre(nombre);
            categoria.setDescripcion(descripcion);

            catDAO.update(categoria);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        CategoriaDAO catDAO = new CategoriaDAOImpl();

        String codigo = request.getParameter("codigo");

        try {
            int id = Integer.parseInt(codigo);

            catDAO.delete(id);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
}
