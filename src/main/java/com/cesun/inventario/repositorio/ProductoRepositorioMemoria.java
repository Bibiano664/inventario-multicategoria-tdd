package com.cesun.inventario.repositorio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.cesun.inventario.modelo.Categoria;
import com.cesun.inventario.modelo.Producto;

/**
 * Implementacion en memoria del repositorio de productos.
 *
 * Esta clase se encarga exclusivamente del almacenamiento,
 * mientras que las reglas de negocio permanecen separadas.
 */
public class ProductoRepositorioMemoria implements ProductoRepositorio {

    private final Map<Long, Producto> productos = new LinkedHashMap<>();

    @Override
    public Producto guardar(Producto producto) {
        productos.put(producto.getId(), producto);
        return producto;
    }

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        return Optional.ofNullable(productos.get(id));
    }

    @Override
    public List<Producto> listarTodos() {
        return new ArrayList<>(productos.values());
    }

    @Override
    public List<Producto> listarPorCategoria(Categoria categoria) {
        return productos.values()
                .stream()
                .filter(producto ->
                        producto.getCategoria() == categoria)
                .toList();
    }
}