package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.model.*;

import java.time.Year;

public class FormularioController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtPatente;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtKm;
    @FXML private ComboBox<String> cbEstado;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombreProp;
    @FXML private TextField txtTelefono;

    @FXML private TextField txtPuertas;
    @FXML private ComboBox<String> cbCombustible;

    @FXML private TextField txtCilindrada;
    @FXML private ComboBox<String> cbTipoUso;

    @FXML private TextField txtCarga;
    @FXML private TextField txtEjes;

    private Vehiculo vehiculoEditar;

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("AUTO", "MOTO", "CAMION");
        cbEstado.getItems().addAll("Recibido", "En reparación", "Listo", "Entregado");
        cbEstado.setValue("Recibido");

        cbCombustible.getItems().addAll("Bencina", "Diésel", "Eléctrico");
        cbTipoUso.getItems().addAll("Urbana", "Deportiva", "Todoterreno");

        cbTipo.valueProperty().addListener((obs, oldVal, newVal) -> actualizarCamposPorTipo(newVal));
        actualizarCamposPorTipo(null);
    }

    private void actualizarCamposPorTipo(String tipo) {
        boolean esAuto = "AUTO".equals(tipo);
        boolean esMoto = "MOTO".equals(tipo);
        boolean esCamion = "CAMION".equals(tipo);

        txtPuertas.setDisable(!esAuto);
        cbCombustible.setDisable(!esAuto);

        txtCilindrada.setDisable(!esMoto);
        cbTipoUso.setDisable(!esMoto);

        txtCarga.setDisable(!esCamion);
        txtEjes.setDisable(!esCamion);
    }

    public void setVehiculoEditar(Vehiculo v) {
        this.vehiculoEditar = v;
        if (v != null) {
            cbTipo.setValue(v.getTipo());
            cbTipo.setDisable(true);
            txtPatente.setText(v.getPatente());
            txtPatente.setDisable(true);
            txtMarca.setText(v.getMarca());
            txtModelo.setText(v.getModelo());
            txtAnio.setText(String.valueOf(v.getAnio()));
            txtKm.setText(String.valueOf(v.getKilometraje()));
            cbEstado.setValue(v.getEstado());

            txtRut.setText(v.getPropietario().getRut());
            txtRut.setDisable(true);
            txtNombreProp.setText(v.getPropietario().getNombreCompleto());
            txtTelefono.setText(v.getPropietario().getTelefono());

            if (v instanceof Auto a) {
                txtPuertas.setText(String.valueOf(a.getPuertas()));
                cbCombustible.setValue(a.getCombustible());
            } else if (v instanceof Motocicleta m) {
                txtCilindrada.setText(String.valueOf(m.getCilindrada()));
                cbTipoUso.setValue(m.getTipoUso());
            } else if (v instanceof Camion c) {
                txtCarga.setText(String.valueOf(c.getCapacidadCarga()));
                txtEjes.setText(String.valueOf(c.getEjes()));
            }
        }
    }

    @FXML
    private void handleGuardar() {
        try {
            String tipo = cbTipo.getValue();
            String patente = txtPatente.getText().trim().toUpperCase();
            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            String estado = cbEstado.getValue();

            String rut = txtRut.getText().trim();
            String nombreProp = txtNombreProp.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (tipo == null || patente.isEmpty() || marca.isEmpty() || modelo.isEmpty() ||
                rut.isEmpty() || nombreProp.isEmpty() || telefono.isEmpty()) {
                throw new IllegalArgumentException("Todos los campos obligatorios deben completarse.");
            }

            if ("MOTO".equals(tipo)) {
                if (!patente.matches("^[A-Z]{3}\d{2}$"))
                    throw new IllegalArgumentException("Patente de moto debe ser 3 letras y 2 dígitos (Ej: BCD12).");
            } else {
                if (!patente.matches("^([A-Z]{4}\d{2}|[A-Z]{2}\d{4})$"))
                    throw new IllegalArgumentException("Patente debe ser 4 letras y 2 dígitos (BCDF12) o 2 letras y 4 dígitos (AB1234).");
            }

            if (vehiculoEditar == null && PrincipalController.repository.existePatente(patente)) {
                throw new IllegalArgumentException("La patente ya se encuentra registrada.");
            }

            int anio = Integer.parseInt(txtAnio.getText().trim());
            int anioActual = Year.now().getValue();
            if (anio < 1980 || anio > anioActual) {
                throw new IllegalArgumentException("El año debe estar entre 1980 y " + anioActual + ".");
            }

            int km = Integer.parseInt(txtKm.getText().trim());
            if (km < 0) throw new IllegalArgumentException("El kilometraje no puede ser negativo.");

            if (!telefono.matches("^\d{9}$")) {
                throw new IllegalArgumentException("El teléfono debe tener 9 dígitos numéricos.");
            }

            Propietario prop = new Propietario(rut, nombreProp, telefono);
            Vehiculo v;

            if ("AUTO".equals(tipo)) {
                int puertas = Integer.parseInt(txtPuertas.getText().trim());
                if (puertas < 2 || puertas > 5) throw new IllegalArgumentException("Puertas entre 2 y 5.");
                String comb = cbCombustible.getValue();
                if (comb == null) throw new IllegalArgumentException("Seleccione combustible.");
                v = new Auto(patente, marca, modelo, anio, km, estado, prop, puertas, comb);
            } else if ("MOTO".equals(tipo)) {
                int cc = Integer.parseInt(txtCilindrada.getText().trim());
                if (cc < 50 || cc > 2000) throw new IllegalArgumentException("Cilindrada entre 50 y 2000 cc.");
                String uso = cbTipoUso.getValue();
                if (uso == null) throw new IllegalArgumentException("Seleccione tipo de uso.");
                v = new Motocicleta(patente, marca, modelo, anio, km, estado, prop, cc, uso);
            } else {
                double carga = Double.parseDouble(txtCarga.getText().trim());
                if (carga <= 0 || carga > 45) throw new IllegalArgumentException("Carga entre 0.1 y 45 toneladas.");
                int ejes = Integer.parseInt(txtEjes.getText().trim());
                if (ejes < 2 || ejes > 9) throw new IllegalArgumentException("Ejes entre 2 y 9.");
                v = new Camion(patente, marca, modelo, anio, km, estado, prop, carga, ejes);
            }

            if (vehiculoEditar == null) {
                PrincipalController.repository.registrar(v);
            } else {
                PrincipalController.repository.actualizar(v);
            }

            cerrarVentana();
        } catch (NumberFormatException e) {
            mostrarError("Verifique que los campos numéricos contengan números válidos.");
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtPatente.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de validación");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
