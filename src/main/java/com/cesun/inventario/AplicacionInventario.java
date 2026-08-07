package com.cesun.inventario;

import com.cesun.inventario.modelo.Categoria;
import com.cesun.inventario.modelo.Producto;
import com.cesun.inventario.notificacion.ServicioAlertaRegistro;
import com.cesun.inventario.repositorio.ProductoRepositorio;
import com.cesun.inventario.repositorio.ProductoRepositorioMemoria;
import com.cesun.inventario.servicio.InventarioService;

/**
 * Aplicacion de consola para demostrar el funcionamiento
 * completo del inventario.
 */
public final class AplicacionInventario {

    private AplicacionInventario() {
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("      INVENTARIO MULTICATEGORIA");
        System.out.println("========================================");

        ProductoRepositorio repositorio =
                new ProductoRepositorioMemoria();

        ServicioAlertaRegistro alertas =
                new ServicioAlertaRegistro();

        InventarioService inventarioService =
                new InventarioService(alertas);

        Producto camiseta = new Producto(
                1L,
                "Camiseta negra",
                Categoria.ROPA,
                299.99,
                20,
                5
        );

        Producto gorra = new Producto(
                2L,
                "Gorra deportiva",
                Categoria.GORRA,
                199.99,
                6,
                5
        );

        Producto tenis = new Producto(
                3L,
                "Tenis urbanos",
                Categoria.ZAPATO,
                899.99,
                8,
                3
        );

        Producto chocolates = new Producto(
                4L,
                "Caja de chocolates",
                Categoria.DULCE,
                150.00,
                12,
                10
        );

        repositorio.guardar(camiseta);
        repositorio.guardar(gorra);
        repositorio.guardar(tenis);
        repositorio.guardar(chocolates);

        System.out.println();
        System.out.println("PRODUCTOS REGISTRADOS");
        System.out.println("----------------------------------------");

        repositorio.listarTodos()
                .forEach(AplicacionInventario::mostrarProducto);

        System.out.println();
        System.out.println("REGISTRANDO SALIDA DE 2 GORRAS");
        System.out.println("----------------------------------------");

        inventarioService.registrarSalida(gorra, 2);
        mostrarProducto(gorra);

        System.out.println();
        System.out.println("REGISTRANDO ENTRADA DE 5 CAJAS");
        System.out.println("----------------------------------------");

        chocolates.registrarEntrada(5);
        mostrarProducto(chocolates);

        System.out.println();
        System.out.println("PRODUCTOS DE ROPA");
        System.out.println("----------------------------------------");

        repositorio.listarPorCategoria(Categoria.ROPA)
                .forEach(AplicacionInventario::mostrarProducto);

        System.out.println();
        System.out.println("Alertas generadas: "
                + alertas.getAlertas().size());

        System.out.println("========================================");
        System.out.println("       DEMOSTRACION FINALIZADA");
        System.out.println("========================================");
    }

    private static void mostrarProducto(Producto producto) {
        System.out.printf(
                "ID: %d | %s | %s | $%.2f | Stock: %d | Minimo: %d%n",
                producto.getId(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getStockActual(),
                producto.getStockMinimo()
        );
    }
}