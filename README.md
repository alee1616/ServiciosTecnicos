# Gestión de órdenes de servicio técnico

Práctica integradora de **Desarrollo de Aplicaciones de Escritorio**: aplicación JavaFX que se conecta a PostgreSQL por JDBC y genera dos reportes con JasperReports.

## Tecnologías

| Herramienta | Versión |
|---|---|
| Java (JDK) | 21 |
| JavaFX | 21.0.6 |
| PostgreSQL (driver JDBC) | 42.7.4 |
| JasperReports | 7.0.8 |
| Jaspersoft Studio | 7.0.8 |
| IDE | IntelliJ IDEA (Maven) |

## Estructura del repositorio

```
ServiciosTecnicos/
├─ sql/
│  └─ bdservicio_tecnico.sql          Script: schema, tablas, restricciones, datos y pruebas
├─ src/main/java/com/example/serviciostecnicos/
│  ├─ Launcher.java                   Punto de arranque (ejecutar este)
│  ├─ MainApp.java                    Ventana principal
│  ├─ controllers/ReportesServicioController.java   Validaciones y eventos de los botones
│  ├─ dao/ConexionBD.java             Conexión JDBC (lee db.properties)
│  ├─ dao/ClienteDAO.java             Consultas parametrizadas (PreparedStatement)
│  ├─ models/Cliente.java
│  ├─ models/OrdenServicio.java
│  └─ services/ReporteService.java    Compila, llena y muestra los reportes
├─ src/main/resources/
│  ├─ views/reportes-servicio.fxml    Interfaz gráfica
│  ├─ reports/
│  │  ├─ reporte_general_ordenes.jrxml    Reporte 1 (sin parámetros)
│  │  └─ reporte_ordenes_cliente.jrxml    Reporte 2 (parámetro P_ID_CLIENTE)
│  ├─ db.properties.example           Plantilla de conexión (sin contraseña real)
│  └─ jasperreports.properties        Evita el error de fuentes faltantes
├─ docs/
│  └─ Prompts.pdf                     Prompts utilizados con IA
├─ evidencias/
│  ├─ 01_base_de_datos/
│  ├─ 02_jaspersoft_studio/
│  └─ 03_aplicacion/
└─ pom.xml
```

## Cómo ejecutarlo

1. **Base de datos:** en pgAdmin, sigue las instrucciones del encabezado de `sql/bdservicio_tecnico.sql` (crear la base, ejecutar el bloque 2 y, aparte, las pruebas del bloque 3).
2. **Credenciales:** copia `src/main/resources/db.properties.example` como `db.properties` en la misma carpeta y escribe tu usuario y contraseña. Este archivo está en `.gitignore` y no se sube al repositorio.
3. **Dependencias:** abre el proyecto en IntelliJ IDEA y recarga Maven (*Reload All Maven Projects*).
4. **Ejecutar:** clic derecho en `Launcher` → *Run 'Launcher.main()'*.

## Reportes

| Reporte | Archivo | Parámetro | Contenido |
|---|---|---|---|
| General de órdenes | `reporte_general_ordenes.jrxml` | Ninguno | Todas las órdenes ordenadas por fecha e id, cantidad total y suma de costos |
| Órdenes por cliente | `reporte_ordenes_cliente.jrxml` | `P_ID_CLIENTE` (`java.lang.Integer`) | Datos del cliente, sus órdenes, cantidad y suma de costos |

El reporte 2 filtra con `$P{P_ID_CLIENTE}`, que JasperReports convierte en un parámetro de `PreparedStatement`: el valor nunca se concatena en el SQL.

## Validaciones de la interfaz

El botón **Generar reporte general** funciona sin importar el contenido del campo de texto. El botón **Generar reporte por cliente** muestra un `Alert` cuando:

- el campo está vacío,
- el valor no es un número entero,
- el número no es positivo,
- el cliente no existe,
- el cliente no tiene órdenes,
- falla la conexión o la generación del reporte.

## Valores esperados con los datos de prueba

| Cliente | Órdenes | Suma de costos |
|---|---|---|
| 1 · María José López | 4 | 4,050.00 |
| 2 · Carlos Andrés Ruiz | 4 | 4,300.00 |
| 3 · Ana Lucía Martínez | 3 | 3,000.00 |
| 4 · José Daniel Pérez | 3 | 2,550.00 |
| 5 · Sofía Valeria Gómez | 2 | 1,700.00 |
| 6 · Luis Fernando Castillo | 0 | — |
| **Total** | **16** | **15,600.00** |
