# Tienda UTNG — U4·S2 Pruebas Unitarias con JUnit 5

Suite de pruebas unitarias para el proyecto Tienda UTNG (CRUD desarrollado
en U3S1/U3S2), aplicando patron AAA, dobles de prueba (stub sin base de
datos) y TDD para una nueva funcionalidad.

## Estructura

```
src/main/java/com/utng/tienda/
  model/Producto.java
  dao/ProductoDAO.java
  service/ProductoService.java
src/test/java/com/utng/tienda/
  dao/ProductoDAOMemoria.java      (stub de prueba, sin BD)
  model/ProductoTest.java
  service/ProductoServiceTest.java
```

## Pruebas

- **Total de tests:** 17 (`@Test`) — 4 en `ProductoTest`, 13 en `ProductoServiceTest`.
- **Cobertura alcanzada en `ProductoService`:** >= 70% (ver `cobertura.png`
  con la captura del reporte "Run with Coverage" de IntelliJ, o el reporte
  HTML generado por JaCoCo en `target/site/jacoco/index.html`).
- **Como ejecutarlos:**
  - Con Maven: `mvn test` (el reporte de cobertura JaCoCo se genera
    automaticamente en `target/site/jacoco/index.html`).
  - Con IntelliJ: clic derecho sobre `ProductoServiceTest` →
    `Run 'ProductoServiceTest' with Coverage`.

### Dobles de prueba

`ProductoDAOMemoria` es un stub de `ProductoDAO` que guarda los productos
en un `ArrayList` en memoria, sin conectarse a ninguna base de datos. Se
usa en `@BeforeEach` de `ProductoServiceTest` para aislar las pruebas del
servicio de cualquier dependencia externa.

### TDD — `calcularTotalConDescuento`

Se aplico TDD para agregar `ProductoService.calcularTotalConDescuento(Producto, double)`:

1. **RED** — se escribio primero el test
   `calcularTotalConDescuento_precio100Descuento10por100_retorna90`,
   que fallaba porque el metodo no existia (commit `test: RED calcularDescuento`).
2. **GREEN** — se implemento la version minima del metodo
   (`precio * (1 - descuento)`) para que el test pasara
   (commit `feat: GREEN calcularDescuento`).
3. **REFACTOR** — se agregaron las validaciones (producto nulo, descuento
   negativo, descuento mayor a 1) junto con sus tests correspondientes
   (commit `refactor: validaciones calcularDescuento`).
