package tienda.principal;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import tienda.gestor.GestorTienda;
import tienda.modelo.*;

public class Main extends Application {
    
    private GestorTienda gestor;
    private TabPane tabPane;
    
    @Override
    public void start(Stage primaryStage) {
        gestor = new GestorTienda();
        
        // Crear pestañas principales
        tabPane = new TabPane();
        
        Tab tabProveedores = new Tab("Proveedores");
        tabProveedores.setClosable(false);
        tabProveedores.setContent(crearPanelProveedores());
        
        Tab tabProductos = new Tab("Productos");
        tabProductos.setClosable(false);
        tabProductos.setContent(crearPanelProductos());
        
        tabPane.getTabs().addAll(tabProveedores, tabProductos);
        
        // Configurar escena
        Scene scene = new Scene(tabPane, 900, 600);
        primaryStage.setTitle("Tienda Online - Gestión de Productos");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    // ========== PANEL DE PROVEEDORES ==========
    private BorderPane crearPanelProveedores() {
        BorderPane panel = new BorderPane();
        panel.setPadding(new Insets(10));
        
        // Formulario (izquierda)
        VBox formulario = new VBox(10);
        formulario.setPadding(new Insets(10));
        formulario.setPrefWidth(300);
        
        Label lblTitulo = new Label("Gestión de Proveedores");
        lblTitulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        TextField txtId = new TextField();
        txtId.setPromptText("ID");
        
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");
        
        TextField txtPais = new TextField();
        txtPais.setPromptText("País de Origen");
        
        // Botones
        HBox botones = new HBox(10);
        Button btnAgregar = new Button("Agregar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");
        botones.getChildren().addAll(btnAgregar, btnActualizar, btnEliminar, btnLimpiar);
        
        // Lista de proveedores (derecha)
        ListView<Proveedor> listaProveedores = new ListView<>();
        listaProveedores.setPrefWidth(550);
        
        // Agregar elementos al formulario
        formulario.getChildren().addAll(
            lblTitulo,
            new Label("ID:"), txtId,
            new Label("Nombre:"), txtNombre,
            new Label("País:"), txtPais,
            botones
        );
        
        // Acciones de botones
        btnAgregar.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String nombre = txtNombre.getText();
                String pais = txtPais.getText();
                
                if (nombre.isEmpty() || pais.isEmpty()) {
                    mostrarAlerta("Error", "Todos los campos son obligatorios");
                    return;
                }
                
                Proveedor proveedor = new Proveedor(id, nombre, pais);
                if (gestor.agregarProveedor(proveedor)) {
                    actualizarListaProveedores(listaProveedores);
                    limpiarCamposProveedor(txtId, txtNombre, txtPais);
                    mostrarAlerta("Éxito", "Proveedor agregado correctamente");
                } else {
                    mostrarAlerta("Error", "Ya existe un proveedor con ese ID");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "El ID debe ser un número");
            }
        });
        
        btnActualizar.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String nombre = txtNombre.getText();
                String pais = txtPais.getText();
                
                if (gestor.actualizarProveedor(id, nombre, pais)) {
                    actualizarListaProveedores(listaProveedores);
                    limpiarCamposProveedor(txtId, txtNombre, txtPais);
                    mostrarAlerta("Éxito", "Proveedor actualizado correctamente");
                } else {
                    mostrarAlerta("Error", "No se encontró el proveedor");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "El ID debe ser un número");
            }
        });
        
        btnEliminar.setOnAction(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                if (gestor.eliminarProveedor(id)) {
                    actualizarListaProveedores(listaProveedores);
                    limpiarCamposProveedor(txtId, txtNombre, txtPais);
                    mostrarAlerta("Éxito", "Proveedor eliminado correctamente");
                } else {
                    mostrarAlerta("Error", "No se puede eliminar: proveedor no existe o tiene productos asociados");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "El ID debe ser un número");
            }
        });
        
        btnLimpiar.setOnAction(e -> limpiarCamposProveedor(txtId, txtNombre, txtPais));
        
        // Seleccionar de la lista
        listaProveedores.setOnMouseClicked(e -> {
            Proveedor seleccionado = listaProveedores.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                txtId.setText(String.valueOf(seleccionado.getId()));
                txtNombre.setText(seleccionado.getNombre());
                txtPais.setText(seleccionado.getPaisOrigen());
            }
        });
        
        panel.setLeft(formulario);
        panel.setCenter(listaProveedores);
        
        return panel;
    }
    
    // ========== PANEL DE PRODUCTOS ==========
    private BorderPane crearPanelProductos() {
        BorderPane panel = new BorderPane();
        panel.setPadding(new Insets(10));
        
        // Formulario (izquierda)
        VBox formulario = new VBox(10);
        formulario.setPadding(new Insets(10));
        formulario.setPrefWidth(300);
        
        Label lblTitulo = new Label("Gestión de Productos");
        lblTitulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Tipo de producto
        ComboBox<String> cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Ropa", "Electrónico");
        cmbTipo.setPromptText("Tipo de Producto");
        cmbTipo.setPrefWidth(280);
        
        TextField txtCodigo = new TextField();
        txtCodigo.setPromptText("Código");
        
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");
        
        TextField txtPrecio = new TextField();
        txtPrecio.setPromptText("Precio");
        
        TextField txtStock = new TextField();
        txtStock.setPromptText("Stock");
        
        ComboBox<Proveedor> cmbProveedor = new ComboBox<>();
        cmbProveedor.setPromptText("Seleccionar Proveedor");
        cmbProveedor.setPrefWidth(280);
        
        // Campo específico (Talla o Garantía)
        Label lblEspecifico = new Label("Talla / Garantía:");
        TextField txtEspecifico = new TextField();
        txtEspecifico.setPromptText("Talla (S,M,L,XL) o Garantía (meses)");
        
        // Botones
        HBox botones = new HBox(10);
        Button btnAgregar = new Button("Agregar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");
        botones.getChildren().addAll(btnAgregar, btnActualizar, btnEliminar, btnLimpiar);
        
        // Lista de productos (derecha)
        ListView<Producto> listaProductos = new ListView<>();
        listaProductos.setPrefWidth(550);
        
        // Agregar elementos al formulario
        formulario.getChildren().addAll(
            lblTitulo,
            new Label("Tipo:"), cmbTipo,
            new Label("Código:"), txtCodigo,
            new Label("Nombre:"), txtNombre,
            new Label("Precio:"), txtPrecio,
            new Label("Stock:"), txtStock,
            new Label("Proveedor:"), cmbProveedor,
            lblEspecifico, txtEspecifico,
            botones
        );
        
        // Actualizar combo de proveedores cada vez que se hace click en él
        cmbProveedor.setOnMouseClicked(event -> {
            cmbProveedor.getItems().setAll(gestor.obtenerProveedores());
        });
        
        // Acciones de botones
        btnAgregar.setOnAction(e -> {
            try {
                String tipo = cmbTipo.getValue();
                if (tipo == null) {
                    mostrarAlerta("Error", "Seleccione un tipo de producto");
                    return;
                }
                
                int codigo = Integer.parseInt(txtCodigo.getText());
                String nombre = txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());
                Proveedor proveedor = cmbProveedor.getValue();
                
                if (nombre.isEmpty() || proveedor == null) {
                    mostrarAlerta("Error", "Todos los campos son obligatorios");
                    return;
                }
                
                Producto producto;
                if (tipo.equals("Ropa")) {
                    String talla = txtEspecifico.getText();
                    producto = new Ropa(codigo, nombre, precio, stock, proveedor, talla);
                } else {
                    int garantia = Integer.parseInt(txtEspecifico.getText());
                    producto = new Electronico(codigo, nombre, precio, stock, proveedor, garantia);
                }
                
                if (gestor.agregarProducto(producto)) {
                    actualizarListaProductos(listaProductos);
                    limpiarCamposProducto(txtCodigo, txtNombre, txtPrecio, txtStock, txtEspecifico, cmbTipo, cmbProveedor);
                    mostrarAlerta("Éxito", "Producto agregado correctamente");
                } else {
                    mostrarAlerta("Error", "Ya existe un producto con ese código");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "Verifique los datos numéricos");
            }
        });
        
        btnActualizar.setOnAction(e -> {
            try {
                String tipo = cmbTipo.getValue();
                int codigo = Integer.parseInt(txtCodigo.getText());
                String nombre = txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());
                Proveedor proveedor = cmbProveedor.getValue();
                
                boolean actualizado = false;
                if (tipo.equals("Ropa")) {
                    String talla = txtEspecifico.getText();
                    actualizado = gestor.actualizarRopa(codigo, nombre, precio, stock, proveedor, talla);
                } else {
                    int garantia = Integer.parseInt(txtEspecifico.getText());
                    actualizado = gestor.actualizarElectronico(codigo, nombre, precio, stock, proveedor, garantia);
                }
                
                if (actualizado) {
                    actualizarListaProductos(listaProductos);
                    limpiarCamposProducto(txtCodigo, txtNombre, txtPrecio, txtStock, txtEspecifico, cmbTipo, cmbProveedor);
                    mostrarAlerta("Éxito", "Producto actualizado correctamente");
                } else {
                    mostrarAlerta("Error", "No se encontró el producto");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "Verifique los datos numéricos");
            }
        });
        
        btnEliminar.setOnAction(e -> {
            try {
                int codigo = Integer.parseInt(txtCodigo.getText());
                if (gestor.eliminarProducto(codigo)) {
                    actualizarListaProductos(listaProductos);
                    limpiarCamposProducto(txtCodigo, txtNombre, txtPrecio, txtStock, txtEspecifico, cmbTipo, cmbProveedor);
                    mostrarAlerta("Éxito", "Producto eliminado correctamente");
                } else {
                    mostrarAlerta("Error", "No se encontró el producto");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta("Error", "El código debe ser un número");
            }
        });
        
        btnLimpiar.setOnAction(e -> {
            limpiarCamposProducto(txtCodigo, txtNombre, txtPrecio, txtStock, txtEspecifico, cmbTipo, cmbProveedor);
            cmbProveedor.getItems().setAll(gestor.obtenerProveedores());
        });
        
        // Seleccionar de la lista
        listaProductos.setOnMouseClicked(e -> {
            Producto seleccionado = listaProductos.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                txtCodigo.setText(String.valueOf(seleccionado.getCodigo()));
                txtNombre.setText(seleccionado.getNombre());
                txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
                txtStock.setText(String.valueOf(seleccionado.getStock()));
                cmbProveedor.setValue(seleccionado.getProveedor());
                
                if (seleccionado instanceof Ropa) {
                    cmbTipo.setValue("Ropa");
                    txtEspecifico.setText(((Ropa) seleccionado).getTalla());
                } else if (seleccionado instanceof Electronico) {
                    cmbTipo.setValue("Electrónico");
                    txtEspecifico.setText(String.valueOf(((Electronico) seleccionado).getGarantiaMeses()));
                }
            }
        });
        
        panel.setLeft(formulario);
        panel.setCenter(listaProductos);
        
        return panel;
    }
    
    // ========== MÉTODOS AUXILIARES ==========
    
    private void actualizarListaProveedores(ListView<Proveedor> lista) {
        lista.getItems().setAll(gestor.obtenerProveedores());
    }
    
    private void actualizarListaProductos(ListView<Producto> lista) {
        lista.getItems().setAll(gestor.obtenerProductos());
    }
    
    private void limpiarCamposProveedor(TextField txtId, TextField txtNombre, TextField txtPais) {
        txtId.clear();
        txtNombre.clear();
        txtPais.clear();
    }
    
    private void limpiarCamposProducto(TextField txtCodigo, TextField txtNombre, TextField txtPrecio, 
                                       TextField txtStock, TextField txtEspecifico, 
                                       ComboBox<String> cmbTipo, ComboBox<Proveedor> cmbProveedor) {
        txtCodigo.clear();
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
        txtEspecifico.clear();
        cmbTipo.setValue(null);
        cmbProveedor.setValue(null);
    }
    
    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}