package com.utng.tienda.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void constructor_datosValidos_creaProductoConValoresCorrectos() {
        Producto producto = new Producto("P001", "Mouse inalambrico", 250.0, 10);

        assertAll("producto creado con datos validos",
                () -> assertEquals("P001", producto.getCodigo(), "El codigo debe coincidir"),
                () -> assertEquals("Mouse inalambrico", producto.getNombre(), "El nombre debe coincidir"),
                () -> assertEquals(250.0, producto.getPrecio(), 0.001, "El precio debe coincidir"),
                () -> assertEquals(10, producto.getStock(), "El stock debe coincidir")
        );
    }

    @Test
    void constructor_precioNegativo_lanzaIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Producto("P002", "Teclado", -50.0, 5),
                "Un precio negativo debe lanzar IllegalArgumentException"
        );
        assertNotNull(ex.getMessage(), "La excepcion debe traer un mensaje descriptivo");
    }

    @Test
    void constructor_nombreNulo_lanzaIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Producto("P003", null, 100.0, 5),
                "Un nombre nulo debe lanzar IllegalArgumentException"
        );
    }

    @Test
    void isActivo_productoRecienCreado_devuelveTrueParDefecto() {
        Producto producto = new Producto("P004", "Monitor", 3500.0, 2);

        assertTrue(producto.isActivo(), "Un producto recien creado debe estar activo por defecto");
    }
}
