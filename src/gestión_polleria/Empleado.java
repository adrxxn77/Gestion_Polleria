/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestión_polleria;
import java.io.Serializable;

public class Empleado implements Serializable {
    private String idEmpleado;
    private String nombre;
    private String rol;
    private Empleado fkEmpleado; // Relación reflexiva

    public Empleado(String idEmpleado, String nombre, String rol, Empleado supervisor) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.rol = rol;
        this.fkEmpleado = supervisor;
    }

    public void asignarRol(String nuevoRol) {
        this.rol = nuevoRol;
    }

    public void verDatos() {
        System.out.println("=== DATOS DEL EMPLEADO ===");
        System.out.println("ID Empleado: " + this.idEmpleado);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Rol Asignado: " + this.rol);
        if (this.fkEmpleado != null) {
            System.out.println("Supervisor a Cargo: " + this.fkEmpleado.getNombre());
        } else {
            System.out.println("Supervisor a Cargo: Ninguno (Rango Administrador)");
        }
    }

    public String getNombre() {
        return this.nombre;
    }
}
