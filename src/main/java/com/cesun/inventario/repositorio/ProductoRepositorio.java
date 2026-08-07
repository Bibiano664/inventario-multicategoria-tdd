package com.cesun.inventario.repositorio;

import java.util.List;
import java.util.Optional;

import com.cesun.inventario.modelo.Categoria;
import com.cesun.inventario.modelo.Producto;

/**
 * Abstraccion para almacenar y consultar productos.
 */
public interface ProductoRepositorio {

    Producto guardar(Producto producto);

    Optional<Producto> buscarPorId(Long id);

    List<Producto> listarTodos();

    /**
     * Devuelve los productos que pertenecen a una categoria.
     *
     * @param categoria categoria que se desea consultar
     * @return productos encontrados
     */
    List<Producto> listarPorCategoria(Categoria categoria);
}