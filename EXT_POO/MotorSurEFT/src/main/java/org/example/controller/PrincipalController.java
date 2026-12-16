package org.example.controller;

import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.model.Vehiculo;
import org.example.repository.VehiculoRepository;

import java.sql.SQLException;
import java.util.Optional;

public class PrincipalController {

    @FXML private TableView<Vehiculo> tableVehiculos;
    @FXML private TableColumn<Vehiculo, String> colPatente;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TableColumn<Vehiculo, String> colEstado;
    @FXML private TableColumn<Vehiculo, Double> colCosto;

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbFiltroTipo;
    @FXML private Label lblTotalRegistros;
    @FXML private Label lblSumaCostos;

    public static VehiculoRepository repository = new VehiculoRepository();
    private FilteredList<Vehiculo> filteredData;

    @FXML
    public void initialize() {
        colPatente.setCellValueFactory(new PropertyValueFactory<>("patente"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("nombrePropietario"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoCalculado"));

        cbFiltroTipo.getItems().addAll("TODOS", "AUTO", "MOTO", "CAMION");
        cbFiltroTipo.setValue("TODOS");

        filteredData = new FilteredList<>(repository.getVehiculos(), p -> true);
        tableVehiculos.setItems(filteredData);

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cbFiltroTipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

        repository.getVehiculos().addListener((ListChangeListener<Vehiculo>) c -> actualizarIndicadores());
        actualizarIndicadores();
    }

    private void aplicarFiltros() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().toLowerCase().trim();
        String tipo = cbFiltroTipo.getValue();

        filteredData.setPredicate(v -> {
            boolean coincideTipo = "TODOS".equals(tipo) || v.getTipo().equalsIgnoreCase(tipo);
            boolean coincideTexto = texto.isEmpty() ||
                    v.getPatente().toLowerCase().contains(texto) ||
                    v.getNombrePropietario().toLowerCase().contains(texto);
            return coincideTipo && coincideTexto;
        });
    }

    private void actualizarIndicadores() {
        int total = repository.getVehiculos().size();
        double suma = repository.getVehiculos().stream().mapToDouble(Vehiculo::calcularCostoMantencion).sum();
        lblTotalRegistros.setText("Total Vehículos: " + total);
        lblSumaCostos.setText(String.format("Total Estimado: $%.0f", suma));
    }

    @FXML
    private void handleNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void handleEditar() {
        Vehiculo seleccionado = tableVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Seleccione un vehículo de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(Vehiculo vehiculoEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/formulario.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.setVehiculoEditar(vehiculoEditar);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(vehiculoEditar == null ? "Registrar Vehículo" : "Editar Vehículo");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            tableVehiculos.refresh();
            actualizarIndicadores();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEliminar() {
        Vehiculo seleccionado = tableVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Seleccione un vehículo para eliminar.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar eliminación");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de eliminar el vehículo patente " + seleccionado.getPatente() + "?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                repository.eliminar(seleccionado);
            } catch (SQLException e) {
                mostrarAlerta("Error al eliminar en base de datos: " + e.getMessage());
            }
        }
    }

    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Atención");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
