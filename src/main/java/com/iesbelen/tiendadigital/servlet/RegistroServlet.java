package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.iesbelen.tiendadigital.dao.UsuarioDAO;
import com.iesbelen.tiendadigital.dao.UsuarioDAOImpl;
import com.iesbelen.tiendadigital.model.Usuario;
import com.iesbelen.tiendadigital.util.Web;

@WebServlet(name = "registroServlet", value = "/registro")
public class RegistroServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("redirect", request.getParameter("redirect"));
        request.getRequestDispatcher("/WEB-INF/jsp/front/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");
        String repetir = request.getParameter("repetir");
        String redirect = request.getParameter("redirect");

        nombre = nombre == null ? "" : nombre.trim();

        String error = null;
        UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

        if (nombre.length() < 3 || nombre.length() > 45) {
            error = "El nombre de usuario debe tener entre 3 y 45 caracteres.";
        } else if (contrasena == null || contrasena.length() < 4 || contrasena.length() > 128) {
            error = "La contraseña debe tener al menos 4 caracteres.";
        } else if (!contrasena.equals(repetir)) {
            error = "Las contraseñas no coinciden.";
        } else if (usuarioDAO.findByUsuario(nombre).isPresent()) {
            error = "Ese nombre de usuario ya está en uso.";
        }

        if (error != null) {
            request.setAttribute("error", error);
            request.setAttribute("usuarioIntroducido", nombre);
            request.setAttribute("redirect", redirect);
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.getRequestDispatcher("/WEB-INF/jsp/front/registro.jsp").forward(request, response);
            return;
        }

        Usuario nuevo = new Usuario();
        nuevo.setUsuario(nombre);
        nuevo.setContrasena(contrasena);
        nuevo.setRol("cliente");
        usuarioDAO.create(nuevo);

        nuevo.setContrasena(null);
        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("usuario", nuevo);
        session.setAttribute("flash", "¡Bienvenido/a, " + nombre + "! Tu cuenta se ha creado correctamente.");

        response.sendRedirect(request.getContextPath() + Web.rutaSegura(redirect, "/catalogo"));
    }
}
