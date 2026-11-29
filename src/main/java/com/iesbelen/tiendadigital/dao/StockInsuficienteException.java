package com.iesbelen.tiendadigital.dao;

public class StockInsuficienteException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final int idProducto;

    public StockInsuficienteException(int idProducto) {
        super("Stock insuficiente para el producto " + idProducto);
        this.idProducto = idProducto;
    }

    public int getIdProducto() {
        return idProducto;
    }
}
