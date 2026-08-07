package com.cesun.inventario.modelo;

/**
 * Representa un producto administrado por el sistema de inventario.
 */
public class Producto {

    private final Long id;
    private final String nombre;
    private final Categoria categoria;
    private final double precio;
    private int stockActual;
    private final int stockMinimo;

    public Producto(
            Long id,
            String nombre,
            Categoria categoria,
            double precio,
            int stockActual,
            int stockMinimo
    ) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    /**
     * Registra una entrada de unidades al inventario.
     *
     * @param cantidad unidades que ingresan
     */
    public void registrarEntrada(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de entrada debe ser mayor que cero"
            );
        }

        stockActual += cantidad;
    }

    /**
     * Registra una salida de unidades del inventario.
     *
     * @param cantidad unidades que salen
     */
    public void registrarSalida(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de salida debe ser mayor que cero"
            );
        }

        if (cantidad > stockActual) {
            throw new IllegalArgumentException(
                    "No existe stock suficiente para realizar la salida"
            );
        }

        stockActual -= cantidad;
    }

    /**
     * Indica si las existencias están por debajo del mínimo permitido.
     *
     * @return true cuando el stock actual es menor al stock mínimo
     */
    public boolean estaBajoMinimo() {
        return stockActual < stockMinimo;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStockActual() {
        return stockActual;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }
}