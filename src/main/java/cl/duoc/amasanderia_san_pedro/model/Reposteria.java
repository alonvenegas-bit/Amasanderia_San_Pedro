package cl.duoc.amasanderia_san_pedro.model;

public class Reposteria extends Producto {

    public static final String TIPO = "Reposteria";


    private String endulzante;
    private String ingredientes;
    private String descripcion;

    public Reposteria(String nombre, double peso, double precio, int stock, boolean celiacos, String endulzante, String ingredientes, String descripcion) {
        super(nombre, peso, precio, stock, celiacos);
        setEndulzante(endulzante);
        setIngredientes(ingredientes);
        setDescripcion(descripcion);
    }

    public String getEndulzante() {
        return endulzante;
    }

    public void setEndulzante(String endulzante) {
        this.endulzante = endulzante;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String getTipo() {return TIPO;}

    @Override
    public double calcularPrecioFinal() {
        double costo = getPrecio();
        if (endulzante != null  && !endulzante.equalsIgnoreCase("Azúcar")) {
            costo += getPrecio() * 0.05;
        }
        return costo;
    }
    @Override
    public double calcularPrecioTotal(){
        double costo = getPrecio()* getStock();

        return costo;
    }
}
