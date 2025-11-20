package tienda.gestor;

import java.util.ArrayList;
import java.util.List;

import tienda.modelo.Electronico;
import tienda.modelo.Producto;
import tienda.modelo.Proveedor;
import tienda.modelo.Ropa;

public class GestorTienda {
    private List<Proveedor> proveedores;
    private List<Producto> productos;

    public GestorTienda() {
        this.proveedores = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    // ========== CRUD PROVEEDORES ==========
    
    // CREATE - Agregar proveedor
    public boolean agregarProveedor(Proveedor proveedor) {
        if (buscarProveedorPorId(proveedor.getId()) != null) {
            return false; // Ya existe
        }
        return proveedores.add(proveedor);
    }

    // READ - Obtener todos los proveedores
    public List<Proveedor> obtenerProveedores() {
        return new ArrayList<>(proveedores);
    }

    // READ - Buscar proveedor por ID
    public Proveedor buscarProveedorPorId(int id) {
        for (Proveedor p : proveedores) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // UPDATE - Actualizar proveedor
    public boolean actualizarProveedor(int id, String nombre, String paisOrigen) {
        Proveedor proveedor = buscarProveedorPorId(id);
        if (proveedor != null) {
            proveedor.setNombre(nombre);
            proveedor.setPaisOrigen(paisOrigen);
            return true;
        }
        return false;
    }

    // DELETE - Eliminar proveedor
    public boolean eliminarProveedor(int id) {
        Proveedor proveedor = buscarProveedorPorId(id);
        if (proveedor != null) {
            // Verificar que no tenga productos asociados
            for (Producto p : productos) {
                if (p.getProveedor().getId() == id) {
                    return false; // No se puede eliminar, tiene productos
                }
            }
            return proveedores.remove(proveedor);
        }
        return false;
    }

    // ========== CRUD PRODUCTOS ==========
    
    // CREATE - Agregar producto
    public boolean agregarProducto(Producto producto) {
        if (buscarProductoPorCodigo(producto.getCodigo()) != null) {
            return false; // Ya existe
        }
        return productos.add(producto);
    }

    // READ - Obtener todos los productos
    public List<Producto> obtenerProductos() {
        return new ArrayList<>(productos);
    }

    // READ - Obtener solo productos de tipo Ropa
    public List<Producto> obtenerRopa() {
        List<Producto> ropas = new ArrayList<>();
        for (Producto p : productos) {
            if (p instanceof Ropa) {
                ropas.add(p);
            }
        }
        return ropas;
    }

    // READ - Obtener solo productos de tipo Electronico
    public List<Producto> obtenerElectronicos() {
        List<Producto> electronicos = new ArrayList<>();
        for (Producto p : productos) {
            if (p instanceof Electronico) {
                electronicos.add(p);
            }
        }
        return electronicos;
    }

    // READ - Buscar producto por código
    public Producto buscarProductoPorCodigo(int codigo) {
        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    // UPDATE - Actualizar producto
    public boolean actualizarProducto(int codigo, String nombre, double precio, int stock, Proveedor proveedor) {
        Producto producto = buscarProductoPorCodigo(codigo);
        if (producto != null) {
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setStock(stock);
            producto.setProveedor(proveedor);
            return true;
        }
        return false;
    }

    // UPDATE - Actualizar Ropa (incluye talla)
    public boolean actualizarRopa(int codigo, String nombre, double precio, int stock, Proveedor proveedor, String talla) {
        Producto producto = buscarProductoPorCodigo(codigo);
        if (producto instanceof Ropa) {
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setStock(stock);
            producto.setProveedor(proveedor);
            ((Ropa) producto).setTalla(talla);
            return true;
        }
        return false;
    }

    // UPDATE - Actualizar Electronico (incluye garantía)
    public boolean actualizarElectronico(int codigo, String nombre, double precio, int stock, Proveedor proveedor, int garantiaMeses) {
        Producto producto = buscarProductoPorCodigo(codigo);
        if (producto instanceof Electronico) {
            producto.setNombre(nombre);
            producto.setPrecio(precio);
            producto.setStock(stock);
            producto.setProveedor(proveedor);
            ((Electronico) producto).setGarantiaMeses(garantiaMeses);
            return true;
        }
        return false;
    }

    // DELETE - Eliminar producto
    public boolean eliminarProducto(int codigo) {
        Producto producto = buscarProductoPorCodigo(codigo);
        if (producto != null) {
            return productos.remove(producto);
        }
        return false;
    }
}