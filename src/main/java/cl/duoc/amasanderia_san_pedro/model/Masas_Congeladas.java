package cl.duoc.amasanderia_san_pedro.model;

public class Masas_Congeladas extends Producto{

    public static final String TIPO = "Masa_congelada";

    private double tempGuardado;
    private String preparacion;

    public Masas_Congeladas (String nombre, double peso, double precio, int stock,boolean celiacos, String preparacion, double tempGuardado) {
        super (nombre, peso, precio, stock, celiacos);
        setTempGuardado(tempGuardado);
        setPreparacion(preparacion);
    }

    public double getTempGuardado() {
        return tempGuardado;
    }

    public void setTempGuardado(double tempGuardado) {
        this.tempGuardado = tempGuardado;
    }

    public String getPreparacion() {
        return preparacion;
    }

    public void setPreparacion(String preparacion) {
        this.preparacion = preparacion;
    }
    @Override
    public String getTipo(){return TIPO;}

    @Override
    public double calcularPrecioFinal(){
        double costo = getPrecio();
        if (tempGuardado <= -10) {
            costo += getPrecio() * 0.10;
        }
        return costo;
    }
    @Override
    public double calcularPrecioTotal(){
        double costo = getPrecio()* getStock();

        return costo;
    }
}
