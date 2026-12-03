# Gestión de órdenes de servicio técnico

Práctica integradora de **Desarrollo de Aplicaciones de Escritorio**: aplicación JavaFX que se conecta a PostgreSQL por JDBC y genera dos reportes con JasperReports, uno general y otro filtrado por cliente.

## Tecnologías

| Herramienta | Versión |
|---|---|
| Java (JDK) | 21 |
| JavaFX | 21.0.6 |
| PostgreSQL (driver JDBC) | 42.7.13 |
| JasperReports | 7.0.8 |
| Jaspersoft Studio | 7.0.8 |
| IDE | IntelliJ IDEA (Maven) |
| Acceso a datos | JDBC (`Connection` + `PreparedStatement`) |

## Estructura del repositorio

```
ServiciosTecnicos/
├─ sql/
│  └─ bdservicio_tecnico.sql          Schema, tablas, restricciones, datos y pruebas
├─ src/main/java/com/example/serviciostecnicos/
│  ├─ Launcher.java                   Punto de arranque (ejecutar este)
│  ├─ MainApp.java                    Ventana principal
│  ├─ controllers/ReportesServicioController.java   Validaciones y eventos de los botones
│  ├─ dao/ConexionBD.java             Conexión JDBC (lee db.properties)
│  ├─ dao/ClienteDAO.java             Consultas parametrizadas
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
│  ├─ 01_base_de_datos/               pgAdmin: script, datos y restricciones
│  ├─ 02_jaspersoft_studio/           Versión y diseño de los reportes
│  └─ 03_aplicacion/                  Pruebas de la app JavaFX
└─ pom.xml
```

## Base de datos

- **Base:** `bdservicio_tecnico` · **Schema:** `servicios`
- **Tablas:** `clientes` (1) → (0..N) `ordenes_servicio`
- **Restricciones:** llaves primarias autogeneradas (`IDENTITY`), `UNIQUE` en el correo, `FOREIGN KEY` con `ON DELETE RESTRICT`, `CHECK` de costo mayor o igual a cero y `CHECK` de estado (`Pendiente`, `En proceso`, `Finalizada`).
- **Datos de prueba:** 6 clientes y 16 órdenes. El cliente 6 no tiene órdenes.

## Cómo ejecutarlo

1. **Base de datos:** en pgAdmin, sigue las instrucciones del encabezado de `sql/bdservicio_tecnico.sql`: crear la base, ejecutar el bloque 2 y, aparte, las pruebas del bloque 3.
2. **Credenciales:** copia `src/main/resources/db.properties.example` como `db.properties` en la misma carpeta y escribe tu usuario y contraseña. Ese archivo está en `.gitignore` y no se sube al repositorio.
3. **Dependencias:** abre el proyecto en IntelliJ IDEA y recarga Maven (*Reload All Maven Projects*).
4. **Ejecutar:** clic derecho en `Launcher` → *Run 'Launcher.main()'*.

## Reportes

| Reporte | Archivo | Parámetro | Contenido |
|---|---|---|---|
| General de órdenes | `reporte_general_ordenes.jrxml` | Ninguno | Todas las órdenes ordenadas por fecha e id, cantidad total y suma de costos |
| Órdenes por cliente | `reporte_ordenes_cliente.jrxml` | `P_ID_CLIENTE` (`java.lang.Integer`) | Id y nombre del cliente, sus órdenes, cantidad y suma de costos |

El reporte 2 filtra con `$P{P_ID_CLIENTE}`, que JasperReports convierte en un parámetro de `PreparedStatement`: el valor nunca se concatena en el SQL. Los reportes se compilan al ejecutar la app y se muestran en el visor de JasperReports (`JasperViewer`).

## Validaciones de la interfaz

El botón **Generar reporte general** funciona sin importar el contenido del campo de texto. El botón **Generar reporte por cliente** muestra un `Alert` cuando:

- el campo está vacío,
- el valor no es un número entero,
- el número no es positivo,
- el cliente no existe,
- el cliente no tiene órdenes,
- falla la conexión o la generación del reporte.

