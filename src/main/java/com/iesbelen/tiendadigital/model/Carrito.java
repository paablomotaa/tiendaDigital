package com.iesbelen.tiendadigital.model;

import com.iesbelen.tiendadigital.dao.ProductoDAO;

import jakarta.servlet.http.HttpSession;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Carrito implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String ATRIBUTO = "carrito";

    private final Map<Integer, Integer> items = new LinkedHashMap<>();

    public static Carrito de(HttpSession session) {
        Carrito carrito = (Carrito) session.getAttribute(ATRIBUTO);
        if (carrito == null) {
            carrito = new Carrito();
            session.setAttribute(ATRIBUTO, carrito);
        }
        return carrito;
    }

    public void agregar(int idProducto, int cantidad) {
        if (cantidad <= 0) {
            return;
        }
        items.merge(idProducto, cantidad, Integer::sum);
    }

    public void establecer(int idProducto, int cantidad) {
        if (cantidad <= 0) {
            items.remove(idProducto);
        } else {
            items.put(idProducto, cantidad);
        }
    }

    public void quitar(int idProducto) {
        items.remove(idProducto);
    }

    public void vaciar() {
        items.clear();
    }

    public int cantidadDe(int idProducto) {
        return items.getOrDefault(idProducto, 0);
    }

    public Map<Integer, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public boolean isVacio() {
        return items.isEmpty();
    }

    public int getTotalUnidades() {
        int total = 0;
        for (int c : items.values()) {
            total += c;
        }
        return total;
    }

    public List<LineaCarrito> lineas(ProductoDAO productoDAO) {
        List<LineaCarrito> lineas = new ArrayList<>();
        Iterator<Map.Entry<Integer, Integer>> it = items.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Integer> e = it.next();
            Optional<Producto> p = productoDAO.find(e.getKey());
            if (p.isPresent()) {
                lineas.add(new LineaCarrito(p.get(), e.getValue()));
            } else {
                it.remove();
            }
        }
        return lineas;
    }

    public static double total(List<LineaCarrito> lineas) {
        double total = 0;
        for (LineaCarrito l : lineas) {
            total += l.getSubtotal();
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
