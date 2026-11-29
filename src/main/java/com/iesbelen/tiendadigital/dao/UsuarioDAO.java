package com.iesbelen.tiendadigital.dao;

import com.iesbelen.tiendadigital.model.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioDAO {
    public boolean create(Usuario usuario);
    public List<Usuario> getAll();
    public Optional<Usuario> find(int id);
    public boolean update(Usuario usuario);
    public boolean delete(int id);
    public Optional<Usuario> findByUsuario(String nombreUsuario);
}
