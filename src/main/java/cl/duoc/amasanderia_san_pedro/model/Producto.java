package cl.duoc.amasanderia_san_pedro.model;

public abstract class Producto {
    private int id;
    private String nombre;
    private double peso;
    private double precio;
    private int stock;
    private boolean celiacos;


    protected Producto (String nombre, double peso, double precio, int stock, boolean celiacos) {
        setNombre(nombre);
        setPeso(peso);
        setPrecio(precio);
        setStock(stock);
        setCeliacos(celiacos);
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id<0) { throw new IllegalArgumentException("el identificador no puede ser negativo");}
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("el nombre no puede ser nulo o estar vacio");
        }
        this.nombre = nombre.trim();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("el peso no puede ser 0 o negativo");
        }
        this.peso = peso;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if(precio < 0){throw new IllegalArgumentException("el precio no puede ser negativo");}
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {throw new IllegalArgumentException("el stock no puede ser negativo");}
        this.stock = stock;
    }

    public boolean isCeliacos() {
        return celiacos;
    }

    public void setCeliacos(boolean celiacos) {
        this.celiacos = celiacos;
    }

    public abstract String getTipo();

    public double getPreciofinal (){return calcularPrecioFinal();}

    abstract public double calcularPrecioFinal();

    public double getPrecioTotal() {return  calcularPrecioTotal();}
    abstract public double calcularPrecioTotal();

}
