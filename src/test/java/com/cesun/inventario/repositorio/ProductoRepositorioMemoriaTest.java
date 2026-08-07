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

    @Test
    @DisplayName("Debe devolver solamente productos de la categoria solicitada")
    void debeListarProductosPorCategoria() {
        Producto camiseta = new Producto(
                40L,
                "Camiseta azul",
                Categoria.ROPA,
                299.99,
                10,
                3
        );

        Producto pantalon = new Producto(
                41L,
                "Pantalon negro",
                Categoria.ROPA,
                549.99,
                8,
                2
        );

        Producto chocolate = new Producto(
                42L,
                "Chocolate con leche",
                Categoria.DULCE,
                30.00,
                20,
                5
        );

        repositorio.guardar(camiseta);
        repositorio.guardar(pantalon);
        repositorio.guardar(chocolate);

        var resultados = repositorio.listarPorCategoria(Categoria.ROPA);

        assertEquals(2, resultados.size());
        assertTrue(
                resultados.stream()
                        .allMatch(producto ->
                                producto.getCategoria() == Categoria.ROPA)
        );
    }

    @Test
    @DisplayName("Debe devolver lista vacia cuando no existen productos de la categoria")
    void debeDevolverListaVaciaCuandoNoExistenProductos() {
        Producto gorra = new Producto(
                43L,
                "Gorra negra",
                Categoria.GORRA,
                199.99,
                7,
                2
        );

        repositorio.guardar(gorra);

        var resultados = repositorio.listarPorCategoria(Categoria.ZAPATO);

        assertTrue(resultados.isEmpty());
    }
}
