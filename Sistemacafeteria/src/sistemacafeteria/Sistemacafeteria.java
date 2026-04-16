/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemacafeteria;

/**
 *
 * @author quiro
 */
import javax.swing.JOptionPane;

public class Sistemacafeteria {

    public static void main(String[] args) {

        Inventario inventario = new Inventario();
        HistorialVentas historialVentas = new HistorialVentas();
        RegistroClientes registroClientes = new RegistroClientes();

        iniciarSesion(inventario, historialVentas, registroClientes);
    }

    // Inicio Seción
    public static void iniciarSesion(Inventario inventario, HistorialVentas historial, RegistroClientes registroClientes) {

        Usuario barista = new Usuario("Jose", "Quirós", "123456789", "BARISTA", "1234");
        Usuario gerente = new Usuario("Mauricio", "Zamora", "987654321", "GERENTE", "5678");

        String usuarioIngresado = JOptionPane.showInputDialog("Ingrese su usuario (BARISTA o GERENTE):");
        String claveIngresada = JOptionPane.showInputDialog("Ingrese su contraseña:");

        if (usuarioIngresado == null || claveIngresada == null) {
            JOptionPane.showMessageDialog(null, "Operación cancelada.");
            return;
        }

        if (usuarioIngresado.equalsIgnoreCase(barista.getRol()) && barista.autenticar(claveIngresada)) {
            JOptionPane.showMessageDialog(null, "Bienvenido, " + barista.getNombre());
            mostrarMenuBarista(inventario, historial, registroClientes);
        } 
        else if (usuarioIngresado.equalsIgnoreCase(gerente.getRol()) && gerente.autenticar(claveIngresada)) {
            JOptionPane.showMessageDialog(null, "Bienvenido, " + gerente.getNombre());
            mostrarMenuGerente(inventario, historial, registroClientes);
        } 
        else {
            JOptionPane.showMessageDialog(null, "Credenciales incorrectas.");
            iniciarSesion(inventario, historial, registroClientes);
        }
    }

    //Menú barista
    public static void mostrarMenuBarista(Inventario inventario, HistorialVentas historial, RegistroClientes registroClientes) {

        String[] opciones = {"Iniciar Venta", "Ver Clientes", "Cambiar de Usuario"};
        int seleccion;

        do {
            seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Menú Barista",
                    "Cafetería Futuro Brillante",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {
                case 0 -> iniciarVenta(inventario, historial, registroClientes);
                case 1 -> registroClientes.mostrarClientes();

                case 2 -> {
                    JOptionPane.showMessageDialog(null, "Cerrando sesión...");
                    iniciarSesion(inventario, historial, registroClientes);
                    return;
                }
            }

        } while (seleccion != JOptionPane.CLOSED_OPTION);
    }

    //Menú gerente
    public static void mostrarMenuGerente(Inventario inventario, HistorialVentas historial, RegistroClientes registroClientes) {

        String[] opciones = {
            "Ver Inventario",
            "Agregar Producto",
            "Modificar Producto",
            "Historial de Ventas",
            "Ver Clientes",
            "Cambiar de Usuario"
        };

        int seleccion;

        do {
            seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Menú Gerente",
                    "Cafetería Futuro Brillante",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {

                case 0 -> {
                    inventario.listarProductos();

                }

                case 1 -> {
                    String codigo = JOptionPane.showInputDialog("Código del producto:");
                    String nombre = JOptionPane.showInputDialog("Nombre del producto:");

                    String[] tipos = {"CAFE", "BEBIDA_FRIA", "PASTELERIA"};
                    String tipoSeleccionado = (String) JOptionPane.showInputDialog(
                            null,
                            "Seleccione el tipo:",
                            "Tipo de Producto",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            tipos,
                            tipos[0]
                    );

                    double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
                    int stock = Integer.parseInt(JOptionPane.showInputDialog("Stock:"));

                    Producto nuevo = new Producto(
                            codigo,
                            nombre,
                            Producto.TipoProducto.valueOf(tipoSeleccionado),
                            precio,
                            stock
                    );

                    inventario.agregarProducto(nuevo);
                }

                case 2 -> {
                    String codigo = JOptionPane.showInputDialog("Código del producto:");
                    double nuevoPrecio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:"));
                    int nuevoStock = Integer.parseInt(JOptionPane.showInputDialog("Nuevo stock:"));
                    inventario.modificarProducto(codigo, nuevoPrecio, nuevoStock);
                }

                case 3 -> historial.mostrarHistorial();

                case 4 -> registroClientes.mostrarClientes();

                case 5 -> {
                    JOptionPane.showMessageDialog(null, "Cerrando sesión...");
                    iniciarSesion(inventario, historial, registroClientes);
                    return;
                }
            }

        } while (seleccion != JOptionPane.CLOSED_OPTION);
    }

    //Módulo Ventas 
    public static void iniciarVenta(Inventario inventario, HistorialVentas historial, RegistroClientes registroClientes) {

        int opcion = JOptionPane.showConfirmDialog(
                null,
                "¿El cliente ya está registrado?",
                "Cliente",
                JOptionPane.YES_NO_OPTION
        );

        Cliente cliente;

        if (opcion == JOptionPane.YES_OPTION) {
            String codigoCliente = JOptionPane.showInputDialog("Ingrese el código del cliente:");
            cliente = registroClientes.buscarPorCodigo(codigoCliente);

            if (cliente == null) {
                JOptionPane.showMessageDialog(null, "Cliente no encontrado.");
                return;
            }

        } else {
            String codigo = registroClientes.generarCodigo();
            String cedula = JOptionPane.showInputDialog("Cédula del cliente:");
            String nombre = JOptionPane.showInputDialog("Nombre:");
            String apellidos = JOptionPane.showInputDialog("Apellidos:");
            String correo = JOptionPane.showInputDialog("Correo:");

            cliente = new Cliente(codigo, nombre, apellidos, cedula, correo);
            registroClientes.agregarCliente(cliente);

            JOptionPane.showMessageDialog(null, "Cliente registrado con el código: " + codigo);
        }

        //Módulo Carrito
        Carrito carrito = new Carrito();
        int continuar;

        do {
            inventario.listarProductos();
            String codigo = JOptionPane.showInputDialog("Código del producto:");
            Producto producto = inventario.buscarProducto(codigo);

            if (producto != null) {
                int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));

                if (producto.hayStock(cantidad)) {
                    carrito.agregarProducto(producto, cantidad);
                    producto.reducirStock(cantidad);
                    JOptionPane.showMessageDialog(null, "Producto agregado.");
                } else {
                    JOptionPane.showMessageDialog(null, "Stock insuficiente.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Producto no encontrado.");
            }

            continuar = JOptionPane.showConfirmDialog(null, "¿Agregar otro producto?", "Continuar", JOptionPane.YES_NO_OPTION);

        } while (continuar == JOptionPane.YES_OPTION);

        Venta venta = new Venta(cliente, carrito);

        JOptionPane.showMessageDialog(null, venta.toString(), "Factura", JOptionPane.INFORMATION_MESSAGE);

        historial.agregarVenta(venta);

        //Mensaje stock bajo
        inventario.verificarStockBajo();
    }
}//fin clase





    
