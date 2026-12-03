# Evidencias

Capturas de pantalla de la ejecución. Los archivos marcados con ✅ ya están incluidos; los marcados con ⬜ faltan por tomar y guardar con ese nombre en su carpeta.

## 01_base_de_datos (pgAdmin)

| Estado | Archivo | Qué muestra |
|---|---|---|
| ✅ | `01_script_ejecutado.png` | Creación del schema y las tablas sin errores |
| ✅ | `02_resumen_por_cliente.png` | Consulta de resumen: 6 clientes, cliente 6 con 0 órdenes |
| ⬜ | `03_error_costo_negativo.png` | Violación de `ck_ordenes_costo` |
| ⬜ | `04_error_estado_invalido.png` | Violación de `ck_ordenes_estado` |
| ⬜ | `05_error_cliente_inexistente.png` | Violación de `fk_ordenes_cliente` (cliente 999) |
| ⬜ | `06_error_correo_duplicado.png` | Violación de `uq_clientes_correo` |
| ⬜ | `07_error_delete_restrict.png` | DELETE del cliente 1 bloqueado por la FK |

## 02_jaspersoft_studio (Preview)

| Estado | Archivo | Qué muestra |
|---|---|---|
| ✅ | `01_version_jaspersoft_studio.png` | Jaspersoft Studio 7.0.8 |
| ⬜ | `02_preview_reporte_general.png` | 16 órdenes, suma 15,600.00 |
| ⬜ | `03_preview_cliente_1.png` | Cliente 1: 4 órdenes, 4,050.00 |
| ⬜ | `04_preview_cliente_2.png` | Cliente 2: 4 órdenes, 4,300.00 |

## 03_aplicacion (app JavaFX)

| Estado | Archivo | Entrada | Resultado esperado |
|---|---|---|---|
| ⬜ | `01_ventana_principal.png` | — | Ventana con los dos botones y el campo de ID |
| ⬜ | `02_reporte_general.png` | Botón general | Visor con 16 órdenes y 15,600.00 |
| ⬜ | `03_general_con_texto.png` | "abc" en el campo + botón general | El reporte general sale igual |
| ⬜ | `04_reporte_cliente_1.png` | `1` | 4 órdenes, 4,050.00 |
| ⬜ | `05_reporte_cliente_2.png` | `2` | 4 órdenes, 4,300.00 |
| ⬜ | `06_cliente_sin_ordenes.png` | `6` | Alert "Sin órdenes" |
| ⬜ | `07_campo_vacio.png` | (vacío) | Alert "Dato requerido" |
| ⬜ | `08_no_numerico.png` | `abc` | Alert "Dato inválido" (número entero) |
| ⬜ | `09_no_positivo.png` | `0` o `-3` | Alert "Dato inválido" (mayor que cero) |
| ⬜ | `10_cliente_inexistente.png` | `999` | Alert "Cliente no encontrado" |
| ⬜ | `11_error_conexion.png` | PostgreSQL detenido | Alert "Error de conexión" |
