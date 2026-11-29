package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaDAO {
    public boolean create(Categoria categoria);
    public List<Categoria> getAll();
    public Optional<Categoria> find(int id);
    public boolean update(Categoria categoria);
    public boolean delete(int id);
}