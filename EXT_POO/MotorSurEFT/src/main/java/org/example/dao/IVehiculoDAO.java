package org.example.dao;

import org.example.model.Vehiculo;
import java.sql.SQLException;
import java.util.List;

public interface IVehiculoDAO {
    List<Vehiculo> listarTodos() throws SQLException;
    void insertar(Vehiculo v) throws SQLException;
    void actualizar(Vehiculo v) throws SQLException;
    void eliminar(String patente) throws SQLException;
}
