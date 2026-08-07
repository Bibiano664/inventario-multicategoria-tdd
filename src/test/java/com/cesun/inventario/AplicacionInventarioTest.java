package com.cesun.inventario;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AplicacionInventarioTest {

    @Test
    @DisplayName("Debe ejecutar la demostracion completa del inventario")
    void debeEjecutarDemostracionCompleta() {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream salidaCapturada =
                new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(
                    salidaCapturada,
                    true,
                    StandardCharsets.UTF_8
            ));

            AplicacionInventario.main(new String[0]);
        } finally {
            System.setOut(salidaOriginal);
        }

        String resultado = salidaCapturada.toString(
                StandardCharsets.UTF_8
        );

        assertTrue(resultado.contains(
                "INVENTARIO MULTICATEGORIA"
        ));
        assertTrue(resultado.contains("Camiseta negra"));
        assertTrue(resultado.contains("Gorra deportiva"));
        assertTrue(resultado.contains("Tenis urbanos"));
        assertTrue(resultado.contains("Caja de chocolates"));
        assertTrue(resultado.contains("ALERTA"));
        assertTrue(resultado.contains("PRODUCTOS DE ROPA"));
    }
}