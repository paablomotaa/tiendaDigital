package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.iesbelen.tiendadigital.dao.ProductoDAO;
import com.iesbelen.tiendadigital.dao.ProductoDAOImpl;
import com.iesbelen.tiendadigital.model.Carrito;
import com.iesbelen.tiendadigital.model.LineaCarrito;
import com.iesbelen.tiendadigital.model.Producto;
import com.iesbelen.tiendadigital.util.Web;


@WebServlet(name = "carritoServlet", value = "/carrito")
public class CarritoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Carrito carrito = Carrito.de(request.getSession());
        List<LineaCarrito> lineas = carrito.lineas(new ProductoDAOImpl());

        request.setAttribute("lineas", lineas);
        request.setAttribute("total", Carrito.total(lineas));
        request.getRequestDispatcher("/WEB-INF/jsp/front/carrito.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        Carrito carrito = Carrito.de(session);
        ProductoDAO productoDAO = new ProductoDAOImpl();

        String accion = request.getParameter("accion");
        int idProducto = Web.entero(request.getParameter("idProducto"), -1);
        int cantidad = Web.entero(request.getParameter("cantidad"), 1);
        String volver = Web.rutaSegura(request.getParameter("volver"), "/carrito");

        if (accion == null) {
            accion = "";
        }

        switch (accion) {
            case "agregar": {
                Optional<Producto> p = productoDAO.find(idProducto);
                if (!p.isPresent()) {
                    session.setAttribute("flash", "El producto no existe.");
                } else if (p.get().getStock() <= 0) {
                    session.setAttribute("flash", "«" + p.get().getNombre() + "» está agotado.");
                } else {
                    int maximo = p.get().getStock();
                    int nueva = Math.min(carrito.cantidadDe(idProducto) + Math.max(cantidad, 1), maximo);
                    carrito.establecer(idProducto, nueva);
                    session.setAttribute("flash", "«" + p.get().getNombre() + "» añadido al carrito"
                            + (nueva == maximo ? " (máximo disponible en stock)." : "."));
                }
                break;
            }
            case "actualizar": {
                Optional<Producto> p = productoDAO.find(idProducto);
                if (p.isPresent()) {
                    carrito.establecer(idProducto, Math.min(cantidad, p.get().getStock()));
                }
                break;
            }
            case "quitar":
                carrito.quitar(idProducto);
                break;
            case "vaciar":
                carrito.vaciar();
                break;
            default:
                break;
        }

        response.sendRedirect(request.getContextPath() + volver);
    }
}
