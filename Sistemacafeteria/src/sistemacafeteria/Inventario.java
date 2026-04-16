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
import javax.swing.JOptionPane;

public class Inventario {

    //Lista
    private List<Producto> productos;

    //Constructor
    public Inventario() {
        productos = new ArrayList<>();
        precargarProductos();
    }

    //Productos añadidos por default
    public void precargarProductos() {
   
        productos.add(new Producto("CAF-001", "Café Americano", Producto.TipoProducto.CAFE, 1500, 10));
        productos.add(new Producto("CAF-002", "Capuchino", Producto.TipoProducto.CAFE, 1800, 8));
        productos.add(new Producto("CAF-003", "Espresso", Producto.TipoProducto.CAFE, 1200, 12));
        productos.add(new Producto("CAF-004", "Café Mocha", Producto.TipoProducto.CAFE, 2000, 6));
        productos.add(new Producto("CAF-005", "Café Latte", Producto.TipoProducto.CAFE, 1900, 9));

        productos.add(new Producto("BEB-001", "Té Frío", Producto.TipoProducto.BEBIDA_FRIA, 1200, 10));
        productos.add(new Producto("BEB-002", "Frapuccino", Producto.TipoProducto.BEBIDA_FRIA, 2200, 7));
        productos.add(new Producto("BEB-003", "Limonada", Producto.TipoProducto.BEBIDA_FRIA, 1000, 15));
        productos.add(new Producto("BEB-004", "Smoothie de Fresa", Producto.TipoProducto.BEBIDA_FRIA, 2500, 5));
        productos.add(new Producto("BEB-005", "Café Frappé", Producto.TipoProducto.BEBIDA_FRIA, 2300, 6));

        productos.add(new Producto("PAS-001", "Brownie", Producto.TipoProducto.PASTELERIA, 1600, 10));
        productos.add(new Producto("PAS-002", "Cupcake", Producto.TipoProducto.PASTELERIA, 1300, 8));
        productos.add(new Producto("PAS-003", "Cheesecake", Producto.TipoProducto.PASTELERIA, 2500, 5));
        productos.add(new Producto("PAS-004", "Croissant", Producto.TipoProducto.PASTELERIA, 1800, 7));
        productos.add(new Producto("PAS-005", "Tarta de Frutas", Producto.TipoProducto.PASTELERIA, 2800, 4));
    }

    //Agregar producto
    public void agregarProducto(Producto nuevo) {
        productos.add(nuevo);
        JOptionPane.showMessageDialog(null, "Producto agregado correctamente:\n" + nuevo);
    }

    //Buscador
    public Producto buscarProducto(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    //Modificador
    public void modificarProducto(String codigo, double nuevoPrecio, int nuevoStock) {
        Producto p = buscarProducto(codigo);
        if (p != null) {
            p.setPrecio(nuevoPrecio);
            p.setCantidadStock(nuevoStock);
            JOptionPane.showMessageDialog(null, "Producto actualizado:\n" + p);
        } else {
            JOptionPane.showMessageDialog(null, "Producto no encontrado.");
        }
    }

    //Lista productos
    public void listarProductos() {
        StringBuilder sb = new StringBuilder("=== Inventario de Productos ===\n");
        for (Producto p : productos) {
            sb.append(p).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public List<Producto> getProductos() {
        return productos;
    }

    //Alerta Stock-Distintivo
    public void verificarStockBajo() {

        StringBuilder alerta = new StringBuilder();

        for (Producto p : productos) {
            if (p.getCantidadStock() <= 5) {
                alerta.append("Articulo: ").append(p.getNombre())
                      .append(" - Stock: ").append(p.getCantidadStock())
                      .append("\n");
            }
        }

        if (alerta.length() > 0) {
            JOptionPane.showMessageDialog(
                    null,
                    "ALERTA: Stock Bajo\n\n" + alerta.toString(),
                    "Stock Bajo",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

}//fin clase

