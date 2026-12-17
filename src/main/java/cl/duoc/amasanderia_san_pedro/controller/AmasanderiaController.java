package cl.duoc.amasanderia_san_pedro.controller;

import cl.duoc.amasanderia_san_pedro.DAO.PersistenciaException;
import cl.duoc.amasanderia_san_pedro.model.*;
import cl.duoc.amasanderia_san_pedro.repository.AmasanderiaRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.Locale;

public class AmasanderiaController {

    private final AmasanderiaRepository repository = new AmasanderiaRepository();
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML private ComboBox<String> cmbTipos;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPeso;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private CheckBox chkCeliacos;

    @FXML private CheckBox chkChicharrones;
    @FXML private CheckBox chkIntegral;

    @FXML private ComboBox<String> cmbEndulzante;
    @FXML private TextField txtIngredientes;
    @FXML private TextField txtDescripcion;

    @FXML private TextField txtPreparacion;
    @FXML private TextField txtTemperatura;

    @FXML private Button btnGuardar;
    @FXML private Button btnActualizar;


    @FXML private TableView<Producto> tblAmasanderia;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPeso;
    @FXML private TableColumn<Producto, String> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TableColumn<Producto, String> colCeliacos;
    @FXML private TableColumn<Producto, String> colPrecioFinal;
    @FXML private TableColumn<Producto, String> colPrecioTotal;

    private Producto enEdicion;

