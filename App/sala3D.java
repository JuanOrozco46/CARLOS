package App;

public class sala3D extends Reserva {
    private double valorLentes;
    public sala3D(String codigo, String nombrePelicula, double costoBase, double valorLentes) {
        super(codigo, nombrePelicula,costoBase);
        this.valorLentes=valorLentes;
    }
    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " Valor de los Lentes: " + valorLentes + " Pesos";
    }
    @Override
    public double calcularCosto(){
        return getCostoBase() + valorLentes;
    }
}
