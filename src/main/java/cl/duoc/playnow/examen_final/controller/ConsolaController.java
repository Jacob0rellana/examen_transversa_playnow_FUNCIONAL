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
import java.util.ArrayList;
import java.util.Date;

public class ConsolaController {
    public Label labelTitulo;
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
    public TableColumn <Consola, Boolean> tableColumnTieneLecDisco;
    public TableColumn <Consola, Boolean> tableColumnSeConectaTv;


    @FXML
    private void initialize() {
        cargarTabla();
        comboBoxEstadoConsola.getItems().setAll("Recibido", "En Revisión", "En Mantenimiento", "Mantenimiento Completo", "Obsoleto", "Reparable", "Reparado", "En Funcionamiento", "Activo");
        comboBoxTipo.getItems().setAll("Portatil", "Mesa", "Anclada Piso");
        comboBoxTipo.setOnAction(e -> {
            String tipo = comboBoxTipo.getValue();
            if ("Portatil".equals(tipo)) {
                habilitarCamposPortatil(true);
                habilitarCamposMesa(false);
                habilitarCamposAnPiso(false);
            } else if ("Mesa".equals(tipo)) {
                habilitarCamposPortatil(false);
                habilitarCamposMesa(true);
                habilitarCamposAnPiso(false);
            } else if ("Anclada Piso".equals(tipo)) {
                habilitarCamposPortatil(false);
                habilitarCamposMesa(false);
                habilitarCamposAnPiso(true);
            } else {
                habilitarCamposPortatil(false);
                habilitarCamposMesa(false);
                habilitarCamposAnPiso(false);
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
                    limpiar();
                    cargarTabla();
                    mostrarMensaje("Consola agregada!");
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
            String rutDuenio = textFieldRutDuenioConsola.getText().trim();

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
                limpiar();
                cargarTabla();
                mostrarMensaje("Consola agregada!");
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
            if (resp) {
                limpiar();
                cargarTabla();
                mostrarMensaje("Consola agregada!");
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
            String rut = textFieldRutDuenioConsola.getText().trim();
            if (rut.isEmpty()) {
                cargarTabla();
                mostrarMensaje("Mostrando todas las consolas. Ingrese un RUT para filtrar.");
                return;
            }

            ArrayList<Consola> encontradas = new PlayNowRepository().obtenerConsolasPorRut(rut);

            if (encontradas.isEmpty()) {
                mostrarMensaje("No se encontraron consolas para el RUT " + rut);
                return;
            }

            // Muestra en el TableView todas las consolas del dueño (1 a 3)
            tableViewConsolas.setItems(FXCollections.observableArrayList(encontradas));
            tableViewConsolas.refresh();

            // Carga la primera en el formulario y habilita Modificar
            cargarConsolaEnFormulario(encontradas.get(0));
            buttonModificar.setDisable(false);
            buttonGuardar.setDisable(true);
            mostrarMensaje("Se encontraron " + encontradas.size() + " consola(s) para el RUT " + rut + ".");
        } catch (Exception ex) {
            ex.printStackTrace();
            mostrarMensaje("Error al buscar: " + ex.getMessage());
        }
    }

    private void cargarConsolaEnFormulario(Consola c) {
        textFieldRutDuenioConsola.setText(c.getRutDuenioConsola());
        textFieldCodigo.setText(c.getCodigoFabrica());
        textFieldMarca.setText(c.getMarca());
        textFieldAnioFab.setText(String.valueOf(c.getAnioFabricacion()));
        textFieldModelo.setText(c.getModelo());
        textFieldNombreConsola.setText(c.getNombreConsola());
        comboBoxEstadoConsola.setValue(c.getEstadoConsola());
        datePickerFechaUltimaMantencion.setValue(
                c.getFecha_ultima_mantencion() != null ? c.getFecha_ultima_mantencion().toLocalDate() : null
        );

        if (c instanceof Portatil p) {
            comboBoxTipo.setValue("Portatil");
            habilitarCamposPortatil(true);
            habilitarCamposMesa(false);
            habilitarCamposAnPiso(false);
            textFieldEstadoBateria.setText(p.getEstadoBateria());
            textFieldEstadoPantalla.setText(p.getEstadoPantalla());
            checkBoxSeConcetaTv.setSelected(p.isSeConectaTv());
        } else if (c instanceof Mesa m) {
            comboBoxTipo.setValue("Mesa");
            habilitarCamposPortatil(false);
            habilitarCamposMesa(true);
            habilitarCamposAnPiso(false);
            textFieldCantidadControles.setText(String.valueOf(m.getCantidadControles()));
            checkBoxLectorDisco.setSelected(m.isLectorDisco());
        } else if (c instanceof AnPiso a) {
            comboBoxTipo.setValue("Anclada Piso");
            habilitarCamposPortatil(false);
            habilitarCamposMesa(false);
            habilitarCamposAnPiso(true);
            textFieldEstadoControles.setText(a.getEstadoControles());
        }
    }

    public void limpiar() {
        if (textFieldId != null) {
            textFieldId.clear();
        }
        textFieldCodigo.clear();
        textFieldMarca.clear();
        textFieldAnioFab.clear();
        textFieldModelo.clear();
        textFieldNombreConsola.clear();
        comboBoxEstadoConsola.getSelectionModel().clearSelection();
        textFieldEstadoBateria.clear();
        textFieldEstadoPantalla.clear();
        textFieldEstadoControles.clear();
        comboBoxTipo.getSelectionModel().clearSelection();
        checkBoxLectorDisco.setSelected(false);
        checkBoxSeConcetaTv.setSelected(false);
        textFieldCantidadControles.clear();
        buttonGuardar.setDisable(false);
        buttonModificar.setDisable(true);
        datePickerFechaUltimaMantencion.setValue(null);
        textFieldRutDuenioConsola.clear();
    }

    public void limpiarDuenio() {
        textFieldNombreDuenio.setText("");
        textFieldRutDuenio.setText("");
        textFieldTelefonoDuenio.setText("");
        datePickerFechaNacDuenio.setValue(null);
    }

    public void cargarTabla() {
        try {
            tableColumnId.setCellValueFactory(new PropertyValueFactory<>("idConsola"));
            tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoFabrica"));
            tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            tableColumnMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
            tableColumnModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
            tableColumnCostoMantencion.setCellValueFactory(new PropertyValueFactory<>("costo"));
            tableColumnAnioFab.setCellValueFactory(new PropertyValueFactory<>("anioFabricacion"));
            tableColumnCantidadControles.setCellValueFactory(new PropertyValueFactory<>("cantidadControles"));
            tableColumnFecUltMant.setCellValueFactory(new PropertyValueFactory<>("fecha_ultima_mantencion"));
            tableColumnEstadoBateria.setCellValueFactory(new PropertyValueFactory<>("estadoBateria"));
            tableColumnEstadoConsola.setCellValueFactory(new PropertyValueFactory<>("estadoConsola"));
            tableColumnEstadoControles.setCellValueFactory(new PropertyValueFactory<>("estadoControles"));
            tableColumnEstadoPantalla.setCellValueFactory(new PropertyValueFactory<>("estadoPantalla"));
            tableColumnNombreConsola.setCellValueFactory(new PropertyValueFactory<>("nombreConsola"));
            tableColumnRutDuenioConsola.setCellValueFactory(new PropertyValueFactory<>("rutDuenioConsola"));
            tableColumnSeConectaTv.setCellValueFactory(new PropertyValueFactory<>("seConectaTv"));
            tableColumnTieneLecDisco.setCellValueFactory(new PropertyValueFactory<>("lectorDisco"));

            ObservableList<Consola> c = FXCollections.observableArrayList(new PlayNowRepository().obtenerConsolas());
            tableViewConsolas.setItems(c);
            tableViewConsolas.refresh();
        } catch (Exception ex) {
            ex.printStackTrace();
            mostrarMensaje("Error al cargar tabla: " + ex.getMessage());
        }
    }

    public void mostrarMensaje(String mensaje) {
        labelMensaje.setText(mensaje);
    }

    public void habilitarCamposPortatil(boolean habilitar) {
        textFieldEstadoBateria.setDisable(!habilitar);
        textFieldEstadoPantalla.setDisable(!habilitar);
        checkBoxSeConcetaTv.setDisable(!habilitar);
    }

    public void habilitarCamposMesa(boolean habilitar) {
        textFieldCantidadControles.setDisable(!habilitar);
        checkBoxLectorDisco.setDisable(!habilitar);
    }

    public void habilitarCamposAnPiso(boolean habilitar) {
        textFieldEstadoControles.setDisable(!habilitar);
    }

    public void habilitarCamposDuenio(boolean duenio) {
        textFieldTelefonoDuenio.setDisable(!duenio);
        textFieldRutDuenio.setDisable(!duenio);
        textFieldNombreDuenio.setDisable(!duenio);
        datePickerFechaNacDuenio.setDisable(!duenio);
    }
}
