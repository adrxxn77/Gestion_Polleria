/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestión_polleria;
import java.io.Serializable;
import java.util.ArrayList;

public class Menu implements Serializable {
    private String idMenu;
    private String categoria;
    private ArrayList<Producto> listaProductos; // Agregación

    public Menu(String idMenu, String categoria) {
        this.idMenu = idMenu;
        this.categoria = categoria;
        this.listaProductos = new ArrayList<>();
    }

    public void organizarCarta(Producto prod) {
        this.listaProductos.add(prod);
    }

    public void verDatos() {
        System.out.println("=== CARTELERA DEL MENU: " + this.categoria + " ===");
        for (Producto p : listaProductos) {
            p.verDatos();
        }
    }
}