## Resultados de las pruebas

| # | Prueba | Entrada | Resultado | Evidencia |
|---|---|---|---|---|
| 1 | Ventana principal | — | ✅ Se muestra con todos los componentes | [01](evidencias/03_aplicacion/01_ventana_principal.png) |
| 2 | Reporte general | Botón general | ✅ 16 órdenes, suma 15,600.00 | [02](evidencias/03_aplicacion/02_reporte_general.png) |
| 3 | General con texto en el campo | `abc` + botón general | ✅ Se genera igual | [03](evidencias/03_aplicacion/03_general_con_texto.png) |
| 4 | Reporte por cliente | `1` | ✅ 4 órdenes, 4,050.00 | [04](evidencias/03_aplicacion/04_reporte_cliente_1.png) |
| 5 | Reporte por cliente | `2` | ✅ 4 órdenes, 4,300.00 | [05](evidencias/03_aplicacion/05_reporte_cliente_2.png) |
| 6 | Cliente sin órdenes | `6` | ✅ Alert "Sin órdenes" | [06](evidencias/03_aplicacion/06_cliente_sin_ordenes.png) |
| 7 | Campo vacío | (vacío) | ✅ Pendiente de captura | [07](evidencias/03_aplicacion/07_campo_vacio.png) |
| 8 | Valor no numérico | `abc` | ✅ Alert "Dato inválido" | [08](evidencias/03_aplicacion/08_no_numerico.png) |
| 9 | Valor no positivo | `0` / `-3` | ✅ Alert "Dato inválido" | [09](evidencias/03_aplicacion/09_no_positivo.png) |
| 10 | Cliente inexistente | `999` | ✅ Alert "Cliente no encontrado" | [10](evidencias/03_aplicacion/10_cliente_inexistente.png) |
| 11 | Error de conexión | PostgreSQL detenido | ✅ Alert "Error de conexión" | [11](evidencias/03_aplicacion/11_error_conexion.png) |

### Restricciones de la base de datos

| Prueba | Restricción | Evidencia |
|---|---|---|
| Script ejecutado | — | [01](evidencias/01_base_de_datos/01_script_ejecutado.png) |
| Resumen por cliente | — | [02](evidencias/01_base_de_datos/02_resumen_por_cliente.png) |
| Costo negativo | `ck_ordenes_costo` | [03](evidencias/01_base_de_datos/03_error_costo_negativo.png) |
| Estado inválido | `ck_ordenes_estado` | [04](evidencias/01_base_de_datos/04_error_estado_invalido.png) |
| Cliente inexistente (999) | `fk_ordenes_cliente` | [05](evidencias/01_base_de_datos/05_error_cliente_inexistente.png) |
| Correo duplicado | `uq_clientes_correo` | [06](evidencias/01_base_de_datos/06_error_correo_duplicado.png) |
| Borrar cliente con órdenes | `fk_ordenes_cliente` (`RESTRICT`) | [07](evidencias/01_base_de_datos/07_error_delete_restrict.png) |

### Jaspersoft Studio

| Captura | Evidencia |
|---|---|
| Versión de Jaspersoft Studio (7.0.8) | [01](evidencias/02_jaspersoft_studio/01_version_jaspersoft_studio.png) |
| Diseño del reporte por cliente | [02](evidencias/02_jaspersoft_studio/02_diseno_reporte_por_cliente.png) |
| Diseño del reporte general | [03](evidencias/02_jaspersoft_studio/03_diseno_reporte_general.png) |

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

## Notas de configuración

- `module-info.java` se eliminó porque JasperReports no es una librería modular. La app se inicia desde `Launcher`. Por eso aparece el aviso *"Unsupported JavaFX configuration"* al ejecutar, que no afecta el funcionamiento.
- En `pom.xml`, `woodstox-core` se fija en la versión 6.6.2 y se excluye `xmpcore`, que JasperReports solo usa para metadatos de PDF/A.
- El uso de inteligencia artificial durante el desarrollo está documentado en `docs/Prompts.pdf`.
