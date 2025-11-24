package App;

public class Reserva {
    private String codigo;
    private String nombrePelicula;
    private double CostoBase;

    public Reserva(String codigo,String nombrePelicula, double costoBase) {
        this.CostoBase=costoBase;
        this.codigo=codigo;
        this.nombrePelicula=nombrePelicula;
    }
    public String getCodigo() {
        return codigo;
    }public double getCostoBase() {
        return CostoBase;
    }public void setCostoBase(double costoBase) {
        CostoBase = costoBase;
    }public String getNombrePelicula() {
        return nombrePelicula;
    }public void setNombrePelicula(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }
    public String obtenerDetalles(){
        return "Codigo: " + codigo + " Pelicula: " + nombrePelicula + " Costo Base: " + getCostoBase();
    }
    public double  calcularCosto(){
        return getCostoBase();
    }
}
