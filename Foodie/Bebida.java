package Foodie;

public class Bebida extends ItemMenu {
    private int volumenML;
    public Bebida(String id,String nombre, double precio, int volumenML) {
        super(id,nombre,precio);
        this.volumenML=volumenML;
    }
    public String obtenerDetalles() {
        return "El detalle de su compra es: "+"id :" + getId() +"producto: "+ getNombre() +"Precio: "+ getPrecio()+"Tamaño de la bebida: "+this.volumenML;
    }
}
