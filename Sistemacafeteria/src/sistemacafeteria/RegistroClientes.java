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

public class RegistroClientes {

    private ArrayList<Cliente> clientes;
    private int contadorCodigos = 1;

    public RegistroClientes() {
        clientes = new ArrayList<>();
    }

    public String generarCodigo() {
        return String.format("C%03d", contadorCodigos++);
    }

    public void agregarCliente(Cliente c) {
        clientes.add(c);
    }

    public Cliente buscarPorCodigo(String codigo) {
        for (Cliente c : clientes) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }
    //lista de clientes
    public void mostrarClientes() {
        if (clientes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay clientes registrados.");
            return;
        }

        StringBuilder sb = new StringBuilder("CLIENTES\n\n");

        for (Cliente c : clientes) {
            sb.append("Código: ").append(c.getCodigo()).append("\n")
              .append("Nombre: ").append(c.getNombre()).append(" ").append(c.getApellidos()).append("\n")
              .append("Cédula: ").append(c.getCedula()).append("\n")
              .append("Correo: ").append(c.getCorreo()).append("\n")
              .append("--------------------------\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}//fin clase


