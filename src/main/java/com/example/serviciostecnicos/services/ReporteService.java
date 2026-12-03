package com.example.serviciostecnicos.services;

import com.example.serviciostecnicos.dao.ConexionBD;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import javax.swing.SwingUtilities;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class ReporteService {

    private static final String RUTA_GENERAL = "/reports/reporte_general_ordenes.jrxml";
    private static final String RUTA_CLIENTE = "/reports/reporte_ordenes_cliente.jrxml";

    /** Reporte 1: sin parámetros. */
    public void mostrarReporteGeneral() throws JRException, SQLException, IOException {
        generarYMostrar(RUTA_GENERAL, new HashMap<>(), "Reporte general de órdenes");
    }

    /** Reporte 2: envía P_ID_CLIENTE al reporte. */
    public void mostrarReportePorCliente(int idCliente) throws JRException, SQLException, IOException {
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("P_ID_CLIENTE", idCliente);   // mismo nombre y tipo (Integer) que en el JRXML
        generarYMostrar(RUTA_CLIENTE, parametros, "Órdenes del cliente " + idCliente);
    }

    private void generarYMostrar(String ruta, Map<String, Object> parametros, String titulo)
            throws JRException, SQLException, IOException {

        try (InputStream jrxml = getClass().getResourceAsStream(ruta);
             Connection con = ConexionBD.obtenerConexion()) {

            if (jrxml == null) {
                throw new JRException("No se encontró el archivo del reporte: " + ruta);
            }

            // 1. Compilar: .jrxml (diseño XML) → JasperReport (objeto ejecutable)
            JasperReport reporte = JasperCompileManager.compileReport(jrxml);

            // 2. Llenar: ejecuta la consulta del JRXML con la conexión y los parámetros
            JasperPrint impresion = JasperFillManager.fillReport(reporte, parametros, con);

            // 3. Mostrar: JasperViewer es Swing, por eso se abre en el hilo de Swing
            SwingUtilities.invokeLater(() -> {
                JasperViewer viewer = new JasperViewer(impresion, false);
                viewer.setTitle(titulo);
                viewer.setVisible(true);
            });
        }
    }
}