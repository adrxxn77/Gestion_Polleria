/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestión_polleria;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Pedido implements Serializable {
    private String nroPedido;
    private String fecha;
    private String estado;
    private double total;
    private Cliente fkCliente;
    private Empleado fkEmpleado;
    private ArrayList<DetallePedido> listaDetalles; // Composición

    public Pedido(String nroPedido, String fecha, Cliente cliente, Empleado empleado) {
        this.nroPedido = nroPedido;
        this.fecha = fecha;
        this.estado = "En Cocina";
        this.total = 0.0;
        this.fkCliente = cliente;
        this.fkEmpleado = empleado;
        this.listaDetalles = new ArrayList<>();
    }

    public void agregarLineaDetalle(DetallePedido nuevoDetalle) {
        this.listaDetalles.add(nuevoDetalle);
        this.calcularTotalPedido(); // Acumula el dinero automáticamente al añadir líneas
    }

    public void calcularTotalPedido() {
        double suma = 0.0;
        for (DetallePedido det : listaDetalles) {
            suma += det.calcularSubtotal();
        }
        this.total = suma;
    }

    public void cambiarEstadoPedido(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void verDatos() {
        System.out.println("=================================================");
        System.out.println("             POLLERIA EL DORADO                  ");
        System.out.println("=================================================");
        System.out.println("Comprobante N: " + this.nroPedido + "   Fecha: " + this.fecha);
        System.out.println("Atendido por: " + this.fkEmpleado.getNombre());
        System.out.println("Estado actual de la orden: " + this.estado);
        System.out.println("Cliente: " + this.fkCliente.getNombre());
        System.out.println("-------------------------------------------------");
        System.out.println("DETALLE DE CONSUMO:");
        for (DetallePedido det : listaDetalles) {
            det.verDatos();
        }
        System.out.println("-------------------------------------------------");
        System.out.println("TOTAL NETO A PAGAR: S/ " + this.total);
        System.out.println("=================================================");
    }

    // EL METODO MAIN PRINCIPAL EJECUTABLE INTERACTIVO CON BUCLE DE RESTRICCIÓN
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("      INGRESO DE DATOS - POLLERIA EL DORADO      ");
        System.out.println("=================================================");
        
        System.out.print("Ingrese ID del Cliente: ");
        String idCli = teclado.nextLine();
        
        String dniCli = "";
        Cliente cliente = null;
        boolean dniValido = false;

        // BUCLE DE RESTRICCIÓN: No saldrá de aquí hasta que el DNI sea numérico y de 8 dígitos
        while (!dniValido) {
            System.out.print("Ingrese DNI del Cliente (8 digitos): ");
            dniCli = teclado.nextLine();
            
            // Creamos temporalmente el objeto con el DNI ingresado para probarlo
            cliente = new Cliente(idCli, dniCli, "", "", "", "");
            
            // Si pasa el filtro de registrarCliente(), rompemos el bucle
            if (cliente.registrarCliente()) {
                dniValido = true;
            }
            System.out.println(); // Espacio estético
        }

        // Una vez que el DNI es correcto, procedemos a capturar el resto de datos con seguridad
        System.out.print("Ingrese Nombres completos: ");
        String nomCli = teclado.nextLine();
        
        System.out.print("Ingrese Apellido Paterno: ");
        String apePCli = teclado.nextLine();
        
        System.out.print("Ingrese Apellido Materno: ");
        String apeMCli = teclado.nextLine();
        
        System.out.print("Ingrese Celular: ");
        String celCli = teclado.nextLine();

        // Construimos el objeto definitivo del cliente verificado
        Cliente c = new Cliente(idCli, dniCli, nomCli, apePCli, apeMCli, celCli);

        // Instancias estables del Personal (Supervisor reflexivo implementado)
        Empleado admin = new Empleado("EMP01", "Roberto Silva", "Administrador", null);
        Empleado mozo = new Empleado("EMP02", "Pedro Infante", "Mozo", admin);

        // Crear la comanda base asociada al Cliente y al Mozo
        Pedido comanda = new Pedido("PED-001", "2026-06-05", c, mozo);

        // Bloque dinámico de porciones y cálculo automático de dinero
        System.out.println("\n--- SELECCIÓN DE PORCIONES DE POLLO ---");
        System.out.println("1. Un Octavo de Pollo a la Brasa  (S/ 13.00)");
        System.out.println("2. Un Cuarto de Pollo a la Brasa  (S/ 23.00)");
        System.out.println("3. Medio Pollo a la Brasa         (S/ 42.00)");
        System.out.println("4. Un Pollo a la Brasa Entero     (S/ 78.00)");
        System.out.print("Seleccione una opcion (1-4): ");
        int opcion = teclado.nextInt();

        System.out.print("¿Cuantas porciones de este tipo desea llevar?: ");
        int cantidad = teclado.nextInt();

        Producto productoSeleccionado = null;

        // Estructura de control para asignar el precio correspondiente
        if (opcion == 1) {
            productoSeleccionado = new Producto("P08", "1/8 Pollo a la Brasa", 13.00);
        } else if (opcion == 2) {
            productoSeleccionado = new Producto("P04", "1/4 Pollo a la Brasa", 23.00);
        } else if (opcion == 3) {
            productoSeleccionado = new Producto("P02", "1/2 Pollo a la Brasa", 42.00);
        } else if (opcion == 4) {
            productoSeleccionado = new Producto("P01", "1 Pollo Entero", 78.00);
        } else {
            System.out.println("[ERROR] Opcion no valida en la carta. Cancelando venta.");
            return;
        }

        // Guardamos la línea de consumo y calculamos la suma total (Composición pura)
        DetallePedido detalle = new DetallePedido("DET01", cantidad, productoSeleccionado);
        comanda.agregarLineaDetalle(detalle); // Acoplamiento perfecto sin errores de tipeo

        // Salida final por consola limpia
        System.out.println("\n\nGENERANDO COMPROBANTE FINAL...\n");
        comanda.verDatos();
    }
}