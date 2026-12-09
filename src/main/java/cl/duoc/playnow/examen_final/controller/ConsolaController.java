package cl.duoc.playnow.examen_final.controller;

import cl.duoc.playnow.examen_final.model.*;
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
    public Label labelIdDuenio;
    public ComboBox<String> comboBoxIdDuenio;
    public Label labelDatosDuenio;
    public Label labelNombreDuenio;
    public TextField textFieldNombreDuenio;
    public Label labelRutDuenio;
    public TextField textFieldRutDuenio;
    public Label labelTelefonoDuenio;
    public TextField textFieldTelefonoDuenio;
    public DatePicker datePickerFechaNacDuenio;
    public Label labelFechaNacDuenio;
    public Button buttonGuardarDuenio;
    public Button buttonAgregarDuenio;
    public ComboBox<String> comboBoxEstadoConsola;
    public TableColumn<Consola, String> tableColumnRutDuenioConsola;
    public Label labelRutDuenioConsola;
    public TextField textFieldRutDuenioConsola;


    @FXML
    private void initialize() {
        cargarTabla();
        comboBoxTipo.getItems().setAll("Portatil", "Mesa", "Anclada Piso");
        comboBoxEstadoConsola.getItems().setAll("Recibido", "En Revisión", "En Mantenimiento", "Mantenimiento Completo", "Obsoleto", "Reparable", "Reparado", "En Funcionamiento", "Activo");
        comboBoxTipo.setOnAction(e -> {
            String tipo = comboBoxTipo.getValue();
            if ("Portatil".equals(tipo)) {
                habilitarCamposPortatil(true);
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
    private void agregarDuenio() {
        habilitarCamposDuenio(true);
    }

    @FXML
    private void guardarDuenio() {
        try {
            String rut = textFieldRutDuenio.getText().trim();
            String nombre = textFieldNombreDuenio.getText().trim();
            String telTexto = textFieldTelefonoDuenio.getText().trim();
            LocalDate fechaNacimiento = datePickerFechaNacDuenio.getValue();

            if (rut.isEmpty() || nombre.isEmpty() || telTexto.isEmpty() || fechaNacimiento == null) {
                mostrarMensaje("Debe completar todos los datos del dueño.");
                return;
            }

            int telefono = Integer.parseInt(telTexto);
            Duenio d = new Duenio(rut, nombre, telefono, fechaNacimiento);
            boolean resp = new PlayNowRepository().agregarDuenio(d);

            if (resp) {
                limpiarDuenio();
                textFieldRutDuenioConsola.setText(rut); // Pasa el mismo RUT al campo de consola
                mostrarMensaje("Dueño agregado!");
            } else {
                mostrarMensaje("Dueño no agregado.");
            }
        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir solo números en el teléfono (ej: 912345678).");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }
    @FXML
    private void guardarConsola() {
        try {
            String tipoConsola = comboBoxTipo.getValue();
            if (tipoConsola == null || tipoConsola.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de Consola");
                return;
            }

            String rutDuenio = textFieldRutDuenioConsola.getText().trim();
            if (rutDuenio.isEmpty()) {
                mostrarMensaje("Debe ingresar el RUT del dueño.");
                return;
            }

            Consola c = null;
            String codigo = textFieldCodigo.getText();
            String marca = textFieldMarca.getText();
            String anioFab = textFieldAnioFab.getText();
            String modelo = textFieldModelo.getText();
            LocalDate fechaUltimaMantencion = datePickerFechaUltimaMantencion.getValue();
            String nombreConsola = textFieldNombreConsola.getText();
            String estadoConsola = comboBoxEstadoConsola.getValue();

            if ("Portatil".equals(tipoConsola)) {
                boolean seConectaTv = checkBoxSeConcetaTv.isSelected();
                String estadoBateria = textFieldEstadoBateria.getText();
                String estadoPantalla = textFieldEstadoPantalla.getText();
                c = new Portatil(codigo,marca,anioFab,modelo,fechaUltimaMantencion, nombreConsola, estadoConsola, seConectaTv, estadoBateria, estadoPantalla, rutDuenio);
                if (checkBoxSeConcetaTv.isSelected()) {
                    ((Portatil) c).calcularCostoMantencion();
                }
            } else if ("Mesa".equals(tipoConsola)) {
                int cantidadControles = Integer.parseInt(textFieldCantidadControles.getText());
                boolean lectorDisco = checkBoxLectorDisco.isSelected();
                c = new Mesa(codigo,marca,anioFab,modelo,fechaUltimaMantencion, nombreConsola, estadoConsola, cantidadControles, lectorDisco, rutDuenio);
            } else if ("Anclada Piso".equals(tipoConsola)) {
                String estadoControles = textFieldEstadoControles.getText();
                c = new AnPiso(codigo,marca,anioFab,modelo,fechaUltimaMantencion, nombreConsola, estadoConsola, estadoControles, rutDuenio);
            }
            try {
                boolean resp = new PlayNowRepository().agregarConsola(c);
                if (resp) {
                    mostrarMensaje("Consola agregada!");
                    limpiar();
                    cargarTabla();
                } else {
                    mostrarMensaje("No se pudo agregar la consola (verifique el límite por dueño o código duplicado).");
                }
            } catch (SQLException ex) {
                mostrarMensaje("Error de base de datos: " + ex.getMessage());
            }
        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir números en campos numéricos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void modificarConsola() {
        try {
            String tipoConsola = comboBoxTipo.getValue();
            if (tipoConsola == null || tipoConsola.isEmpty()) {
                mostrarMensaje("Debe seleccionar el tipo de Consola");
                return;
            }

            LocalDate fechaUltimaMantencion = datePickerFechaUltimaMantencion.getValue();
            if (fechaUltimaMantencion == null) {
                mostrarMensaje("Debe seleccionar la fecha de última mantención");
                return;
            }

            Consola c = null;
            String codigo = textFieldCodigo.getText();
            String marca = textFieldMarca.getText();
            String anioFab = String.valueOf(Integer.parseInt(textFieldAnioFab.getText()));
            String modelo = textFieldModelo.getText();
            String nombreConsola = textFieldNombreConsola.getText();
            String estadoConsola = comboBoxEstadoConsola.getValue();
            String rutDuenio = textFieldRutDuenio.getText();

            if ("Portatil".equals(tipoConsola)) {
                boolean seConectaTv = checkBoxSeConcetaTv.isSelected();
                String estadoBateria = textFieldEstadoBateria.getText();
                String estadoPantalla = textFieldEstadoPantalla.getText();
                c = new Portatil(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombreConsola, estadoConsola, seConectaTv, estadoBateria, estadoPantalla, rutDuenio);
                if (seConectaTv) {
                    ((Portatil) c).calcularCostoMantencion();
                }
            } else if ("Mesa".equals(tipoConsola)) {
                int cantidadControles = Integer.parseInt(textFieldCantidadControles.getText());
                boolean lectorDisco = checkBoxLectorDisco.isSelected();
                c = new Mesa(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombreConsola, estadoConsola, cantidadControles, lectorDisco, rutDuenio);
            } else if ("Anclada Piso".equals(tipoConsola)) {
                String estadoControles = textFieldEstadoControles.getText(); // Revisa que este fx:id coincida con tu FXML
                c = new AnPiso(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombreConsola, estadoConsola, estadoControles, rutDuenio);
            } else {
                mostrarMensaje("Tipo de consola no válido");
                return;
            }

            boolean resp = new PlayNowRepository().modificarConsola(c);
            if (resp) {
                mostrarMensaje("Consola Modificada!");
                limpiar();
                cargarTabla();
                buttonModificar.setDisable(true);
                buttonGuardar.setDisable(false);
            } else {
                mostrarMensaje("Consola no encontrada");
            }
        } catch (NumberFormatException ex) {
            mostrarMensaje("Debe escribir números en campos numéricos");
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }
    @FXML
    private void eliminarConsola() {
        try {
            Consola c = tableViewConsolas.getSelectionModel().getSelectedItem();
            if (c == null) {
                mostrarMensaje("Debe seleccionar una Consola de la tabla.");
                return;
            }
            int id = c.getIdConsola();
            boolean resp = new PlayNowRepository().eliminarConsola(id);
            if (resp){
                mostrarMensaje("Consola eliminada!");
                limpiar();
                cargarTabla();
            }else{
                mostrarMensaje("Consola no encontrada");
            }
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML
    private void buscarConsola() {
        try {
            Consola c = tableViewConsolas.getSelectionModel().getSelectedItem();
            if (c == null) {
                mostrarMensaje("Debe seleccionar una Consola de la tabla.");
                return;
            }
            int id = c.getIdConsola();
            buttonModificar.setDisable(false);
            buttonGuardar.setDisable(true);
            /* ↓ Inicio de tu código ↓ */
            c = new PlayNowRepository().obtenerConsola(id);
            if (c == null){
                mostrarMensaje("La Consola no existe");
            }

            textFieldCodigo.setText(c.getCodigoFabrica());
            textFieldMarca.setText(c.getMarca());
            textFieldAnioFab.setText(String.valueOf(c.getAnioFabricacion()));
            textFieldModelo.setText(c.getModelo());
            datePickerFechaUltimaMantencion.setValue(c.getFecha_ultima_mantencion().toLocalDate());
            textFieldNombreConsola.setText(c.getNombreConsola());
            if (c instanceof Portatil){
                textFieldEstadoBateria.setText(((Portatil)c).getEstadoBateria());
                textFieldEstadoPantalla.setText(((Portatil)c).getEstadoPantalla());
            } else if (c instanceof Mesa){
                textFieldCantidadControles.setText(String.valueOf(((Mesa)c).getCantidadControles()));
            } else if (c instanceof AnPiso) {
                textFieldEstadoControles.setText(String.valueOf(((AnPiso)c).getEstadoControles()));
            }
        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    public void limpiar() {
        textFieldId.clear();
        textFieldCodigo.clear();
        textFieldMarca.clear();
        textFieldAnioFab.clear();
        textFieldModelo.clear();
        textFieldNombreConsola.clear();
        comboBoxEstadoConsola.getSelectionModel().clearSelection();
        textFieldEstadoBateria.clear();
        textFieldEstadoPantalla.clear();
        comboBoxTipo.getSelectionModel().clearSelection();
        checkBoxLectorDisco.setSelected(false);
        checkBoxSeConcetaTv.setSelected(false);
        textFieldCantidadControles.clear();
        buttonGuardar.setDisable(false);
        buttonModificar.setDisable(true);
        labelMensaje.setText("");
        datePickerFechaUltimaMantencion.setValue(null);
        comboBoxEstadoConsola.getSelectionModel().clearSelection();
        textFieldRutDuenioConsola.setText("");
    }

    public void limpiarDuenio() {
        textFieldNombreDuenio.setText("");
        textFieldRutDuenio.setText("");
        textFieldAnioFab.setText("");
        textFieldTelefonoDuenio.setText("");
        datePickerFechaNacDuenio.setValue(null);
    }

    public void cargarTabla() {
        tableColumnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoFabrica"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        tableColumnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        tableColumnCostoMantencion.setCellValueFactory(new PropertyValueFactory<>("costo"));
        tableColumnAnioFab.setCellValueFactory(new PropertyValueFactory<>("anioFabricacion"));
        tableColumnCantidadControles.setCellValueFactory(new PropertyValueFactory<>("cantidadControles"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnFecUltMant.setCellValueFactory(new PropertyValueFactory<>("fecha_ultima_mantencion"));
        tableColumnEstadoBateria.setCellValueFactory(new PropertyValueFactory<>("estadoBateria"));
        tableColumnEstadoConsola.setCellValueFactory(new PropertyValueFactory<>("estadoConsola"));
        tableColumnEstadoControles.setCellValueFactory(new PropertyValueFactory<>("estadoControles"));
        tableColumnEstadoPantalla.setCellValueFactory(new PropertyValueFactory<>("estadoPantalla"));
        tableColumnNombreConsola.setCellValueFactory(new PropertyValueFactory<>("nombreConsola"));
        tableColumnRutDuenioConsola.setCellValueFactory(new PropertyValueFactory<>("rutDuenioConsola"));

        /* ↓ Inicio de tu código ↓ */
        ObservableList<Consola> c = null;
        try {
            c = FXCollections.observableArrayList(new PlayNowRepository().obtenerConsolas());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        tableViewConsolas.setItems(c);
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

    public void habilitarCamposDuenio(boolean duenio) {
        textFieldTelefonoDuenio.setDisable(!duenio);
        textFieldRutDuenio.setDisable(!duenio);
        textFieldNombreDuenio.setDisable(!duenio);
        datePickerFechaNacDuenio.setDisable(!duenio);
    }
}
