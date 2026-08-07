package com.cesun.inventario.servicio;

import com.cesun.inventario.modelo.Producto;
import com.cesun.inventario.notificacion.ServicioAlerta;

/**
 * Coordina las operaciones del inventario y las alertas de stock.
 *
 * La clase depende de la interfaz ServicioAlerta y no de una
 * implementacion concreta, cumpliendo el principio DIP de SOLID.
 */
public class InventarioService {

    private final ServicioAlerta servicioAlerta;

    /**
     * Recibe el servicio de alertas mediante inyeccion de dependencias.
     *
     * @param servicioAlerta servicio encargado de las notificaciones
     */
    public InventarioService(ServicioAlerta servicioAlerta) {
        this.servicioAlerta = servicioAlerta;
    }

    /**
     * Registra la salida de un producto y genera una alerta
     * cuando las existencias quedan por debajo del minimo.
     *
     * @param producto producto que saldra del inventario
     * @param cantidad cantidad solicitada
     */
    public void registrarSalida(Producto producto, int cantidad) {
        producto.registrarSalida(cantidad);

        if (producto.estaBajoMinimo()) {
            servicioAlerta.enviarAlertaStockBajo(producto);
        }
    }
}