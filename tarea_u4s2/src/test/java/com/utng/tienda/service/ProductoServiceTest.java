package com.utng.tienda.service;

import com.utng.tienda.dao.ProductoDAO;
import com.utng.tienda.dao.ProductoDAOMemoria;
import com.utng.tienda.model.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductoServiceTest {

    private ProductoDAO dao;
    private ProductoService service;

    @BeforeEach
    void setUp() {
        // Arrange comun: DAO en memoria, sin base de datos real
        dao = new ProductoDAOMemoria();
        service = new ProductoService(dao);
    }

    @Test
    void registrar_productoValido_retorna1() {
        // Arrange
        Producto producto = new Producto("P001", "Mouse", 250.0, 10);

        // Act
        int idGenerado = service.registrar(producto);

        // Assert
        assertEquals(1, idGenerado, "El primer producto registrado debe recibir el ID 1");
    }

    @Test
    void registrar_productoNulo_lanzaIllegalArgumentException() {
        // Arrange / Act / Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.registrar(null),
                "Registrar un producto nulo debe lanzar IllegalArgumentException"
        );
    }

    @Test
    void vender_stockSuficiente_reduceStockCorrectamente() {
        // Arrange
        Producto producto = new Producto("P002", "Teclado", 400.0, 20);
        service.registrar(producto);

        // Act
        service.vender("P002", 5);

        // Assert
        Producto actualizado = dao.findByCodigo("P002").orElseThrow();
        assertEquals(15, actualizado.getStock(), "El stock debe reducirse en la cantidad vendida");
    }

    @Test
    void vender_stockInsuficiente_lanzaIllegalStateException() {
        // Arrange
        Producto producto = new Producto("P003", "Monitor", 3500.0, 2);
        service.registrar(producto);

        // Act / Assert
        assertThrows(
                IllegalStateException.class,
                () -> service.vender("P003", 5),
                "Vender mas cantidad de la disponible debe lanzar IllegalStateException"
        );
    }

    @Test
    void vender_productoInexistente_lanzaIllegalStateException() {
        assertThrows(
                IllegalStateException.class,
                () -> service.vender("NOEXISTE", 1),
                "Vender un producto que no existe debe lanzar IllegalStateException"
        );
    }

    @Test
    void vender_codigoNulo_lanzaIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.vender(null, 1),
                "Un codigo nulo debe lanzar IllegalArgumentException"
        );
    }

    @Test
    void vender_cantidadCero_lanzaIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.vender("P004", 0),
                "Una cantidad menor o igual a cero debe lanzar IllegalArgumentException"
        );
    }

    @Test
    void listar_conProductosRegistrados_devuelveListaCompleta() {
        // Arrange
        service.registrar(new Producto("P005", "Bocina", 500.0, 8));
        service.registrar(new Producto("P006", "Cable USB", 80.0, 30));

        // Act
        List<Producto> productos = service.listar();

        // Assert
        assertEquals(2, productos.size(), "Deben listarse los dos productos registrados");
    }

    @Test
    void constructor_daoNulo_lanzaIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new ProductoService(null),
                "El constructor debe rechazar un DAO nulo"
        );
    }

    // ---------- TDD — calcularTotalConDescuento ----------
    // RED -> GREEN -> REFACTOR (ver historial de commits)

    @Test
    void calcularTotalConDescuento_precio100Descuento10por100_retorna90() {
        // Arrange
        Producto producto = new Producto("P007", "Audifonos", 100.0, 5);

        // Act
        double total = service.calcularTotalConDescuento(producto, 0.10);

        // Assert
        assertEquals(90.0, total, 0.001, "El total con 10% de descuento sobre 100 debe ser 90.0");
    }

    @Test
    void calcularTotalConDescuento_productoNulo_lanzaIllegalArgumentException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularTotalConDescuento(null, 0.10),
                "Un producto nulo debe lanzar IllegalArgumentException"
        );
    }

    @Test
    void calcularTotalConDescuento_descuentoNegativo_lanzaIllegalArgumentException() {
        Producto producto = new Producto("P008", "Bocina", 200.0, 3);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularTotalConDescuento(producto, -0.10),
                "Un descuento negativo debe lanzar IllegalArgumentException"
        );
    }

    @Test
    void calcularTotalConDescuento_descuentoMayorA1_lanzaIllegalArgumentException() {
        Producto producto = new Producto("P009", "Cable HDMI", 150.0, 6);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.calcularTotalConDescuento(producto, 1.5),
                "Un descuento mayor a 1 (100%) debe lanzar IllegalArgumentException"
        );
    }
}
