package cl.duoc.amasanderia_san_pedro.model;

public class Panes extends Producto{

    public static final String TIPO = "Panes";

    private boolean chicharrones;
    private boolean integral;

    public Panes(String nombre, double peso, double precio, int stock, boolean celiacos, boolean chicharrones, boolean integral) {
        super(nombre, peso, precio, stock, celiacos);
        this.chicharrones = chicharrones;
        this.integral = integral;
    }

    public boolean isChicharrones() {
        return chicharrones;
    }

    public void setChicharrones(boolean chicharrones) {
        this.chicharrones = chicharrones;
    }

    public boolean isIntegral() {
        return integral;
    }

    public void setIntegral(boolean integral) {
        this.integral = integral;
    }

    @Override
    public String getTipo() {return TIPO;}

    @Override
    public double calcularPrecioFinal(){
        double costo = getPrecio();
        if (chicharrones) {
           costo = costo + 300;
        }
        return costo;
    }
    @Override
    public double calcularPrecioTotal(){
        double costo = getPrecio()* getStock();

        return costo;
    }
}
