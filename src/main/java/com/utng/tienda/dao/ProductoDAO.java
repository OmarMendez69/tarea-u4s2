package com.utng.tienda.dao;

import com.utng.tienda.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoDAO {

    int insert(Producto producto);

    List<Producto> findAll();

    Optional<Producto> findByCodigo(String codigo);

    void updateStock(String codigo, int nuevoStock);

    boolean delete(String codigo);
}
