/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
public class Cliente {
    //Atributos
    public String codigo;
    public String nombre;
    public String apellidos;
    public String cedula;
    public String correo;

    public Cliente(String codigo, String nombre, String apellidos, String cedula, String correo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.correo = correo;
    }
    //Get y Set
    public String getCodigo() {
        return codigo;
    }
    
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCorreo() {
        return correo;
    }
    //Corrige errores y hace el codigo mas claro
    @Override
    public String toString() {
        return nombre + " " + apellidos + " | Cédula: " + cedula + " | Correo: " + correo;
    }
}//fin clase

