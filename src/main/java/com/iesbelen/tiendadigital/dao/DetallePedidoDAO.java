package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.DetallePedido;
import java.util.List;
import java.util.Optional;

public interface DetallePedidoDAO {
    public boolean create(DetallePedido detallePedido);
    public List<DetallePedido> getAll();
    public Optional<DetallePedido> find(int id);
    public boolean update(DetallePedido detallePedido);
    public boolean delete(int id);
    public List<DetallePedido> getByPedido(int idPedido);
}
