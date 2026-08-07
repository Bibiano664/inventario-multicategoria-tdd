package com.cesun.inventario.notificacion;

import com.cesun.inventario.modelo.Producto;

/**
 * Abstraccion para enviar alertas de inventario.
 * Permite aplicar el principio de inversion de dependencias (DIP).
 */
public interface ServicioAlerta {

    void enviarAlertaStockBajo(Producto producto);
}