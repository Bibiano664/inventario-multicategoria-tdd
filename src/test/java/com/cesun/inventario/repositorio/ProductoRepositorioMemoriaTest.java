package com.cesun.inventario.repositorio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.cesun.inventario.modelo.Categoria;
import com.cesun.inventario.modelo.Producto;

class ProductoRepositorioMemoriaTest {

    private ProductoRepositorio repositorio;

    @BeforeEach
    void configurarRepositorio() {
        repositorio = new ProductoRepositorioMemoria();
    }

    @Test
    @DisplayName("Debe guardar y encontrar un producto por su identificador")
    void debeGuardarYBuscarProductoPorId() {
        Producto producto = new Producto(
                20L,
                "Sudadera negra",
                Categoria.ROPA,
                649.99,
                15,
                5
        );

        repositorio.guardar(producto);

        assertTrue(repositorio.buscarPorId(20L).isPresent());
        assertEquals(
                "Sudadera negra",
                repositorio.buscarPorId(20L).orElseThrow().getNombre()
        );
    }

    @Test
    @DisplayName("Debe listar todos los productos registrados")
    void debeListarTodosLosProductos() {
        Producto gorra = new Producto(
                21L,
                "Gorra azul",
                Categoria.GORRA,
                229.99,
                10,
                3
        );

        Producto dulce = new Producto(
                22L,
                "Paleta de fresa",
                Categoria.DULCE,
                15.00,
                30,
                10
        );

        repositorio.guardar(gorra);
        repositorio.guardar(dulce);

        assertEquals(2, repositorio.listarTodos().size());
    }
}