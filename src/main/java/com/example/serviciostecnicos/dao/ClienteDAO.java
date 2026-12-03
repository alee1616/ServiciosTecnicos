package com.example.serviciostecnicos.dao;

import com.example.serviciostecnicos.models.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO {

    /** Devuelve el cliente o null si no existe. */
    public Cliente buscarPorId(int idCliente) throws SQLException {
        String sql = "SELECT id_cliente, nombre, telefono, correo "
                + "FROM servicios.clientes WHERE id_cliente = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);   // el valor viaja como parámetro, NUNCA concatenado

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getString("correo"));
                }
                return null;
            }
        }
    }

    /** Cuenta cuántas órdenes tiene un cliente. */
    public int contarOrdenes(int idCliente) throws SQLException {
        String sql = "SELECT COUNT(*) FROM servicios.ordenes_servicio WHERE id_cliente = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();               // COUNT(*) siempre devuelve una fila
                return rs.getInt(1);
            }
        }
    }
}