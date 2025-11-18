package Foodie;

public class Main {
    public static void main(String[] args) {
        GestorPedidos gestor = new GestorPedidos(10);
        PlatoComida p1 = new PlatoComida("P1", "Pizza", 25000, false);
        PlatoComida p2 = new PlatoComida("P2", "Ensalada", 15000, true);
        Bebida b1 = new Bebida("B1", "Coca-Cola", 5000, 400);
        Bebida b2 = new Bebida("B2", "Jugo", 6000, 300);
        gestor.agregarItem(p1);
        gestor.agregarItem(p2);
        gestor.agregarItem(b1);
        gestor.agregarItem(b2);
        double total = 0;
        for (int i = 0; i < gestor.getContador(); i++) {
            ItemMenu item = gestor.getPedido()[i];
            System.out.println(item.obtenerDetalles());
            total += item.getPrecio();
        }

        System.out.println("TOTAL: " + total);
    }
}
