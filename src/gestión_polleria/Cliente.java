/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestión_polleria;
import java.io.Serializable;

public class Cliente implements Serializable {
    private String idCliente;
    private String nro_doc;
    private String nombre;
    private String Ap_Paterno;
    private String Ap_Materno;
    private String celular;

    public Cliente(String idCliente, String nro_doc, String nombre, String Ap_Paterno, String Ap_Materno, String celular) {
        this.idCliente = idCliente;
        this.nro_doc = nro_doc;
        this.nombre = nombre;
        this.Ap_Paterno = Ap_Paterno;
        this.Ap_Materno = Ap_Materno;
        this.celular = celular;
    }

    public boolean registrarCliente() {
        // Validación estricta: Debe medir exactamente 8 de longitud y contener solo dígitos del 0 al 9
        if (this.nro_doc.length() == 8 && this.nro_doc.matches("[0-9]+")) {
            System.out.println("[SISTEMA] DNI validado con exito. Procediendo con el registro.");
            return true;
        } else {
            System.out.println("[ERROR] Registro invalido: El DNI debe contener unicamente numeros y tener exactamente 8 digitos.");
            return false;
        }
    }

    public void modificarCliente(String nuevoCelular) {
        this.celular = nuevoCelular;
    }

    public void verDatos() {
        System.out.println("=== DATOS DEL CLIENTE ===");
        System.out.println("ID Cliente: " + this.idCliente);
        System.out.println("DNI/RUC: " + this.nro_doc);
        System.out.println("Nombres: " + this.nombre + " " + this.Ap_Paterno + " " + this.Ap_Materno);
        System.out.println("Celular: " + this.celular);
    }

    public String getNombre() {
        return this.nombre;
    }
}