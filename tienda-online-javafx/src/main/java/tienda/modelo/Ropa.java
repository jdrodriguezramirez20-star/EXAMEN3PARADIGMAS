package tienda.modelo;

public class Ropa extends Producto {
    private String talla;

    public Ropa(int codigo, String nombre, double precio, int stock, Proveedor proveedor, String talla) {
        super(codigo, nombre, precio, stock, proveedor);
        this.talla = talla;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    @Override
    public String toString() {
        return "Ropa{" +
                "codigo=" + getCodigo() +
                ", nombre='" + getNombre() + '\'' +
                ", precio=" + getPrecio() +
                ", stock=" + getStock() +
                ", talla='" + talla + '\'' +
                ", proveedor=" + getProveedor() +
                '}';
    }
}
