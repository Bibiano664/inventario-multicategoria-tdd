# Inventario Multicategoria con Alertas de Stock

Proyecto final de la materia Programacion Orientada a Pruebas.

Sistema desarrollado en Java para administrar productos de ropa, gorras,
zapatos y dulces. Permite registrar entradas y salidas, consultar
existencias y generar una alerta cuando el stock queda por debajo del
minimo permitido.

## Integrantes

- Jesus E. Hernandez Bibiano
- Martin Cossio Delgado

## Funcionalidades

- Registro y consulta de productos.
- Filtro de productos por categoria.
- Categorias de ropa, gorras, zapatos y dulces.
- Entradas de mercancia.
- Salidas de inventario.
- Validacion de stock disponible.
- Prevencion de cantidades invalidas.
- Deteccion de stock bajo.
- Generacion automatica de alertas.
- Almacenamiento en memoria.
- Pruebas unitarias y de integracion.
- Integracion continua con GitHub Actions.

## Tecnologias utilizadas

- Java 17
- Maven
- JUnit 5
- Mockito
- JaCoCo
- GitHub Actions

## Principios SOLID

### Responsabilidad unica (SRP)

Cada clase tiene una responsabilidad especifica:

- Producto administra los datos y existencias.
- InventarioService coordina salidas y alertas.
- ProductoRepositorioMemoria almacena productos.
- ServicioAlertaRegistro genera y conserva alertas.

### Inversion de dependencias (DIP)

InventarioService depende de la interfaz ServicioAlerta y no de una
implementacion concreta. Esto permite utilizar distintas formas de
notificacion y facilita la creacion de Mocks con Mockito.

### Abierto/cerrado (OCP)

Pueden agregarse nuevas implementaciones de ServicioAlerta o
ProductoRepositorio sin modificar la logica principal.

## Desarrollo guiado por pruebas

El proyecto se desarrollo siguiendo el ciclo TDD:

1. Rojo: escribir una prueba que inicialmente falla.
2. Verde: implementar el codigo minimo para aprobarla.
3. Refactorizar: mejorar el codigo manteniendo las pruebas exitosas.

## Pruebas implementadas

- Pruebas unitarias para Producto.
- Pruebas con Mockito para InventarioService.
- Pruebas para ProductoRepositorioMemoria.
- Prueba de integracion del flujo completo.
- Verificacion automatica de cobertura con JaCoCo.

Actualmente se ejecutan 16 pruebas con:

- 100 por ciento de cobertura de instrucciones.
- 100 por ciento de cobertura de decisiones.

## Ejecutar pruebas

Desde la carpeta principal del proyecto:

    mvn clean test

## Validar pruebas y cobertura

    mvn clean verify

Si una prueba falla o la cobertura baja del 100 por ciento, Maven
terminara con BUILD FAILURE.

## Reporte de cobertura

El reporte de JaCoCo se genera en:

    target/site/jacoco/index.html

En Windows puede abrirse con:

    Start-Process msedge.exe (Resolve-Path "target/site/jacoco/index.html").Path

## Ejecutar la aplicacion

Primero se debe construir el archivo JAR:

    mvn clean verify

Despues puede ejecutarse con:

    java -jar target/inventario-multicategoria-1.0-SNAPSHOT.jar

La demostracion registra productos de ropa, gorras, zapatos y dulces,
realiza movimientos de inventario, genera una alerta de stock bajo y
consulta productos por categoria.
## Integracion continua

El archivo .github/workflows/maven.yml ejecuta automaticamente:

    mvn --batch-mode clean verify

El pipeline se activa con cada push y pull request dirigido a main.

## Estructura

    src
    |-- main/java/com/cesun/inventario
    |   |-- modelo
    |   |-- notificacion
    |   |-- repositorio
    |   `-- servicio
    `-- test/java/com/cesun/inventario
        |-- integracion
        |-- modelo
        |-- repositorio
        `-- servicio