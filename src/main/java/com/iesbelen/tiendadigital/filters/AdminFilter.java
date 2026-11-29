package com.iesbelen.tiendadigital.filters;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.iesbelen.tiendadigital.model.Usuario;

@WebFilter(filterName = "adminFilter", urlPatterns = {"/tienda", "/tienda/*"})
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession session = request.getSession(false);
        Usuario usuario = session == null ? null : (Usuario) session.getAttribute("usuario");

        if (usuario == null) {
            String destino = "/tienda";
            if ("GET".equalsIgnoreCase(request.getMethod())) {
                String ruta = request.getRequestURI().substring(request.getContextPath().length());
                if (request.getQueryString() != null) {
                    ruta += "?" + request.getQueryString();
                }
                destino = ruta;
            }
            response.sendRedirect(request.getContextPath() + "/login?redirect="
                    + URLEncoder.encode(destino, StandardCharsets.UTF_8));
            return;
        }

        if (!usuario.isAdministrador()) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            request.getRequestDispatcher("/WEB-INF/jsp/front/403.jsp").forward(request, response);
            return;
        }

        chain.doFilter(req, res);
    }
}
