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
                        realizarVenta();

                        break;
                    case 4:
                        reabasteserProducto();
                        break;
                    case 5:
                        eliminarProducto();
                        break;
                    case 6:

                        break;
                    case 7:

                        break;
                    case 8:

                        break;
                    case 9:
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

            if (opc != 9) {
                System.out.println("\n-------------------------------------------");
            }
        }while (opc != 9);
        scanner.close();




    }
    // --- Métodos de Interfaz ---

    private static void mostrarMenu() {
        System.out.println("\n===========================================");
        System.out.println("          SISTEMA DE GESTIÓN INVENTARIO          ");
        System.out.println("===========================================");
        System.out.println("1.  Ingresar Nuevo Producto");
        System.out.println("2. Control de Bodega ");
        System.out.println("3. Realizar venta");
        System.out.println("4.  Reabastecer producto");
        System.out.println("5.  Editar Producto");
        System.out.println("6.  Eliminar Producto");
        System.out.println("7.  Mostrar reporte de inventario");
        System.out.println("8.  Mostrar reporte de ventas");
        System.out.println("9.  Salir");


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

        System.out.print("Cantidad inicial en stock: ");
        int cantidadInicial = scanner.nextInt();
        scanner.nextLine();

        if (cantidadInicial < 0) {
            System.out.println("La cantidad no puede ser negativa.");
            return;
        }

        ProductoTia nuevoProducto = new ProductoTia(nombre, precio, tipo, fechaElaboracion, fechaVencimiento);
        listaproductos.add(nuevoProducto);

        Stock nuevoStock = new Stock();
        nuevoStock.setNombre(nombre);
        nuevoStock.setCantidadActual(cantidadInicial);
        nuevoStock.setDisponible(cantidadInicial > 0 ? 1 : 0);
        listaStocks.add(nuevoStock);

        System.out.println("\nProducto ingresado con exito. ID asignado: " + nuevoProducto.getCodigo());
        System.out.println("Stock registrado: " + cantidadInicial + " unidades");
    }
//Metodo de gestion de Bodega//


    //Metodo para realizar una venta//
    private static void realizarVenta() {
            System.out.println("\n--- Realizar Venta ---");

            System.out.print("Ingrese código del producto: ");
            int codigo = scanner.nextInt();
            scanner.nextLine();

            ProductoTia producto = null;
            for (ProductoTia p : listaproductos) {
                if (p.getCodigo() == codigo) {
                    producto = p;
                    break;
                }
            }

            if (producto == null) {
                System.out.println("Producto no encontrado.");
                return;
            }

            System.out.print("Cantidad a vender: ");
            int cantidad = scanner.nextInt();
            scanner.nextLine();

            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                return;
            }

            Stock stockEncontrado = null;
            for (Stock s : listaStocks) {
                if (s.getNombre().equals(producto.getNombre())) {
                    stockEncontrado = s;
                    break;
                }
            }

            if (stockEncontrado == null) {
                System.out.println("No hay stock para este producto.");
                return;
            }

            if (stockEncontrado.getDisponible() == 0) {
                System.out.println("Producto no disponible para venta.");
                return;
            }

            if (stockEncontrado.getCantidadActual() < cantidad) {
                System.out.println("Stock insuficiente. Disponible: " + stockEncontrado.getCantidadActual());
                return;
            }

            stockEncontrado.setCantidadActual(stockEncontrado.getCantidadActual() - cantidad);

            double monto = producto.getPrecio() * cantidad;

            System.out.print("Ingrese nombre del cliente: ");
            String cliente = scanner.nextLine();

            System.out.print("Ingrese fecha (dd/mm/aaaa): ");
            String fecha = scanner.nextLine();
            String numeroTransaccion = "V-" + (listaVentas.size() + 1);


            Venta venta = new Venta(fecha, monto, numeroTransaccion, cliente);

            listaVentas.add(venta);
            listaTransacciones.add(venta);
            System.out.println("\n=== Venta Completada===");
        /*
        System.out.println("\n=== RESUMEN DE VENTA ===");
        System.out.println("Número de transacción: " + numeroTransaccion);
        System.out.println("Cliente: " + cliente);
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total: $" + monto);

         */
    }

    //Metodo para reabastecer un producto//
    private static void reabasteserProducto() {
        System.out.println("\n--- Reabastecer Producto ---");

        System.out.print("Ingrese código del producto: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        ProductoTia producto = null;
        for (ProductoTia p : listaproductos) {
            if (p.getCodigo() == codigo) {
                producto = p;
                break;
            }
        }

        if (producto == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        Stock stockEncontrado = null;
        for (Stock s : listaStocks) {
            if (s.getNombre().equals(producto.getNombre())) {
                stockEncontrado = s;
                break;
            }
        }

        if (stockEncontrado == null) {
            System.out.println("No hay registro de stock para este producto.");
            return;
        }

        System.out.print("Cantidad a reabastecer: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }

        int cantidadAnterior = stockEncontrado.getCantidadActual();
        stockEncontrado.setCantidadActual(cantidadAnterior + cantidad);
        stockEncontrado.setDisponible(1);

        System.out.println("\n=== RESUMEN DE REABASTECIMIENTO ===");
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad reabastecida: " + cantidad);
        System.out.println("Stock anterior: " + cantidadAnterior);
        System.out.println("Stock actual: " + stockEncontrado.getCantidadActual());



    }
    //Metodo para eliminar un producto//
    private static void eliminarProducto() {
        if (listaproductos.isEmpty()) {
            System.out.println("\n No hay productos para eliminar.");
            return;
        }

        System.out.print("\nIngrese el código del producto a eliminar: ");
        int codigoEliminar = scanner.nextInt();
        scanner.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < listaproductos.size(); i++) {
            //Eliminar Producto//
            if (listaproductos.get(i).getCodigo() == codigoEliminar) {
                String nombreProducto = listaproductos.get(i).getNombre();
                listaproductos.remove(i);

                // Eliminar el stock asociado
                for (int j = 0; j < listaStocks.size(); j++) {
                    if (listaStocks.get(j).getNombre().equals(nombreProducto)) {
                        listaStocks.remove(j);
                        break;
                    }
                }
                encontrado = true;
                System.out.println("\n🗑 Producto con código " + codigoEliminar + " eliminado con éxito.");
                break;
            }
        }
        if (!encontrado) {
            System.out.println("\n No se encontró ningún producto con código " + codigoEliminar + ".");
        }
    }




}