    @FXML
    private void initialize() {
        cmbTipos.setItems(FXCollections.observableArrayList("Panes", "Repostería", "Masa Congelada"));
        cmbTipos.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        cmbEndulzante.setItems(FXCollections.observableArrayList("Azúcar", "Stevia", "Alulosa", "Sin endulzante"));

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colPeso.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getPeso()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(formatearMoneda(c.getValue().getPrecio())));
        colStock.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getStock()));
        colCeliacos.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isCeliacos() ? "Sí" : "No"));
        colPrecioFinal.setCellValueFactory(c -> new SimpleStringProperty(formatearMoneda(c.getValue().calcularPrecioFinal())));
        colPrecioTotal.setCellValueFactory(c -> new SimpleStringProperty(formatearMoneda(c.getValue().calcularPrecioTotal())));

        tblAmasanderia.setPlaceholder(new Label("No hay productos registrados."));
        tblAmasanderia.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                cargarEnFormulario(newSel);
            }
        });

        limpiarFormulario();
        cargarTabla();
    }


    @FXML
    private void onGuardar() {
        Producto producto;
        try {
            producto = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError("Datos inválidos", e.getMessage());
            return;
        }

        try {
            repository.registrarProducto(producto);
            cargarTabla();
            limpiarFormulario();
            mostrarExito("Registro exitoso", "Producto '" + producto.getNombre() + "' guardado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError("Error de persistencia", e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        if (enEdicion == null) {
            mostrarError("Selección requerida", "Selecciona un producto de la tabla para actualizar.");
            return;
        }

        Producto actualizado;
        try {
            actualizado = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError("Datos inválidos", e.getMessage());
            return;
        }

        try {
            actualizado.setId(enEdicion.getId());
            repository.actualizarProducto(actualizado);
            cargarTabla();
            limpiarFormulario();
            mostrarExito("Actualización exitosa", "Producto '" + actualizado.getNombre() + "' actualizado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError("Error de persistencia", e.getMessage());
        }
    }

    @FXML
    private void onLimpiar() {
        limpiarFormulario();
    }

    @FXML
    private void onEliminar() {
        Producto seleccionado = tblAmasanderia.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selección requerida", "Selecciona un producto de la tabla para eliminar.");
            return;
        }

        try {
            repository.eliminarProducto(seleccionado.getId());
            cargarTabla();
            limpiarFormulario();
            mostrarExito("Eliminación exitosa", "Producto '" + seleccionado.getNombre() + "' eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError("Error de persistencia", e.getMessage());
        }
    }


    private void cargarTabla() {
        try {
            tblAmasanderia.setItems(FXCollections.observableArrayList(repository.listarProductos()));
        } catch (PersistenciaException e) {
            tblAmasanderia.getItems().clear();
            mostrarError("Error al cargar datos", e.getMessage());
        }
    }

    private void cargarEnFormulario(Producto p) {
        enEdicion = p;
        cmbTipos.setDisable(true);
        txtNombre.setText(p.getNombre());
        txtPeso.setText(String.valueOf(p.getPeso()));
        txtPrecio.setText(String.valueOf(p.getPrecio()));
        txtStock.setText(String.valueOf(p.getStock()));
        chkCeliacos.setSelected(p.isCeliacos());

        if (p instanceof Panes pan) {
            cmbTipos.setValue("Panes");
            chkChicharrones.setSelected(pan.isChicharrones());
            chkIntegral.setSelected(pan.isIntegral());
        } else if (p instanceof Reposteria rep) {
            cmbTipos.setValue("Repostería");
            cmbEndulzante.setValue(rep.getEndulzante());
            txtIngredientes.setText(rep.getIngredientes());
            txtDescripcion.setText(rep.getDescripcion());
        } else if (p instanceof Masas_Congeladas maco) {
            cmbTipos.setValue("Masa Congelada");
            txtPreparacion.setText(maco.getPreparacion());
            txtTemperatura.setText(String.valueOf(maco.getTempGuardado()));
        }

        btnGuardar.setDisable(true);
        btnActualizar.setDisable(false);
    }


    private Producto crearDesdeFormulario() {
        String tipo = cmbTipos.getValue();
        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de producto.");
        }

        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        double peso = leerDecimal(txtPeso.getText(), "Peso unitario: debe ser un número válido.");
        double precio = leerDecimal(txtPrecio.getText(), "Precio unitario: debe ser un número válido.");
        int stock = leerEntero(txtStock.getText(), "Stock: debe ser un número entero.");
        boolean celiacos = chkCeliacos.isSelected();

        if ("Panes".equals(tipo)) {
            return new Panes(
                    nombre, peso, precio, stock, celiacos,
                    chkChicharrones.isSelected(),
                    chkIntegral.isSelected()
            );
        } else if ("Repostería".equals(tipo)) {
            String endulzante = cmbEndulzante.getValue();
            if (endulzante == null) {
                throw new IllegalArgumentException("Selecciona un tipo de endulzante.");
            }
            return new Reposteria(
                    nombre, peso, precio, stock, celiacos,
                    endulzante,
                    txtIngredientes.getText().trim(),
                    txtDescripcion.getText().trim()
            );
        } else if ("Masa Congelada".equals(tipo)) {
            double temp = leerDecimal(txtTemperatura.getText(), "Temperatura de guardado: debe ser un número válido.");
            return new Masas_Congeladas(
                    nombre, peso, precio, stock, celiacos,
                    txtPreparacion.getText().trim(),
                    temp
            );
        } else {
            throw new IllegalArgumentException("Tipo de producto no soportado: " + tipo);
        }
    }

    private void actualizarCamposPorTipo() {
        String tipo = cmbTipos.getValue();
        boolean esPan = "Panes".equals(tipo);
        boolean esReposteria = "Repostería".equals(tipo);
        boolean esCongelada = "Masa Congelada".equals(tipo);

        chkChicharrones.setDisable(!esPan);
        chkIntegral.setDisable(!esPan);

        cmbEndulzante.setDisable(!esReposteria);
        txtIngredientes.setDisable(!esReposteria);
        txtDescripcion.setDisable(!esReposteria);

        txtPreparacion.setDisable(!esCongelada);
        txtTemperatura.setDisable(!esCongelada);


    }

    private void limpiarFormulario() {
        enEdicion = null;
        cmbTipos.setDisable(false);
        cmbTipos.setValue(null);

        txtNombre.clear();
        txtPeso.clear();
        txtPrecio.clear();
        txtStock.clear();
        chkCeliacos.setSelected(false);

        chkChicharrones.setSelected(false);
        chkIntegral.setSelected(false);

        cmbEndulzante.setValue(null);
        txtIngredientes.clear();
        txtDescripcion.clear();

        txtPreparacion.clear();
        txtTemperatura.clear();

        btnGuardar.setDisable(false);
        btnActualizar.setDisable(true);

        actualizarCamposPorTipo();
        tblAmasanderia.getSelectionModel().clearSelection();
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private String formatearMoneda(double valor) {
        return String.format(LOCALE_CL, "$%,.0f", valor);
    }

    private void mostrarExito(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}