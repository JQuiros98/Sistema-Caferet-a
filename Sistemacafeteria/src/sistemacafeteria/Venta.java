/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
public class Venta {
    //Atributos
    public Cliente cliente;
    public Carrito carrito;
    public double subtotal;
    public double iva;
    public double total;

    public Venta(Cliente cliente, Carrito carrito) {
        this.cliente = cliente;
        this.carrito = carrito;
        calcularTotales();
    }

    public void calcularTotales() {
        subtotal = carrito.calcularSubtotal();
        iva = subtotal * 0.13;
        total = subtotal + iva;
    }
    // Get y Set
    public double getSubtotal() {
        return subtotal;
    }

    public double getIva() {
        return iva;
    }

    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Carrito getCarrito() {
        return carrito;
    }
    //Corrige errores y hace el codigo mas claro
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Factura de Venta\n");
        sb.append("Cliente: ").append(cliente.getNombre()).append(" ").append(cliente.getApellidos()).append("\n");
        sb.append("Cédula: ").append(cliente.getCedula()).append("\n\n");

        sb.append("Productos:\n");
        for (Articulo item : carrito.getItems()) {
            sb.append(" - ").append(item.toString()).append("\n");
        }

        sb.append("\nSubtotal: ₡").append(String.format("%.2f", subtotal));
        sb.append("\nIVA (13%): ₡").append(String.format("%.2f", iva));
        sb.append("\nTOTAL: ₡").append(String.format("%.2f", total));
        return sb.toString();
    }
}//fin clase

