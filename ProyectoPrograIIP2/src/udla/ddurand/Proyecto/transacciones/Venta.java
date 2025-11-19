package udla.ddurand.Proyecto.transacciones;

public class Venta extends Transaccion{
    /** Creacion de atributos de la subclase */
    private String cliente;
    private double descuento;
    /** Constructores */
    public Venta() {
    }

    public Venta(String codigo, String nombre, double precio, String tipo, String fechaElaboracion, String fechaVencimiento, String fecha, double monto, String transaccionNum, String cliente, double descuento) {
        super(nombre, precio, tipo, fechaElaboracion, fechaVencimiento, fecha, monto, transaccionNum);
        this.cliente = cliente;
        this.descuento = descuento;
    }
/** Metodos JAVA*/
    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }
/** Metodos programador*/
}
