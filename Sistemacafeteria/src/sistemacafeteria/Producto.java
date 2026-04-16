/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
public class Producto {

    //Enumerador
    public enum TipoProducto {
        CAFE,
        BEBIDA_FRIA,
        PASTELERIA
    }

    //Atributos
    public String codigo;
    public String nombre;
    public TipoProducto tipo;
    public double precio;
    public int cantidadStock;

    //Constructor
    public Producto(String codigo, String nombre, TipoProducto tipo, double precio, int cantidadStock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
    }

    //Get y Set
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoProducto getTipo() {
        return tipo;
    }

    public void setTipo(TipoProducto tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    //Stock
    public boolean hayStock(int cantidad) {
        return cantidadStock >= cantidad;
    }

    public void aumentarStock(int cantidad) {
        if (cantidad > 0) {
            cantidadStock += cantidad;
        }
    }

    public void reducirStock(int cantidad) {
        if (cantidad > 0 && cantidadStock >= cantidad) {
            cantidadStock -= cantidad;
        }
    }

    //Corrige errores y hace el codigo mas claro
    @Override
    public String toString() {
        return String.format("%s - %s (%s) | Precio: ₡%.2f | Stock: %d",
                codigo, nombre, tipo, precio, cantidadStock);
    }
}//fin clase
