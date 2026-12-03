# Evidencias

Capturas de pantalla de la ejecución. ✅ = incluida · ⬜ = pendiente.

## 01_base_de_datos (pgAdmin)

| Estado | Archivo | Qué muestra |
|---|---|---|
| ✅ | `01_script_ejecutado.png` | Creación del schema y las tablas sin errores |
| ✅ | `02_resumen_por_cliente.png` | Resumen: 6 clientes, cliente 6 con 0 órdenes |
| ✅ | `03_error_costo_negativo.png` | Violación de `ck_ordenes_costo` |
| ✅ | `04_error_estado_invalido.png` | Violación de `ck_ordenes_estado` |
| ✅ | `05_error_cliente_inexistente.png` | Violación de `fk_ordenes_cliente` (cliente 999) |
| ✅ | `06_error_correo_duplicado.png` | Violación de `uq_clientes_correo` |
| ✅ | `07_error_delete_restrict.png` | DELETE del cliente 1 bloqueado por la FK (`RESTRICT`) |

## 02_jaspersoft_studio

| Estado | Archivo | Qué muestra |
|---|---|---|
| ✅ | `01_version_jaspersoft_studio.png` | Jaspersoft Studio 7.0.8 |
| ✅ | `02_diseno_reporte_por_cliente.png` | Diseño del reporte por cliente (parámetro `P_ID_CLIENTE`) |
| ✅ | `03_diseno_reporte_general.png` | Diseño del reporte general |

## 03_aplicacion (app JavaFX)

| Estado | Archivo | Entrada | Resultado |
|---|---|---|---|
| ✅ | `01_ventana_principal.png` | — | Ventana con los dos botones y el campo de ID |
| ✅ | `02_reporte_general.png` | Botón general | 16 órdenes, 15,600.00 |
| ✅ | `03_general_con_texto.png` | `abc` + botón general | El reporte general sale igual |
| ✅ | `04_reporte_cliente_1.png` | `1` | 4 órdenes, 4,050.00 |
| ✅ | `05_reporte_cliente_2.png` | `2` | 4 órdenes, 4,300.00 |
| ✅ | `06_cliente_sin_ordenes.png` | `6` | Alert "Sin órdenes" |
| ⬜ | `07_campo_vacio.png` | (vacío) | Alert "Dato requerido" |
| ✅ | `08_no_numerico.png` | `abc` | Alert "Dato inválido" |
| ✅ | `09_no_positivo.png` | `0` / `-3` | Alert "Dato inválido" |
| ✅ | `10_cliente_inexistente.png` | `999` | Alert "Cliente no encontrado" |
| ✅ | `11_error_conexion.png` | PostgreSQL detenido | Alert "Error de conexión" |
