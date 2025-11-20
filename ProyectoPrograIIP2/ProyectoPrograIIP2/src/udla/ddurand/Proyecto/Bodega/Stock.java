package udla.ddurand.Proyecto.Bodega;

public class Stock extends Almacen{
    /** Creacion de atributos de la subclase */
private int cantidadActual;
private int cantidadMinima;
private int cantidadMaxima;
private String fechaReabastecimiento;
private String producto;
private int disponible;
private int agotado;

/** Constructores */
    public Stock() {
    }

    public Stock(String nombre, double precio, String tipo, String fechaElaboracion, String fechaVencimiento, long capacidadMaxima, long cantidadProducto, String ubicacion, int cantidadActual, int cantidadMinima, int cantidadMaxima, String fechaReabastecimiento, String producto, int disponible, int agotado) {
        super(nombre, precio, tipo, fechaElaboracion, fechaVencimiento, capacidadMaxima, cantidadProducto, ubicacion);
        this.cantidadActual = cantidadActual;
        this.cantidadMinima = cantidadMinima;
        this.cantidadMaxima = cantidadMaxima;
        this.fechaReabastecimiento = fechaReabastecimiento;
        this.producto = producto;
        this.disponible = disponible;
        this.agotado = agotado;
    }

    /** Metodos JAVA */
    public int getCantidadActual() {
        return cantidadActual;
    }

    public void setCantidadActual(int cantidadActual) {
        this.cantidadActual = cantidadActual;
    }

    public int getCantidadMinima() {
        return cantidadMinima;
    }

    public void setCantidadMinima(int cantidadMinima) {
        this.cantidadMinima = cantidadMinima;
    }

    public int getCantidadMaxima() {
        return cantidadMaxima;
    }

    public void setCantidadMaxima(int cantidadMaxima) {
        this.cantidadMaxima = cantidadMaxima;
    }

    public String getFechaReabastecimiento() {
        return fechaReabastecimiento;
    }

    public void setFechaReabastecimiento(String fechaReabastecimiento) {
        this.fechaReabastecimiento = fechaReabastecimiento;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getDisponible() {
        return disponible;
    }

    public void setDisponible(int disponible) {
        this.disponible = disponible;
    }

    public int getAgotado() {
        return agotado;
    }

    public void setAgotado(int agotado) {
        this.agotado = agotado;
    }
}
