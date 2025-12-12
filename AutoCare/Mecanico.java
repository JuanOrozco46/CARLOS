package AutoCare;

public class Mecanico extends Servicio {
    private int complejidad;
    public Mecanico(int codigo,int precioBase,String descripcion, int complejidad) {
        super(codigo, precioBase, descripcion);
        this.complejidad=complejidad;
    }
    public int getComplejidad() {
        return complejidad;
    }
    public void setComplejidad(int complejidad) {
        this.complejidad = complejidad;
    }
    @Override
    double costoFinal() {
        double total = 0;
        switch (complejidad) {
            case 1:
                total = getPrecioBase() +50000;
                break;
            case 2:
                total = getPrecioBase() +150000;
                break;
            case 3:
                total = getPrecioBase() +250000;
                break;
        
            default:
                break;
        }
        return total;
    }
}
