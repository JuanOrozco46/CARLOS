package App;

public class GestorReservas {
    private Reserva[] reservas;
    private int contador;

    public GestorReservas(int tamaño) {
        reservas = new Reserva[tamaño];
        contador = 0;
    }

    public void agregarReserva(Reserva r) {
        if (contador < reservas.length) {
            reservas[contador] = r;
            contador++;
        } else {
            System.out.println("No puede hacer más reservas");
        }
        
    }
    public double mostrarYCalcularTotal() {
    double total = 0;

    for (int i = 0; i < contador; i++) {
        System.out.println(reservas[i].obtenerDetalles());
        total += reservas[i].calcularCosto();  // POLIMORFISMO ♛
    }

    return total;
    }
    public Reserva[] getReservas() {
        return reservas;
    }

    public int getContador() {
        return contador;
    }
}
