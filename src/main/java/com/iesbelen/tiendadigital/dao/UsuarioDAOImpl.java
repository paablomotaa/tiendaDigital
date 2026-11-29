package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioDAOImpl extends AbstractDAOImpl implements UsuarioDAO {

    @Override
    public boolean create(Usuario usuario) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rsGenKeys = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "INSERT INTO usuario (usuario, contrasena, rol) VALUES (?,?,?)",
                    PreparedStatement.RETURN_GENERATED_KEYS
            );

            int idx = 1;
            ps.setString(idx++, usuario.getUsuario());
            ps.setString(idx++, usuario.getContrasena());
            ps.setString(idx, usuario.getRol());

            int rows = ps.executeUpdate();

            if (rows == 0)
                return false;

            rsGenKeys = ps.getGeneratedKeys();

            if (rsGenKeys.next()) {
                usuario.setId(rsGenKeys.getInt(1));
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
    public List<Usuario> getAll() {
        Connection conn = null;
        Statement s = null;
        ResultSet rs = null;

        List<Usuario> listaUsuarios = new ArrayList<>();

        try {
            conn = connectDB();

            s = conn.createStatement();

            rs = s.executeQuery("SELECT * FROM usuario");

            while (rs.next()) {
                Usuario usuario = new Usuario();

                int idx = 1;
                usuario.setId(rs.getInt(idx++));
                usuario.setUsuario(rs.getString(idx++));
                usuario.setContrasena(rs.getString(idx++));
                usuario.setRol(rs.getString(idx++));

                listaUsuarios.add(usuario);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, s, rs);
        }

        return listaUsuarios;
    }

    @Override
    public Optional<Usuario> find(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "SELECT * FROM usuario WHERE id = ?"
            );

            int idx = 1;
            ps.setInt(idx, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                Usuario usuario = new Usuario();

                idx = 1;
                usuario.setId(rs.getInt(idx++));
                usuario.setUsuario(rs.getString(idx++));
                usuario.setContrasena(rs.getString(idx++));
                usuario.setRol(rs.getString(idx++));

                return Optional.of(usuario);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return Optional.empty();
    }

    @Override
    public boolean update(Usuario usuario) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "UPDATE usuario SET usuario = ?, contrasena = ?, rol = ? WHERE id = ?"
            );

            int idx = 1;
            ps.setString(idx++, usuario.getUsuario());
            ps.setString(idx++, usuario.getContrasena());
            ps.setString(idx++, usuario.getRol());
            ps.setInt(idx, usuario.getId());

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
                    "DELETE FROM usuario WHERE id = ?"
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

    @Override
    public Optional<Usuario> findByUsuario(String nombreUsuario) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement("SELECT * FROM usuario WHERE usuario = ?");
            ps.setString(1, nombreUsuario);

            rs = ps.executeQuery();

            if (rs.next()) {
                Usuario usuario = new Usuario();

                int idx = 1;
                usuario.setId(rs.getInt(idx++));
                usuario.setUsuario(rs.getString(idx++));
                usuario.setContrasena(rs.getString(idx++));
                usuario.setRol(rs.getString(idx++));

                return Optional.of(usuario);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return Optional.empty();
    }

}
