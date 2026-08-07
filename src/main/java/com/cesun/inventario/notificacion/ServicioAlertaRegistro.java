package com.cesun.inventario.notificacion;

import java.util.ArrayList;
import java.util.List;

import com.cesun.inventario.modelo.Producto;

/**
 * Implementacion de alertas que conserva un registro
 * de los mensajes generados.
 */
public class ServicioAlertaRegistro implements ServicioAlerta {

    private final List<String> alertas = new ArrayList<>();

    @Override
    public void enviarAlertaStockBajo(Producto producto) {
        String mensaje = String.format(
                "ALERTA: Stock bajo para %s. Stock actual: %d, minimo: %d",
                producto.getNombre(),
                producto.getStockActual(),
                producto.getStockMinimo()
        );

        alertas.add(mensaje);
        System.out.println(mensaje);
    }

    /**
     * Devuelve una copia de las alertas generadas.
     *
     * @return lista de mensajes de alerta
     */
    public List<String> getAlertas() {
        return List.copyOf(alertas);
    }
}