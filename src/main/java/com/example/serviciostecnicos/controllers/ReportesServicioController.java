package com.example.serviciostecnicos.controllers;


import com.example.serviciostecnicos.dao.ClienteDAO;
import com.example.serviciostecnicos.models.Cliente;
import com.example.serviciostecnicos.services.ReporteService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class ReportesServicioController {

    @FXML private TextField txtIdCliente;

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ReporteService reporteService = new ReporteService();

    // ---------- Reporte 1 ----------
    @FXML
    private void onGenerarReporteGeneral() {
        // No lee el TextField: funciona sin importar lo que tenga escrito
        try {
            reporteService.mostrarReporteGeneral();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión",
                    "No se pudo conectar a la base de datos.\n" + e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al generar el reporte",
                    "Ocurrió un problema al generar el reporte general.\n" + e.getMessage());
        }
    }

    // ---------- Reporte 2 ----------
    @FXML
    private void onGenerarReportePorCliente() {
        String texto = txtIdCliente.getText() == null ? "" : txtIdCliente.getText().trim();

        // Validación 1: vacío
        if (texto.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato requerido",
                    "Ingrese el ID del cliente.");
            return;
        }

        // Validación 2: número entero
        int idCliente;
        try {
            idCliente = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido",
                    "El ID del cliente debe ser un número entero (ej. 1, 2, 3).");
            return;
        }

        // Validación 3: positivo
        if (idCliente <= 0) {
            mostrarAlerta(Alert.AlertType.WARNING, "Dato inválido",
                    "El ID del cliente debe ser mayor que cero.");
            return;
        }

        try {
            // Validación 4: existe el cliente
            Cliente cliente = clienteDAO.buscarPorId(idCliente);
            if (cliente == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Cliente no encontrado",
                        "No existe un cliente con ID " + idCliente + ".");
                return;
            }

            // Validación 5: tiene órdenes
            if (clienteDAO.contarOrdenes(idCliente) == 0) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sin órdenes",
                        "El cliente " + cliente.getNombre() + " no tiene órdenes de servicio registradas.");
                return;
            }

            // Todo válido: generar el reporte con P_ID_CLIENTE
            reporteService.mostrarReportePorCliente(idCliente);

        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión",
                    "No se pudo consultar la base de datos.\n" + e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al generar el reporte",
                    "Ocurrió un problema al generar el reporte del cliente.\n" + e.getMessage());
        }
    }

    // ---------- Utilidad ----------
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}