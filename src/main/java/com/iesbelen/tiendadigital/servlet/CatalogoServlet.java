package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.iesbelen.tiendadigital.dao.CategoriaDAO;
import com.iesbelen.tiendadigital.dao.CategoriaDAOImpl;
import com.iesbelen.tiendadigital.dao.ProductoDAO;
import com.iesbelen.tiendadigital.dao.ProductoDAOImpl;
import com.iesbelen.tiendadigital.model.Categoria;
import com.iesbelen.tiendadigital.model.Producto;
import com.iesbelen.tiendadigital.util.Web;

@WebServlet(name = "catalogoServlet", value = "/catalogo/*")
public class CatalogoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        ProductoDAO productoDAO = new ProductoDAOImpl();
        CategoriaDAO categoriaDAO = new CategoriaDAOImpl();

        String pathInfo = request.getPathInfo();

        if (pathInfo != null && pathInfo.replaceAll("/$", "").length() > 1) {

            String[] partes = pathInfo.replaceAll("/$", "").split("/");
            int id = partes.length == 2 ? Web.entero(partes[1], -1) : -1;

            Optional<Producto> producto = id > 0 ? productoDAO.find(id) : Optional.empty();

            if (!producto.isPresent()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            request.setAttribute("volver", "/catalogo/" + id);
            request.setAttribute("producto", producto.get());
            request.setAttribute("categoria", categoriaDAO.find(producto.get().getIdCategoria()).orElse(null));
            request.getRequestDispatcher("/WEB-INF/jsp/front/producto.jsp").forward(request, response);
            return;
        }

        int idCategoria = Web.entero(request.getParameter("categoria"), 0);
        String q = request.getParameter("q");
        String busqueda = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);

        List<Producto> filtrados = new ArrayList<>();
        for (Producto p : productoDAO.getAll()) {
            if (idCategoria > 0 && p.getIdCategoria() != idCategoria) {
                continue;
            }
            if (!busqueda.isEmpty()) {
                String texto = (p.getNombre() + " " + (p.getDescripcion() == null ? "" : p.getDescripcion()))
                        .toLowerCase(Locale.ROOT);
                if (!texto.contains(busqueda)) {
                    continue;
                }
            }
            filtrados.add(p);
        }

        List<Categoria> categorias = categoriaDAO.getAll();

        String query = request.getQueryString();
        request.setAttribute("volver", "/catalogo" + (query == null || query.isEmpty() ? "" : "?" + query));
        request.setAttribute("productos", filtrados);
        request.setAttribute("categorias", categorias);
        request.setAttribute("idCategoria", idCategoria);
        request.setAttribute("q", q == null ? "" : q.trim());
        request.getRequestDispatcher("/WEB-INF/jsp/front/catalogo.jsp").forward(request, response);
    }
}
