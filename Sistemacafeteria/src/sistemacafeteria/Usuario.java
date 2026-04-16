/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
public class Usuario {
    //Atributos
    public String nombre;
    public String apellidos;
    public String cedula;
    public String rol;
    public String contrasena;

    //Constructor
    public Usuario(String nombre, String apellidos, String cedula, String rol, String contrasena) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.rol = rol;
        this.contrasena = contrasena;
    }

    //Get y set
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    //autenticar
    public boolean autenticar(String claveIngresada) {
        return this.contrasena.equals(claveIngresada);
    }

    //rol
    public String getRolDescripcion() {
        if (rol.equalsIgnoreCase("GERENTE")) {
            return "Gerente General";
        } else if (rol.equalsIgnoreCase("BARISTA")) {
            return "Barista de Cafetería";
        } else {
            return "Rol desconocido";
        }
    }

    //Corrige errores y hace el codigo mas claro
    @Override
    public String toString() {
        return nombre + " " + apellidos + " (" + rol + ")";
    }
}//fin clase

