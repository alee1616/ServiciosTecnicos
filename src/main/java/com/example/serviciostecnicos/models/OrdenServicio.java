package com.example.serviciostecnicos.models;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OrdenServicio {
    private final int idOrden;
    private final Cliente cliente;      // relación: cada orden pertenece a UN cliente
    private final LocalDate fechaOrden;
    private final String tipoServicio;
    private final BigDecimal costo;     // BigDecimal porque en la BD es NUMERIC(10,2)
    private final String estado;

    public OrdenServicio(int idOrden, Cliente cliente, LocalDate fechaOrden,
                         String tipoServicio, BigDecimal costo, String estado) {
        this.idOrden = idOrden;
        this.cliente = cliente;
        this.fechaOrden = fechaOrden;
        this.tipoServicio = tipoServicio;
        this.costo = costo;
        this.estado = estado;
    }

    public int getIdOrden() { return idOrden; }
    public Cliente getCliente() { return cliente; }
    public LocalDate getFechaOrden() { return fechaOrden; }
    public String getTipoServicio() { return tipoServicio; }
    public BigDecimal getCosto() { return costo; }
    public String getEstado() { return estado; }
}