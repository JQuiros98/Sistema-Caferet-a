/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
public class Articulo {
    //Atributos
    public Producto producto;
    public int cantidad;

    public Articulo(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }
    //Get y Set
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }
    //Corrige errores y hace el codigo mas claro
    @Override
    public String toString() {
        return producto.getNombre() + " x" + cantidad + " = ₡" + calcularSubtotal();
    }
}//fin clase

