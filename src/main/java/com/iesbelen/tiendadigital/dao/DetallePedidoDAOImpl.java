
package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.DetallePedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetallePedidoDAOImpl extends AbstractDAOImpl implements DetallePedidoDAO {

    @Override
    public boolean create(DetallePedido detallePedido) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rsGenKeys = null;

        try {
            conn = connectDB();

            String sql = "INSERT INTO detalle_pedido (idPedido, idProducto, cantidad, precioUnitario) VALUES (?, ?, ?, ?)";
            ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            int idx = 1;
            ps.setInt(idx++, detallePedido.getIdPedido());
            ps.setInt(idx++, detallePedido.getIdProducto());
            ps.setInt(idx++, detallePedido.getCantidad());
            ps.setDouble(idx++, detallePedido.getPrecioUnitario());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                rsGenKeys = ps.getGeneratedKeys();

                if (rsGenKeys.next()) {
                    detallePedido.setId(rsGenKeys.getInt(1));
                }

                return true;
            }

            return false;

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rsGenKeys);
        }
    }

    @Override
    public List<DetallePedido> getAll() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            String sql = "SELECT * FROM detalle_pedido";
            ps = conn.prepareStatement(sql);

            rs = ps.executeQuery();

            List<DetallePedido> lista = new ArrayList<>();

            while (rs.next()) {
                DetallePedido detallePedido = new DetallePedido();

                int idx = 1;
                detallePedido.setId(rs.getInt(idx++));
                detallePedido.setIdPedido(rs.getInt(idx++));
                detallePedido.setIdProducto(rs.getInt(idx++));
                detallePedido.setCantidad(rs.getInt(idx++));
                detallePedido.setPrecioUnitario(rs.getDouble(idx++));

                lista.add(detallePedido);
            }

            return lista;

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }
    }

    @Override
    public Optional<DetallePedido> find(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            String sql = "SELECT * FROM detalle_pedido WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                DetallePedido detallePedido = new DetallePedido();

                int idx = 1;
                detallePedido.setId(rs.getInt(idx++));
                detallePedido.setIdPedido(rs.getInt(idx++));
                detallePedido.setIdProducto(rs.getInt(idx++));
                detallePedido.setCantidad(rs.getInt(idx++));
                detallePedido.setPrecioUnitario(rs.getDouble(idx++));

                return Optional.of(detallePedido);
            }

            return Optional.empty();

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }
    }

    @Override
    public boolean update(DetallePedido detallePedido) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = connectDB();

            String sql = "UPDATE detalle_pedido SET idPedido = ?, idProducto = ?, cantidad = ?, precioUnitario = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);

            int idx = 1;
            ps.setInt(idx++, detallePedido.getIdPedido());
            ps.setInt(idx++, detallePedido.getIdProducto());
            ps.setInt(idx++, detallePedido.getCantidad());
            ps.setDouble(idx++, detallePedido.getPrecioUnitario());
            ps.setInt(idx++, detallePedido.getId());

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, null);
        }
    }

    @Override
    public boolean delete(int id) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = connectDB();

            String sql = "DELETE FROM detalle_pedido WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, null);
        }
    }

    @Override
    public List<DetallePedido> getByPedido(int idPedido) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        List<DetallePedido> lista = new ArrayList<>();

        try {
            conn = connectDB();

            ps = conn.prepareStatement("SELECT * FROM detalle_pedido WHERE idPedido = ? ORDER BY id");
            ps.setInt(1, idPedido);

            rs = ps.executeQuery();

            while (rs.next()) {
                DetallePedido d = new DetallePedido();

                int idx = 1;
                d.setId(rs.getInt(idx++));
                d.setIdPedido(rs.getInt(idx++));
                d.setIdProducto(rs.getInt(idx++));
                d.setCantidad(rs.getInt(idx++));
                d.setPrecioUnitario(rs.getDouble(idx++));

                lista.add(d);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return lista;
    }

}
