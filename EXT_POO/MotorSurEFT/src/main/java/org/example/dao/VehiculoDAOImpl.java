package org.example.dao;

import org.example.model.*;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOImpl implements IVehiculoDAO {

    @Override
    public List<Vehiculo> listarTodos() throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT v.*, p.nombre_completo, p.telefono FROM vehiculos v " +
                     "JOIN propietarios p ON v.rut_propietario = p.rut";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Propietario prop = new Propietario(
                        rs.getString("rut_propietario"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );

                String tipo = rs.getString("tipo_vehiculo");
                String patente = rs.getString("patente");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int anio = rs.getInt("anio");
                int km = rs.getInt("kilometraje");
                String estado = rs.getString("estado");

                if ("AUTO".equals(tipo)) {
                    lista.add(new Auto(patente, marca, modelo, anio, km, estado, prop,
                            rs.getInt("puertas"), rs.getString("combustible")));
                } else if ("MOTO".equals(tipo)) {
                    lista.add(new Motocicleta(patente, marca, modelo, anio, km, estado, prop,
                            rs.getInt("cilindrada"), rs.getString("tipo_uso")));
                } else if ("CAMION".equals(tipo)) {
                    lista.add(new Camion(patente, marca, modelo, anio, km, estado, prop,
                            rs.getDouble("capacidad_carga"), rs.getInt("ejes")));
                }
            }
        }
        return lista;
    }

    @Override
    public void insertar(Vehiculo v) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            String sqlProp = "INSERT INTO propietarios (rut, nombre_completo, telefono) VALUES (?, ?, ?) " +
                             "ON DUPLICATE KEY UPDATE nombre_completo = VALUES(nombre_completo), telefono = VALUES(telefono)";
            try (PreparedStatement psProp = conn.prepareStatement(sqlProp)) {
                psProp.setString(1, v.getPropietario().getRut());
                psProp.setString(2, v.getPropietario().getNombreCompleto());
                psProp.setString(3, v.getPropietario().getTelefono());
                psProp.executeUpdate();
            }

            String sqlVeh = "INSERT INTO vehiculos (patente, tipo_vehiculo, marca, modelo, anio, kilometraje, estado, rut_propietario, puertas, combustible, cilindrada, tipo_uso, capacidad_carga, ejes, costo_estimado) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlVeh)) {
                ps.setString(1, v.getPatente());
                ps.setString(2, v.getTipo());
                ps.setString(3, v.getMarca());
                ps.setString(4, v.getModelo());
                ps.setInt(5, v.getAnio());
                ps.setInt(6, v.getKilometraje());
                ps.setString(7, v.getEstado());
                ps.setString(8, v.getPropietario().getRut());

                ps.setObject(9, (v instanceof Auto a) ? a.getPuertas() : null);
                ps.setObject(10, (v instanceof Auto a) ? a.getCombustible() : null);
                ps.setObject(11, (v instanceof Motocicleta m) ? m.getCilindrada() : null);
                ps.setObject(12, (v instanceof Motocicleta m) ? m.getTipoUso() : null);
                ps.setObject(13, (v instanceof Camion c) ? c.getCapacidadCarga() : null);
                ps.setObject(14, (v instanceof Camion c) ? c.getEjes() : null);
                ps.setDouble(15, v.calcularCostoMantencion());

                ps.executeUpdate();
            }
        }
    }

    @Override
    public void actualizar(Vehiculo v) throws SQLException {
        String sql = "UPDATE vehiculos SET marca=?, modelo=?, anio=?, kilometraje=?, estado=?, " +
                     "puertas=?, combustible=?, cilindrada=?, tipo_uso=?, capacidad_carga=?, ejes=?, costo_estimado=? " +
                     "WHERE patente=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, v.getMarca());
            ps.setString(2, v.getModelo());
            ps.setInt(3, v.getAnio());
            ps.setInt(4, v.getKilometraje());
            ps.setString(5, v.getEstado());

            ps.setObject(6, (v instanceof Auto a) ? a.getPuertas() : null);
            ps.setObject(7, (v instanceof Auto a) ? a.getCombustible() : null);
            ps.setObject(8, (v instanceof Motocicleta m) ? m.getCilindrada() : null);
            ps.setObject(9, (v instanceof Motocicleta m) ? m.getTipoUso() : null);
            ps.setObject(10, (v instanceof Camion c) ? c.getCapacidadCarga() : null);
            ps.setObject(11, (v instanceof Camion c) ? c.getEjes() : null);
            ps.setDouble(12, v.calcularCostoMantencion());
            ps.setString(13, v.getPatente());

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String patente) throws SQLException {
        String sql = "DELETE FROM vehiculos WHERE patente = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patente);
            ps.executeUpdate();
        }
    }
}
