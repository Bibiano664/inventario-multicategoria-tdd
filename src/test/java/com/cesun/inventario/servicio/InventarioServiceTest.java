package com.cesun.inventario.servicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.cesun.inventario.modelo.Categoria;
import com.cesun.inventario.modelo.Producto;
import com.cesun.inventario.notificacion.ServicioAlerta;

class InventarioServiceTest {

    @Mock
    private ServicioAlerta servicioAlerta;

    private InventarioService inventarioService;

    @BeforeEach
    void configurarPruebas() {
        MockitoAnnotations.openMocks(this);
        inventarioService = new InventarioService(servicioAlerta);
    }

    @Test
    @DisplayName("Debe enviar una alerta cuando la salida deja el stock bajo")
    void debeEnviarAlertaCuandoElStockQuedaBajo() {
        Producto producto = new Producto(
                10L,
                "Gorra roja",
                Categoria.GORRA,
                249.99,
                6,
                5
        );

        inventarioService.registrarSalida(producto, 2);

        assertEquals(4, producto.getStockActual());
        verify(servicioAlerta).enviarAlertaStockBajo(producto);
    }

    @Test
    @DisplayName("No debe enviar alerta cuando existe stock suficiente")
    void noDebeEnviarAlertaCuandoExisteStockSuficiente() {
        Producto producto = new Producto(
                11L,
                "Tenis deportivos",
                Categoria.ZAPATO,
                1299.99,
                10,
                5
        );

        inventarioService.registrarSalida(producto, 2);

        assertEquals(8, producto.getStockActual());
        verify(servicioAlerta, never()).enviarAlertaStockBajo(producto);
    }
}