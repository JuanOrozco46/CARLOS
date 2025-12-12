package Productos;

public class RegistrarProducto {
    private int id;
    private String nombre;
    private double precio;
    private int cantidadEnStock;

    public RegistrarProducto(int id, String nombre, double precio, int cantidadEnStock) {
        this.cantidadEnStock= cantidadEnStock;
        this.id= id;
        this.nombre= nombre;
        this.precio = precio;
    }
    public int getCantidadEnStock() {
        return cantidadEnStock;
    }public void setCantidadEnStock(int cantidadEnStock) {
        this.cantidadEnStock = cantidadEnStock;
    }public int getId() {
        return id;
    }public void setId(int id) {
        this.id = id;
    }public String getNombre() {
        return nombre;
    }public void setNombre(String nombre) {
        this.nombre = nombre;
    }public double getPrecio() {
        return precio;
    }public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio + " | Stock: " + cantidadEnStock;
    }
}
