package cl.duoc.playnow.examen_final.controller;

import cl.duoc.playnow.examen_final.model.Consola;
import cl.duoc.playnow.examen_final.model.Portatil;
import cl.duoc.playnow.examen_final.repository.PlayNowRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;

public class ConsolaController {
    public Label labelTitulo;
    public Label labelId;
    public Label labelCodigo;
    public Label labelTipo;
    public Label labelMarca;
    public Label labelAnioFab;
    public Label labelPortatil;
    public Label labelEstadoBateria;
    public Label labelMesa;
    public Label labelMensaje;
    public TableView<Consola> tableViewConsolas;
    public TableColumn<Consola, Integer> tableColumnId;
    public TableColumn<Consola, String> tableColumnCodigo;
    public TableColumn<Consola, String> tableColumnTipo;
    public TableColumn<Consola, String> tableColumnMarca;
    public TableColumn<Consola, Integer> tableColumnAnioFab;
    public TableColumn<Consola, String> tableColumnModelo;
    public TableColumn<Consola, Date> tableColumnFecUltMant;
    public TableColumn<Consola, String> tableColumnNombreConsola;
    public TableColumn<Consola, String> tableColumnEstadoConsola;
    public TextField textFieldId;
    public TextField textFieldCodigo;
    public ComboBox<String> comboBoxTipo;
    public TextField textFieldMarca;
    public TextField textFieldAnioFab;
    public TextField textFieldEstadoBateria;
    public CheckBox checkBoxSeConcetaTv;
    public CheckBox checkBoxLectorDisco;
    public Button buttonGuardar;
    public Button buttonModificar;
    public Button buttonBuscar;
    public Button buttonEliminar;
    public Label labelModelo;
    public TextField textFieldModelo;
    public Label labelNombreConsola;
    public TextField textFieldNombreConsola;
    public Label labelEstadoPantalla;
    public TextField textFieldEstadoPantalla;
    public Label labelCantidadControles;
    public TextField textFieldCantidadControles;
    public Label labelAnPiso;
    public Label labelEstadoControles;
    public TextField textFieldEstadoControles;
    public TableColumn<Consola, String> tableColumnEstadoBateria;
    public TableColumn<Consola, String> tableColumnEstadoPantalla;
    public TableColumn<Consola, Integer> tableColumnCantidadControles;
    public TableColumn<Consola, String> tableColumnEstadoControles;
    public TableColumn<Consola, Integer> tableColumnCostoMantencion;
    public DatePicker datePickerFechaUltimaMantencion;
    public Label labelFechaUltimaMantencion;
    public Label labelEstadoConsola;
    public TextField textFieldEstadoConsola;


    @FXML
    private void initialize() {
        cargarTabla();
        comboBoxTipo.getItems().setAll("Portatil","Mesa", "Anclada Piso");
        comboBoxTipo.setOnAction(e -> {
            String tipo = comboBoxTipo.getValue();
            if ("Portatil".equals(tipo)) {
                habilitarCamposPortatil(true );
                habilitarCamposMesa(false);
                habilitarCamposAnPiso(false);
            } else if ("Mesa".equals(tipo)) {
                habilitarCamposMesa(true);
                habilitarCamposAnPiso(false);
                habilitarCamposAnPiso(false);
            } else if ("Anclada Piso".equals(tipo)) {
            habilitarCamposAnPiso(true);
            habilitarCamposMesa(false);
            habilitarCamposPortatil(false);
        }
        });
    }

