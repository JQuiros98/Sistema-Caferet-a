/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
import java.util.ArrayList;
import java.util.List;

public class Carrito {
    public List<Articulo> items;

    public Carrito() {
        items = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (producto.hayStock(cantidad)) {
            items.add(new Articulo(producto, cantidad));
        } else {
            System.out.println("No hay suficiente stock para " + producto.getNombre());
        }
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Articulo item : items) {
            subtotal += item.calcularSubtotal();
        }
        return subtotal;
    }
    //Get
    public List<Articulo> getItems() {
        return items;
    }
}//fin clase

