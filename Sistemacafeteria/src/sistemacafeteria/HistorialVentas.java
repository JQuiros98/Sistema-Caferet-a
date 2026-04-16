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
import javax.swing.JOptionPane;


public class HistorialVentas {

    private ArrayList<Venta> ventas;

    public HistorialVentas() {
        ventas = new ArrayList<>();
    }

    public void agregarVenta(Venta venta) {
        ventas.add(venta);
    }

    public void mostrarHistorial() {
        if (ventas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay ventas registradas.");
            return;
        }

        StringBuilder sb = new StringBuilder("Historial:\n-------------------------\n");

        for (Venta v : ventas) {
            sb.append(v.toString()).append("\n-------------------------\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}//fin clase

