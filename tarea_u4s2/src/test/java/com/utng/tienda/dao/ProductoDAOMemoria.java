package com.utng.tienda.dao;

import com.utng.tienda.model.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Doble de prueba (stub) de ProductoDAO que almacena los productos
 * en memoria usando un ArrayList, sin necesidad de base de datos.
 * Se usa unicamente en la suite de pruebas.
 */
public class ProductoDAOMemoria implements ProductoDAO {

    private final List<Producto> almacen = new ArrayList<>();
    private int siguienteId = 1;

    @Override
    public int insert(Producto producto) {
        producto.setId(siguienteId);
        almacen.add(producto);
        return siguienteId++;
    }

    @Override
    public List<Producto> findAll() {
        return new ArrayList<>(almacen);
    }

    @Override
    public Optional<Producto> findByCodigo(String codigo) {
        return almacen.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst();
    }

    @Override
    public void updateStock(String codigo, int nuevoStock) {
        almacen.stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .ifPresent(p -> p.setStock(nuevoStock));
    }

    @Override
    public boolean delete(String codigo) {
        return almacen.removeIf(p -> p.getCodigo().equals(codigo));
    }
}
