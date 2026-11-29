package com.iesbelen.tiendadigital.servlet;

import java.io.IOException;
import java.util.Optional;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.iesbelen.tiendadigital.dao.UsuarioDAO;
import com.iesbelen.tiendadigital.dao.UsuarioDAOImpl;
import com.iesbelen.tiendadigital.model.Usuario;

@WebServlet(name = "usuariosServlet", value = "/tienda/usuarios/*")
public class UsuarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher;

        String pathInfo = request.getPathInfo();

        if (pathInfo == null || "/".equals(pathInfo)) {

            UsuarioDAO usuDAO = new UsuarioDAOImpl();
            request.setAttribute("listaUsuarios", usuDAO.getAll());

            dispatcher = request.getRequestDispatcher(
                    "/WEB-INF/jsp/usuarios/usuarios.jsp");

        } else {
            pathInfo = pathInfo.replaceAll("/$", "");

            String[] pathParts = pathInfo.split("/");

            if (pathParts.length == 2 && "crear".equals(pathParts[1])) {

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/usuarios/crear-usuario.jsp");

            } else if (pathParts.length == 2) {
                UsuarioDAO usuDAO = new UsuarioDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[1]);

                    Optional<Usuario> usuario = usuDAO.find(id);

                    request.setAttribute("usuario", usuario);

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/usuarios/detalle-usuario.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/usuarios/usuarios.jsp");
                }

            } else if (pathParts.length == 3 && "editar".equals(pathParts[1])) {
                UsuarioDAO usuDAO = new UsuarioDAOImpl();

                try {
                    int id = Integer.parseInt(pathParts[2]);

                    request.setAttribute("usuario", usuDAO.find(id));

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/usuarios/editar-usuario.jsp");

                } catch (NumberFormatException nfe) {
                    nfe.printStackTrace();

                    dispatcher = request.getRequestDispatcher(
                            "/WEB-INF/jsp/usuarios/usuarios.jsp");
                }

            } else {

                System.out.println("Opción GET no soportada.");

                dispatcher = request.getRequestDispatcher(
                        "/WEB-INF/jsp/usuarios/usuarios.jsp");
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

            UsuarioDAO usuDAO = new UsuarioDAOImpl();

            String usuario = request.getParameter("usuario");
            String contrasena = request.getParameter("contrasena");
            String rol = request.getParameter("rol");

            Usuario nuevoUsuario = new Usuario();

            nuevoUsuario.setUsuario(usuario);
            nuevoUsuario.setContrasena(contrasena);
            nuevoUsuario.setRol(rol);

            usuDAO.create(nuevoUsuario);

        } else if ("put".equalsIgnoreCase(__method__)) {

            doPut(request, response);

        } else if ("delete".equalsIgnoreCase(__method__)) {

            doDelete(request, response);

        } else {

            System.out.println("Opción POST no soportada.");
        }

        response.sendRedirect(request.getContextPath() + "/tienda/usuarios");
    }
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        UsuarioDAO usuDAO = new UsuarioDAOImpl();

        String codigo = request.getParameter("codigo");
        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");
        String rol = request.getParameter("rol");

        Usuario usuarioActualizado = new Usuario();

        try {
            int id = Integer.parseInt(codigo);

            usuarioActualizado.setId(id);
            usuarioActualizado.setUsuario(usuario);
            usuarioActualizado.setContrasena(contrasena);
            usuarioActualizado.setRol(rol);

            usuDAO.update(usuarioActualizado);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        UsuarioDAO usuDAO = new UsuarioDAOImpl();

        String codigo = request.getParameter("codigo");

        try {
            int id = Integer.parseInt(codigo);

            usuDAO.delete(id);

        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        }
    }
}
