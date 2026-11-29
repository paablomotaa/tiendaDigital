package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoDAO {
    public boolean create(Producto producto);
    public List<Producto> getAll();
    public Optional<Producto> find(int id);
    public boolean update(Producto producto);
    public boolean delete(int id);
}
