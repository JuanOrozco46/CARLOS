package Foodie;

public class PlatoComida extends ItemMenu{
    private boolean esVegetariano;
    public PlatoComida(String id,String nombre, double precio, boolean esVegetariano) {
        super(id,nombre,precio);
        this.esVegetariano=esVegetariano;
    }
    @Override
    public String obtenerDetalles() {
        return "El detalle de su compra es: "+"id :" + getId() +"producto: "+getNombre()+"Precio: "+ getPrecio()+ "¿Es vegetariano?"+ this.esVegetariano;
    }
}
