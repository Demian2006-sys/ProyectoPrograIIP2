package udla.ddurand.Proyecto.transacciones;

public class Compra extends Transaccion{
    /** Creacion de atributos de la subclase */
    private String proveedor;
    private String fechaEntrega;

    /** Constructores */
    public Compra() {
    }

    public Compra(String codigo, String nombre, double precio, String tipo, String fechaElaboracion, String fechaVencimiento, String fecha, double monto, String transaccionNum, String proveedor, String fechaEntrega) {
        super(nombre, precio, tipo, fechaElaboracion, fechaVencimiento, fecha, monto, transaccionNum);
        this.proveedor = proveedor;
        this.fechaEntrega = fechaEntrega;
    }
    /** Metodos JAVA*/
    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
    /** Metodos programador*/
}