    @FXML
    private void guardarConsola() {
        try {
            String tipoConsola = comboBoxTipo.getValue();
            if (tipoConsola == null || tipoConsola.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de Consola");
                return;
            }

            Consola c;
            String codigo = textFieldCodigo.getText();
            String marca = textFieldMarca.getText();
            String anioFab = textFieldAnioFab.getText();
            String modelo = textFieldModelo.getText();
            LocalDate fechaUltimaMantencion = datePickerFechaUltimaMantencion.getValue();
            String nombreConsola = textFieldNombreConsola.getText();
            String estadoConsola = textFieldEstadoConsola.getText();

            if ("Portatil".equals(tipoConsola)) {
                Boolean seConectaTv = checkBoxSeConcetaTv.isSelected();
                String estadoBateria = textFieldEstadoBateria.getText();
                String estadoPantalla = textFieldEstadoPantalla.getText();
                c = new Portatil(codigo,marca,anioFab,modelo,fechaUltimaMantencion, nombreConsola, estadoConsola, seConectaTv, estadoBateria, estadoPantalla);
                if (checkBoxSeConcetaTv.isSelected()) {}
                    ((Portatil) c).calcularCostoMantencion();
            } else if ("Mesa".equals(tipoConsola)) {
                boolean patio = checkBoxPatio.isSelected();
                v = new Casa(codigo,superficie,habitaciones,patio);
            }
            /* ↓ Inicio de tu código ↓ */
            boolean resp = new PlayNowRepository().agregarConsola(c);
            if (resp){
                mostrarMensaje("Vivienda agregada!");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Vivienda no encontrada");
            }
            /* ↑ Fin de tu código ↑ */
        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir números en campos numéricos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void modificarVivienda() {
        try {
            String tipo = comboBoxTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de vivienda");
                return;
            }

            Vivienda v;
            int id = Integer.parseInt(textFieldId.getText());
            String codigo = textFieldCodigo.getText();
            double superficie = Double.parseDouble(textFieldSuperficie.getText());
            int habitaciones = Integer.parseInt(textFieldHabitaciones.getText());

            if ("Departamento".equals(tipo)) {
                int piso = Integer.parseInt(textFieldPiso.getText());
                boolean gastoComun = checkBoxGastoComun.isSelected();
                boolean estacionamiento = checkBoxEstacionamiento.isSelected();
                v = new Departamento(id,codigo,superficie,habitaciones,piso,gastoComun);
                if (estacionamiento)
                    ((Departamento) v).asignarEstacionamiento();
            } else {
                boolean patio = checkBoxPatio.isSelected();
                v = new Casa(id,codigo,superficie,habitaciones,patio);
            }
            /* ↓ Inicio de tu código ↓ */
            boolean resp = new ViviendaRepository().modificarVivienda(v);
            if (resp){
                mostrarMensaje("Vivienda eliminaada!");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Vivienda no encontrada");
            }
            /* ↑ Fin de tu código ↑ */
            buttonModificar.setDisable(true);
            buttonGuardar.setDisable(false);
        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir números en campos numéricos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void eliminarVivienda() {
        try {
            Vivienda v = tableViewViviendas.getSelectionModel().getSelectedItem();
            if (v == null) {
                mostrarMensaje("Debe seleccionar una vivienda de la tabla.");
                return;
            }
            int id = v.getId();
            /* ↓ Inicio de tu código ↓ */
            boolean resp = new ViviendaRepository().eliminarVivienda(id);
            if (resp){
                mostrarMensaje("Vivienda eliminada!");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Vivienda no encontrada");
            }
            /* ↑ Fin de tu código ↑ */
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void buscarVivienda() {
        try {
            Vivienda v = tableViewViviendas.getSelectionModel().getSelectedItem();
            if (v == null) {
                mostrarMensaje("Debe seleccionar una vivienda de la tabla.");
                return;
            }
            int id = v.getId();
            buttonModificar.setDisable(false);
            buttonGuardar.setDisable(true);
            /* ↓ Inicio de tu código ↓ */
            v = new ViviendaRepository().obtenerVivienda(id);
            if (v == null){
                mostrarMensaje("Vivienda no existe");
            }
            textFieldCodigo.setText(v.getCodigo());
            textFieldSuperficie.setText(v.getSuperficie()+"");
            textFieldHabitaciones.setText(v.getHabitaciones()+"");
            if (v instanceof Departamento){
                textFieldPiso.setText(((Departamento) v).getPiso()+"");
            }

            /* ↑ Fin de tu código ↑ */
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void limpiar() {
        textFieldId.clear();
        textFieldCodigo.clear();
        textFieldSuperficie.clear();
        textFieldHabitaciones.clear();
        textFieldPiso.clear();
        comboBoxTipo.getSelectionModel().clearSelection();
        checkBoxGastoComun.setSelected(false);
        checkBoxEstacionamiento.setSelected(false);
        checkBoxPatio.setSelected(false);
        textFieldPiso.setDisable(true);
        checkBoxGastoComun.setDisable(true);
        checkBoxEstacionamiento.setDisable(true);
        checkBoxPatio.setDisable(true);
        buttonGuardar.setDisable(false);
        buttonModificar.setDisable(true);
        labelMensaje.setText("");
    }

    public void cargarTabla() {
        tableColumnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnSuperficie.setCellValueFactory(new PropertyValueFactory<>("superficie"));
        tableColumnHabitaciones.setCellValueFactory(new PropertyValueFactory<>("habitaciones"));
        tableColumnCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));
        /* ↓ Inicio de tu código ↓ */
        ObservableList<Vivienda> v = null;
        try {
            v = FXCollections.observableArrayList(new ViviendaRepository().obtenerViviendas());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        tableViewViviendas.setItems(v);
        /* ↑ Fin de tu código ↑ */
    }

    public void mostrarMensaje(String mensaje) {
        labelMensaje.setText(mensaje);
    }

    public void habilitarCamposPortatil(boolean portatil) {
        textFieldEstadoBateria.setDisable(!portatil);
        textFieldEstadoPantalla.setDisable(!portatil);
        textFieldEstadoControles.setDisable(portatil);
        textFieldCantidadControles.setDisable(portatil);
    }

    public void habilitarCamposMesa(boolean mesa) {
        textFieldEstadoBateria.setDisable(mesa);
        textFieldEstadoPantalla.setDisable(mesa);
        textFieldEstadoControles.setDisable(mesa);
        textFieldCantidadControles.setDisable(!mesa);
    }
    public void habilitarCamposAnPiso(boolean piso) {
        textFieldEstadoBateria.setDisable(piso);
        textFieldEstadoPantalla.setDisable(piso);
        textFieldEstadoControles.setDisable(!piso);
        textFieldCantidadControles.setDisable(piso);
    }
}
