package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.DetallePedido;
import com.iesbelen.tiendadigital.model.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoDAO {
    public boolean create(Pedido pedido);
    public List<Pedido> getAll();
    public Optional<Pedido> find(int id);
    public boolean update(Pedido pedido);
    public boolean delete(int id);
    public List<Pedido> getByUsuario(int idUsuario);
    /**
     * Crea el pedido, sus detalles y descuenta el stock en una única transacción.
     * @throws StockInsuficienteException si algún producto no tiene stock suficiente (se hace rollback).
     */
    public boolean crearConDetalles(Pedido pedido, List<DetallePedido> detalles);
}
