package cl.duoc.playnow.examen_final.controller;


import cl.duoc.inmobiliaria.model.Casa;
import cl.duoc.inmobiliaria.model.Departamento;
import cl.duoc.inmobiliaria.model.Vivienda;
import cl.duoc.inmobiliaria.repository.ViviendaRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.sql.Types;

public class ViviendaController {
    @FXML private TextField textFieldId;
    @FXML private TextField textFieldCodigo;
    @FXML private Label labelId;
    @FXML private Label labelCodigo;
    @FXML private Label labelTitulo;
    @FXML private Label labelTipo;
    @FXML private Label labelSuperficie;
    @FXML private Label labelHabitaciones;
    @FXML private Label labelDepartamento;
    @FXML private Label labelPiso;
    @FXML private Label labelCasa;
    @FXML private Label labelMensaje;
    @FXML private ComboBox<String> comboBoxTipo;
    @FXML private TextField textFieldSuperficie;
    @FXML private TextField textFieldHabitaciones;
    @FXML private TextField textFieldPiso;
    @FXML private CheckBox checkBoxGastoComun;
    @FXML private CheckBox checkBoxEstacionamiento;
    @FXML private CheckBox checkBoxPatio;
    @FXML private Button buttonGuardar;
    @FXML private Button buttonBuscar;
    @FXML private Button buttonModificar;
    @FXML private Button buttonEliminar;
    @FXML private TableView<Vivienda> tableViewViviendas;
    @FXML private TableColumn<Vivienda,Integer> tableColumnId;
    @FXML private TableColumn<Vivienda,String> tableColumnCodigo;
    @FXML private TableColumn<Vivienda,String> tableColumnTipo;
    @FXML private TableColumn<Vivienda,Double> tableColumnSuperficie;
    @FXML private TableColumn<Vivienda,Integer> tableColumnHabitaciones;
    @FXML private TableColumn<Vivienda,Double> tableColumnCosto;

    @FXML
    private void initialize() {
        /*algo por aquí?*/
        cargarTabla();
        /* ↑ ↑ ↑ ↑ ↑ ↑ ↑ */
        comboBoxTipo.getItems().setAll("Departamento","Casa");
        comboBoxTipo.setOnAction(e -> {
            String tipo = comboBoxTipo.getValue();
            if ("Departamento".equals(tipo)) {
                habilitarCampos(true);
            } else if ("Casa".equals(tipo)) {
                habilitarCampos(false);
            }
        });
    }

    @FXML
    private void guardarVivienda() {
        try {
            String tipo = comboBoxTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de vivienda");
                return;
            }

            Vivienda v;
            //int id = Integer.parseInt(textFieldId.getText());
            String codigo = textFieldCodigo.getText();
            double superficie = Double.parseDouble(textFieldSuperficie.getText());
            int habitaciones = Integer.parseInt(textFieldHabitaciones.getText());

            if ("Departamento".equals(tipo)) {
                int piso = Integer.parseInt(textFieldPiso.getText());
                boolean gastoComun = checkBoxGastoComun.isSelected();
                boolean estacionamiento = checkBoxEstacionamiento.isSelected();
                v = new Departamento(codigo,superficie,habitaciones,piso,gastoComun);
                if (estacionamiento)
                    ((Departamento) v).asignarEstacionamiento();
            } else {
                boolean patio = checkBoxPatio.isSelected();
                v = new Casa(codigo,superficie,habitaciones,patio);
            }
            /* ↓ Inicio de tu código ↓ */
            boolean resp = new ViviendaRepository().agregarVivienda(v);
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

    public void habilitarCampos(boolean departamento) {
        textFieldPiso.setDisable(!departamento);
        checkBoxGastoComun.setDisable(!departamento);
        checkBoxEstacionamiento.setDisable(!departamento);
        checkBoxPatio.setDisable(departamento);
    }
}
