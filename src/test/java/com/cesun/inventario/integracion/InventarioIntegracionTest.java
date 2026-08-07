package com.cesun.inventario.integracion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.cesun.inventario.modelo.Categoria;
import com.cesun.inventario.modelo.Producto;
import com.cesun.inventario.notificacion.ServicioAlertaRegistro;
import com.cesun.inventario.repositorio.ProductoRepositorio;
import com.cesun.inventario.repositorio.ProductoRepositorioMemoria;
import com.cesun.inventario.servicio.InventarioService;

class InventarioIntegracionTest {

    @Test
    @DisplayName("Debe guardar un producto, registrar su salida y generar alerta")
    void debeEjecutarFlujoCompletoDeInventario() {
        ProductoRepositorio repositorio =
                new ProductoRepositorioMemoria();

        ServicioAlertaRegistro servicioAlerta =
                new ServicioAlertaRegistro();

        InventarioService inventarioService =
                new InventarioService(servicioAlerta);

        Producto producto = new Producto(
                30L,
                "Caja de chocolates",
                Categoria.DULCE,
                150.00,
                12,
                10
        );

        repositorio.guardar(producto);

        Producto productoGuardado = repositorio
                .buscarPorId(30L)
                .orElseThrow();

        inventarioService.registrarSalida(productoGuardado, 3);

        assertEquals(9, productoGuardado.getStockActual());
        assertEquals(1, servicioAlerta.getAlertas().size());
        assertTrue(
                servicioAlerta.getAlertas().get(0)
                        .contains("Caja de chocolates")
        );
    }
}