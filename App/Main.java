package App;

public class Main {
    public static void main(String[] args) {
        GestorReservas gestor = new GestorReservas(4);
        sala3D s1 = new sala3D("Sala 1", "Saw", 7500,3000 );
        sala3D s2 = new sala3D("Sala2", "Hombres de negro",8000,4000 );
        salaTradicional st1 = new salaTradicional("Sala3", "Rango", 5000, 110);
        salaTradicional st2 =new salaTradicional("Sala 4", "Matix", 6000, 130);
        gestor.agregarReserva(st2);
        gestor.agregarReserva(st1);
        gestor.agregarReserva(s1);
        gestor.agregarReserva(s2);
        
        for (int i = 0; i< gestor.getContador(); i++){
            Reserva r = gestor.getReservas()[i];
            System.out.println(r.obtenerDetalles());
        }
        double total= gestor.mostrarYCalcularTotal();
        System.out.println("Total: " + total);
    }
}
// Saludos Carlitos, Gracias por dejarme plantado jugando Lol... :)