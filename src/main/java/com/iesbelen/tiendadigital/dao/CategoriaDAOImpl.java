package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CategoriaDAOImpl extends AbstractDAOImpl implements CategoriaDAO{
    @Override
    public boolean create(Categoria categoria) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        ResultSet rsGenKeys = null;
        try {
            conn = connectDB();

            ps = conn.prepareStatement("INSERT INTO categoria (nombre, descripcion) VALUES (?,?)", PreparedStatement.RETURN_GENERATED_KEYS);

            int idx = 1;
            ps.setString(idx++, categoria.getNombre());
            ps.setString(idx,categoria.getDescripcion());
            int rows = ps.executeUpdate();
            if(rows == 0)
                return false;

            rsGenKeys = ps.getGeneratedKeys();
            if(rsGenKeys.next()) {
                categoria.setId(rsGenKeys.getInt(1));
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }
        return false;
    }

        @Override
    public List<Categoria> getAll() {
        Connection conn = null;
        Statement s = null;
        ResultSet rs = null;

        List<Categoria> listaCategoria = new ArrayList<>();

        try {
            conn = connectDB();

            s = conn.createStatement();

            rs = s.executeQuery("SELECT * FROM categoria");

            while(rs.next())
            {
                Categoria categoria = new Categoria();
                int idx = 1;
                categoria.setId(rs.getInt(idx++));
                categoria.setNombre(rs.getString(idx++));
                categoria.setDescripcion(rs.getString(idx++));
                listaCategoria.add(categoria);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, s, rs);
        }

        return listaCategoria;
    }

    @Override
    public Optional<Categoria> find(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = connectDB();

            ps = conn.prepareStatement("SELECT * FROM categoria WHERE idCategoria = ?");

            int idx = 1;
            ps.setInt(idx, id);

            rs = ps.executeQuery();

            if(rs.next())
            {
                Categoria categoria = new Categoria();
                idx = 1;
                categoria.setId(rs.getInt(idx++));
                categoria.setNombre(rs.getString(idx++));
                categoria.setDescripcion(rs.getString(idx++));

                return Optional.of(categoria);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }
        return Optional.empty();
    }

    @Override
    public boolean update(Categoria categoria) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement("UPDATE categoria SET nombre = ?, descripcion = ? WHERE idCategoria = ?");
            int idx = 1;
            ps.setString(idx++, categoria.getNombre());
            ps.setString(idx++, categoria.getDescripcion());
            ps.setInt(idx++, categoria.getId());

            int rows = ps.executeUpdate();

            if(rows == 0)
                return false;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

            return true;
    }

    @Override
    public boolean delete(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement("DELETE FROM categoria WHERE idCategoria = ?");
            int idx = 1;
            ps.setInt(idx,id);

            int rows = ps.executeUpdate();

            if(rows == 0)
                return false;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return true;
    }
}
