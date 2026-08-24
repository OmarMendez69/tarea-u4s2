package com.utng.tienda.service;

import com.utng.tienda.dao.ProductoDAO;
import com.utng.tienda.model.Producto;

import java.util.List;

public class ProductoService {

    private final ProductoDAO dao;

    public ProductoService(ProductoDAO dao) {
        if (dao == null) {
            throw new IllegalArgumentException("El DAO no puede ser null");
        }
        this.dao = dao;
    }

    /**
     * Registra un producto nuevo. Retorna el ID autoincremental asignado.
     */
    public int registrar(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }
        return dao.insert(producto);
    }

    /**
     * Vende una cantidad de producto, descontando stock.
     * Lanza IllegalStateException si el stock es insuficiente.
     */
    public void vender(String codigo, int cantidad) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede ser null ni vacio");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }

        Producto producto = dao.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalStateException("Producto no encontrado: " + codigo));

        if (producto.getStock() < cantidad) {
            throw new IllegalStateException(
                    "Stock insuficiente para " + codigo + ": disponible=" + producto.getStock()
                            + ", solicitado=" + cantidad);
        }

        dao.updateStock(codigo, producto.getStock() - cantidad);
    }

    public List<Producto> listar() {
        return dao.findAll();
    }

    /**
     * Calcula el precio final de un producto aplicando un descuento.
     * Ej: precio=100, descuento=0.10 (10%) -> resultado=90.0
     *
     * @param producto producto sobre el que se calcula el descuento (no null)
     * @param descuento porcentaje de descuento expresado como decimal, entre 0 y 1
     */
    public double calcularTotalConDescuento(Producto producto, double descuento) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }
        if (descuento < 0) {
            throw new IllegalArgumentException("El descuento no puede ser negativo");
        }
        if (descuento > 1) {
            throw new IllegalArgumentException("El descuento no puede ser mayor a 1 (100%)");
        }
        return producto.getPrecio() * (1 - descuento);
    }
}
