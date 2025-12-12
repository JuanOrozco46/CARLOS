package AutoCare;

public class Lavado extends Servicio {
    private boolean lavadoMotor;
    private int costoLavadoM;
    public Lavado(int codigo,int precioBase,String descripcion,boolean lavadoMotor,int costoLavadoM) {
        super(codigo,precioBase,descripcion);
        this.lavadoMotor=lavadoMotor;
        this.costoLavadoM=costoLavadoM;
    }
    public void setLavadoMotor(boolean lavadoMotor) {
        this.lavadoMotor = lavadoMotor;
    }
    public boolean getlavadoMotor(){
        return lavadoMotor;
    }
    @Override
    double costoFinal() {
        if (lavadoMotor) {
            return getPrecioBase()+this.costoLavadoM;
        }
        return getPrecioBase();
    }
}
