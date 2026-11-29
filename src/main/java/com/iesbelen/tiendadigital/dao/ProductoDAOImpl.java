package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductoDAOImpl extends AbstractDAOImpl implements ProductoDAO {

    @Override
    public boolean create(Producto producto) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rsGenKeys = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "INSERT INTO producto (nombre, descripcion, idcategoria, stock, precio) VALUES (?,?,?,?,?)",
                    PreparedStatement.RETURN_GENERATED_KEYS
            );

            int idx = 1;
            ps.setString(idx++, producto.getNombre());
            ps.setString(idx++, producto.getDescripcion());
            ps.setInt(idx++, producto.getIdCategoria());
            ps.setInt(idx++, producto.getStock());
            ps.setDouble(idx, producto.getPrecio());

            int rows = ps.executeUpdate();

            if (rows == 0)
                return false;

            rsGenKeys = ps.getGeneratedKeys();

            if (rsGenKeys.next()) {
                producto.setId(rsGenKeys.getInt(1));
                return true;
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rsGenKeys);
        }

        return false;
    }

    @Override
    public List<Producto> getAll() {
        Connection conn = null;
        Statement s = null;
        ResultSet rs = null;

        List<Producto> listaProductos = new ArrayList<>();

        try {
            conn = connectDB();

            s = conn.createStatement();

            rs = s.executeQuery("SELECT * FROM producto");

            while (rs.next()) {
                Producto producto = new Producto();

                int idx = 1;
                producto.setId(rs.getInt(idx++));
                producto.setNombre(rs.getString(idx++));
                producto.setDescripcion(rs.getString(idx++));
                producto.setIdCategoria(rs.getInt(idx++));
                producto.setStock(rs.getInt(idx++));
                producto.setPrecio(rs.getDouble(idx++));

                listaProductos.add(producto);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, s, rs);
        }

        return listaProductos;
    }

    @Override
    public Optional<Producto> find(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "SELECT * FROM producto WHERE id = ?"
            );

            int idx = 1;
            ps.setInt(idx, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                Producto producto = new Producto();

                idx = 1;
                producto.setId(rs.getInt(idx++));
                producto.setNombre(rs.getString(idx++));
                producto.setDescripcion(rs.getString(idx++));
                producto.setIdCategoria(rs.getInt(idx++));
                producto.setStock(rs.getInt(idx++));
                producto.setPrecio(rs.getDouble(idx++));

                return Optional.of(producto);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return Optional.empty();
    }

    @Override
    public boolean update(Producto producto) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "UPDATE producto SET nombre = ?, descripcion = ?, idcategoria = ?, stock = ?, precio = ? WHERE id = ?"
            );

            int idx = 1;
            ps.setString(idx++, producto.getNombre());
            ps.setString(idx++, producto.getDescripcion());
            ps.setInt(idx++, producto.getIdCategoria());
            ps.setInt(idx++, producto.getStock());
            ps.setDouble(idx++, producto.getPrecio());
            ps.setInt(idx, producto.getId());

            int rows = ps.executeUpdate();

            if (rows == 0)
                return false;

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, null);
        }

        return true;
    }

    @Override
    public boolean delete(int id) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "DELETE FROM producto WHERE id = ?"
            );

            int idx = 1;
            ps.setInt(idx, id);

            int rows = ps.executeUpdate();

            if (rows == 0)
                return false;

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, null);
        }

        return true;
    }
}
