package org.example.repository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.dao.IVehiculoDAO;
import org.example.dao.VehiculoDAOImpl;
import org.example.model.Vehiculo;

import java.sql.SQLException;

public class VehiculoRepository {
    private final IVehiculoDAO dao;
    private final ObservableList<Vehiculo> vehiculos;

    public VehiculoRepository() {
        this.dao = new VehiculoDAOImpl();
        this.vehiculos = FXCollections.observableArrayList();
        recargarDatos();
    }

    public void recargarDatos() {
        try {
            vehiculos.setAll(dao.listarTodos());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ObservableList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public boolean existePatente(String patente) {
        return vehiculos.stream().anyMatch(v -> v.getPatente().equalsIgnoreCase(patente));
    }

    public void registrar(Vehiculo v) throws SQLException {
        dao.insertar(v);
        vehiculos.add(v);
    }

    public void actualizar(Vehiculo v) throws SQLException {
        dao.actualizar(v);
        recargarDatos();
    }

    public void eliminar(Vehiculo v) throws SQLException {
        dao.eliminar(v.getPatente());
        vehiculos.remove(v);
    }
}
