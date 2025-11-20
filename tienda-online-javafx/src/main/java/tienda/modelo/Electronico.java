package tienda.modelo;

public class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(int codigo, String nombre, double precio, int stock, Proveedor proveedor, int garantiaMeses) {
        super(codigo, nombre, precio, stock, proveedor);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public String toString() {
        return "Electronico{" +
                "codigo=" + getCodigo() +
                ", nombre='" + getNombre() + '\'' +
                ", precio=" + getPrecio() +
                ", stock=" + getStock() +
                ", garantiaMeses=" + garantiaMeses +
                ", proveedor=" + getProveedor() +
                '}';
    }
}