package AutoCare;

public abstract class Servicio {
    private int codigo;
    private String descripcion;
    private int precioBase;
    public Servicio(int codigo,int precioBase,String descripcion) {
        this.codigo=codigo;
        this.descripcion=descripcion;
        this.precioBase=precioBase;
    }
    public int getCodigo() {
        return codigo;
    }public void setCodigo(int codigo) {
        this.codigo = codigo;
    }public String getDescripcion() {
        return descripcion;
    }public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }public int getPrecioBase() {
        return precioBase;
    }public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }
    abstract double costoFinal();
}
