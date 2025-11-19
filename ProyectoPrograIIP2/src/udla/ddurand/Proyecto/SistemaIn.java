package udla.ddurand.Proyecto;

import udla.ddurand.Proyecto.Bodega.ReporteInventario;
import udla.ddurand.Proyecto.Bodega.Stock;
import udla.ddurand.Proyecto.Producto.ProductoOrdinario;
import udla.ddurand.Proyecto.Producto.ProductoTia;
import udla.ddurand.Proyecto.Bodega.Almacen;
import udla.ddurand.Proyecto.transacciones.Compra;
import udla.ddurand.Proyecto.transacciones.Transaccion;
import udla.ddurand.Proyecto.transacciones.Venta;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaIn {
    private static Scanner scanner = new Scanner(System.in);
    //Listas para almacenar los productos
    private static List<ProductoOrdinario> listaProductos = new ArrayList<>();

    private static List<Almacen> listaAlmacenes = new ArrayList<>();

    private static List<Stock> listaStocks = new ArrayList<>();

    private static List<Transaccion> listaTransacciones = new ArrayList<>();

    private static List<Compra> listaCompras = new ArrayList<>();

    private static List<Venta> listaVentas = new ArrayList<>();

    private static List<ReporteInventario> listaReportes = new ArrayList<>();

    private static List<ProductoTia> listaproductos = new ArrayList<>();


    public static void main(String[] args) {
        int opc;
        do {
            mostrarMenu();
            if (scanner.hasNextInt()) {
                opc = scanner.nextInt();
                scanner.nextLine(); // Consumir la línea pendiente

                switch (opc) {
                    case 1:
                        ingresarProducto();
                        break;
                    case 2:

                        break;
                    case 3:

                        break;
                    case 4:

                        break;
                    case 5:

                        break;
                    case 6:

                        break;
                    case 7:

                        break;
                    case 8:
                        System.out.println("\n Saliendo de la aplicación. ¡Hasta pronto!");
                        break;
                    default:
                        System.out.println("\n Opción no válida. Inténtelo de nuevo.");
                }
            } else {
                System.out.println("\n Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Consumir la entrada no válida
                opc = 0; // Para que el bucle continúe
            }

            if (opc != 8) {
                System.out.println("\n-------------------------------------------");
            }
        }while (opc != 8);
        scanner.close();




    }
    // --- Métodos de Interfaz ---

    private static void mostrarMenu() {
        System.out.println("\n===========================================");
        System.out.println("          SISTEMA DE GESTIÓN INVENTARIO          ");
        System.out.println("===========================================");
        System.out.println("1.  Ingresar Nuevo Producto");
        System.out.println("2.  Realizar venta");
        System.out.println("3.  Reabastecer producto");
        System.out.println("4.  Editar Producto");
        System.out.println("5.  Eliminar Producto");
        System.out.println("6.  Mostrar reporte de inventario");
        System.out.println("7.  Mostrar reporte de ventas");
        System.out.println("8.  Salir");


        System.out.print(">>> Ingrese su opción: ");
    }

    // --- Métodos de Gestión ---

    private static void ingresarProducto() {
        System.out.println("\n--- Ingreso de Nuevo Producto ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Tipo: ");
        String tipo = scanner.nextLine();
        System.out.print("Fecha de elaboracion: ");
        String fechaElaboracion = scanner.nextLine();
        System.out.print("Fecha de vencimiento: ");
        String fechaVencimiento = scanner.nextLine();


        ProductoTia nuevoProducto = new ProductoTia(nombre, precio, tipo, fechaElaboracion, fechaVencimiento);
        listaproductos.add(nuevoProducto);
        System.out.println("\n Producto ingresado con éxito. ID asignado: " + nuevoProducto.getCodigo());

    }






}
