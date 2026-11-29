
package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.DetallePedido;
import com.iesbelen.tiendadigital.model.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PedidoDAOImpl extends AbstractDAOImpl implements PedidoDAO {

    @Override
    public boolean create(Pedido pedido) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rsGenKeys = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "INSERT INTO pedido (idUsuario, fecha, estado, total) VALUES (?,?,?,?)",
                    PreparedStatement.RETURN_GENERATED_KEYS
            );

            int idx = 1;
            ps.setInt(idx++, pedido.getIdUsuario());
            ps.setTimestamp(idx++, Timestamp.valueOf(pedido.getFecha()));
            ps.setString(idx++, pedido.getEstado());
            ps.setDouble(idx, pedido.getTotal());

            int rows = ps.executeUpdate();

            if (rows == 0)
                return false;

            rsGenKeys = ps.getGeneratedKeys();

            if (rsGenKeys.next()) {
                pedido.setId(rsGenKeys.getInt(1));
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
    public List<Pedido> getAll() {
        Connection conn = null;
        Statement s = null;
        ResultSet rs = null;

        List<Pedido> listaPedidos = new ArrayList<>();

        try {
            conn = connectDB();

            s = conn.createStatement();

            rs = s.executeQuery("SELECT * FROM pedido");

            while (rs.next()) {
                Pedido pedido = new Pedido();

                int idx = 1;
                pedido.setId(rs.getInt(idx++));
                pedido.setIdUsuario(rs.getInt(idx++));
                pedido.setFecha(rs.getTimestamp(idx++).toLocalDateTime());
                pedido.setEstado(rs.getString(idx++));
                pedido.setTotal(rs.getDouble(idx++));

                listaPedidos.add(pedido);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, s, rs);
        }

        return listaPedidos;
    }

    @Override
    public Optional<Pedido> find(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "SELECT * FROM pedido WHERE id = ?"
            );

            int idx = 1;
            ps.setInt(idx, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                Pedido pedido = new Pedido();

                idx = 1;
                pedido.setId(rs.getInt(idx++));
                pedido.setIdUsuario(rs.getInt(idx++));
                pedido.setFecha(rs.getTimestamp(idx++).toLocalDateTime());
                pedido.setEstado(rs.getString(idx++));
                pedido.setTotal(rs.getDouble(idx++));

                return Optional.of(pedido);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return Optional.empty();
    }

    @Override
    public boolean update(Pedido pedido) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = connectDB();

            ps = conn.prepareStatement(
                    "UPDATE pedido SET idUsuario = ?, fecha = ?, estado = ?, total = ? WHERE id = ?"
            );

            int idx = 1;
            ps.setInt(idx++, pedido.getIdUsuario());
            ps.setTimestamp(idx++, Timestamp.valueOf(pedido.getFecha()));
            ps.setString(idx++, pedido.getEstado());
            ps.setDouble(idx++, pedido.getTotal());
            ps.setInt(idx, pedido.getId());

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
                    "DELETE FROM pedido WHERE id = ?"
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
    public List<Pedido> getByUsuario(int idUsuario) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        List<Pedido> lista = new ArrayList<>();

        try {
            conn = connectDB();

            ps = conn.prepareStatement("SELECT * FROM pedido WHERE idUsuario = ? ORDER BY fecha DESC, id DESC");
            ps.setInt(1, idUsuario);

            rs = ps.executeQuery();

            while (rs.next()) {
                Pedido pedido = new Pedido();

                int idx = 1;
                pedido.setId(rs.getInt(idx++));
                pedido.setIdUsuario(rs.getInt(idx++));
                pedido.setFecha(rs.getTimestamp(idx++).toLocalDateTime());
                pedido.setEstado(rs.getString(idx++));
                pedido.setTotal(rs.getDouble(idx++));

                lista.add(pedido);
            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            closeDb(conn, ps, rs);
        }

        return lista;
    }

    @Override
    public boolean crearConDetalles(Pedido pedido, List<DetallePedido> detalles) {
        Connection conn = null;
        PreparedStatement psPedido = null;
        PreparedStatement psDetalle = null;
        PreparedStatement psStock = null;
        ResultSet rsGenKeys = null;

        try {
            conn = connectDB();
            conn.setAutoCommit(false);

            psPedido = conn.prepareStatement(
                    "INSERT INTO pedido (idUsuario, fecha, estado, total) VALUES (?,?,?,?)",
                    PreparedStatement.RETURN_GENERATED_KEYS
            );
            psPedido.setInt(1, pedido.getIdUsuario());
            psPedido.setTimestamp(2, Timestamp.valueOf(pedido.getFecha()));
            psPedido.setString(3, pedido.getEstado());
            psPedido.setDouble(4, pedido.getTotal());

            if (psPedido.executeUpdate() == 0) {
                conn.rollback();
                return false;
            }

            rsGenKeys = psPedido.getGeneratedKeys();
            if (!rsGenKeys.next()) {
                conn.rollback();
                return false;
            }
            pedido.setId(rsGenKeys.getInt(1));

            psDetalle = conn.prepareStatement(
                    "INSERT INTO detalle_pedido (idPedido, idProducto, cantidad, precioUnitario) VALUES (?,?,?,?)"
            );
            psStock = conn.prepareStatement(
                    "UPDATE producto SET stock = stock - ? WHERE id = ? AND stock >= ?"
            );

            for (DetallePedido d : detalles) {
                psStock.setInt(1, d.getCantidad());
                psStock.setInt(2, d.getIdProducto());
                psStock.setInt(3, d.getCantidad());

                if (psStock.executeUpdate() == 0) {
                    conn.rollback();
                    throw new StockInsuficienteException(d.getIdProducto());
                }

                psDetalle.setInt(1, pedido.getId());
                psDetalle.setInt(2, d.getIdProducto());
                psDetalle.setInt(3, d.getCantidad());
                psDetalle.setDouble(4, d.getPrecioUnitario());
                psDetalle.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException | ClassNotFoundException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw new RuntimeException(e);
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (psDetalle != null) {
                try { psDetalle.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (psStock != null) {
                try { psStock.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            closeDb(conn, psPedido, rsGenKeys);
        }
    }

}
