package com.cesun.inventario.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProductoTest {

    @Test
    @DisplayName("Debe reducir el stock cuando se registra una salida valida")
    void debeReducirStockCuandoSeRegistraSalidaValida() {
        Producto producto = new Producto(
                1L,
                "Camiseta negra",
                Categoria.ROPA,
                299.99,
                20,
                5
        );

        producto.registrarSalida(4);

        assertEquals(16, producto.getStockActual());
    }

    @Test
    @DisplayName("No debe permitir una salida mayor al stock disponible")
    void noDebePermitirSalidaMayorAlStockDisponible() {
        Producto producto = new Producto(
                2L,
                "Gorra deportiva",
                Categoria.GORRA,
                199.99,
                5,
                2
        );

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> producto.registrarSalida(6)
        );

        assertEquals(
                "No existe stock suficiente para realizar la salida",
                excepcion.getMessage()
        );

        assertEquals(5, producto.getStockActual());
    }

    @Test
    @DisplayName("Debe aumentar el stock cuando se registra una entrada")
    void debeAumentarStockCuandoSeRegistraEntrada() {
        Producto producto = new Producto(
                3L,
                "Tenis urbanos",
                Categoria.ZAPATO,
                899.99,
                8,
                3
        );

        producto.registrarEntrada(5);

        assertEquals(13, producto.getStockActual());
    }

    @Test
    @DisplayName("Debe detectar cuando el stock queda por debajo del minimo")
    void debeDetectarStockBajo() {
        Producto producto = new Producto(
                4L,
                "Chocolate",
                Categoria.DULCE,
                25.00,
                12,
                10
        );

        producto.registrarSalida(3);

        assertTrue(producto.estaBajoMinimo());
    }

    @Test
    @DisplayName("No debe marcar stock bajo cuando es igual al minimo")
    void noDebeMarcarStockBajoCuandoEsIgualAlMinimo() {
        Producto producto = new Producto(
                5L,
                "Pantalon de mezclilla",
                Categoria.ROPA,
                499.99,
                5,
                5
        );

        assertFalse(producto.estaBajoMinimo());
    }

    @Test
    @DisplayName("Debe exponer correctamente los datos del producto")
    void debeExponerLosDatosDelProducto() {
        Producto producto = new Producto(
                6L,
                "Botas negras",
                Categoria.ZAPATO,
                999.99,
                7,
                2
        );

        assertEquals(6L, producto.getId());
        assertEquals("Botas negras", producto.getNombre());
        assertEquals(Categoria.ZAPATO, producto.getCategoria());
        assertEquals(999.99, producto.getPrecio(), 0.001);
        assertEquals(7, producto.getStockActual());
        assertEquals(2, producto.getStockMinimo());
    }

    @Test
    @DisplayName("No debe permitir una entrada con cantidad igual a cero")
    void noDebePermitirEntradaConCantidadCero() {
        Producto producto = new Producto(
                7L,
                "Caramelos",
                Categoria.DULCE,
                20.00,
                10,
                3
        );

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> producto.registrarEntrada(0)
        );

        assertEquals(
                "La cantidad de entrada debe ser mayor que cero",
                excepcion.getMessage()
        );
        assertEquals(10, producto.getStockActual());
    }

    @Test
    @DisplayName("No debe permitir una salida con cantidad igual a cero")
    void noDebePermitirSalidaConCantidadCero() {
        Producto producto = new Producto(
                8L,
                "Playera blanca",
                Categoria.ROPA,
                249.99,
                12,
                4
        );

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> producto.registrarSalida(0)
        );

        assertEquals(
                "La cantidad de salida debe ser mayor que cero",
                excepcion.getMessage()
        );
        assertEquals(12, producto.getStockActual());
    }
}