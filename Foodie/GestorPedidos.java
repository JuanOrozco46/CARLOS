package Foodie;

public class GestorPedidos {
    private ItemMenu[] pedido;
    private int contador;

    public GestorPedidos(int tamaño) {
        pedido = new ItemMenu[tamaño];
        contador = 0;
    }

    public void agregarItem(ItemMenu item) {
        if (contador < pedido.length) {
            pedido[contador] = item;
            contador++;
        } else {
            System.out.println("No puede pedir más");
        }
        
    }
    public ItemMenu[] getPedido() {
        return pedido;
    }

    public int getContador() {
        return contador;
    }
}