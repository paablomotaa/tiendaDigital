package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.Optional;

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

@WebServlet(name = "loginServlet", value = "/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("redirect", request.getParameter("redirect"));
        request.getRequestDispatcher("/WEB-INF/jsp/front/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");
        String redirect = request.getParameter("redirect");

        Optional<Usuario> encontrado = (nombre == null || nombre.trim().isEmpty())
                ? Optional.empty()
                : new UsuarioDAOImpl().findByUsuario(nombre.trim());

        if (!encontrado.isPresent() || contrasena == null
                || !encontrado.get().getContrasena().equals(contrasena)) {

            request.setAttribute("error", "Usuario o contraseña incorrectos.");
            request.setAttribute("usuarioIntroducido", nombre);
            request.setAttribute("redirect", redirect);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            request.getRequestDispatcher("/WEB-INF/jsp/front/login.jsp").forward(request, response);
            return;
        }

        Usuario usuario = encontrado.get();
        usuario.setContrasena(null);

        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute("usuario", usuario);

        String porDefecto = usuario.isAdministrador() ? "/tienda" : "/catalogo";
        response.sendRedirect(request.getContextPath() + Web.rutaSegura(redirect, porDefecto));
    }
}
