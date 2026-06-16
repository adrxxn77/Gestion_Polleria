/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestión_polleria;

import java.io.Serializable;

public class DetallePedido implements Serializable {
    private String idDetalle;
    private int cantidad;
    private double precioUnitario;
    private Producto fkProducto;

    public DetallePedido(String idDetalle, int cantidad, Producto producto) {
        this.idDetalle = idDetalle;
        this.cantidad = cantidad;
        this.fkProducto = producto;
        this.precioUnitario = producto.getPrecio();
    }

    public double calcularSubtotal() {
        return this.cantidad * this.precioUnitario;
    }

    public void verDatos() {
        System.out.println(" - " + this.cantidad + "x " + this.fkProducto.getNombre() + " (Precio Unit: S/ " + this.precioUnitario + ") -> Subtotal: S/ " + this.calcularSubtotal());
    }
}
