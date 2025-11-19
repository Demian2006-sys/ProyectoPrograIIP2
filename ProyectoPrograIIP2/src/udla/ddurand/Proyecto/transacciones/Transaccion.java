package udla.ddurand.Proyecto.transacciones;
import udla.ddurand.Proyecto.Producto.ProductoTia;
public class Transaccion extends ProductoTia {

    /** CRECION DE ATRIBUTOS */

    private String fecha;
    private double monto;
    private String transaccionNum;

    /** CONSTRUCTORES */

    public Transaccion() {
    }

    public Transaccion(String nombre, double precio, String tipo, String fechaElaboracion, String fechaVencimiento, String fecha, double monto, String transaccionNum) {
        super(nombre, precio, tipo, fechaElaboracion, fechaVencimiento);
        this.fecha = fecha;
        this.monto = monto;
        this.transaccionNum = transaccionNum;
    }

    /** METODOS JAVA */

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getTransaccionNum() {
        return transaccionNum;
    }

    public void setTransaccionNum(String transaccionNum) {
        this.transaccionNum = transaccionNum;
    }

    /** METODOS PROGRAMADOR */



}
