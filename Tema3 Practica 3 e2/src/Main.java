import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.regex.Pattern;

public class Main {
    static Queue<String> productos = new LinkedList<>();
    static Queue<LocalDate> fechas = new LinkedList<>();
    static DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static void main(String[] args) {

        registrarProductos();
        eliminarProductosCaducados();
        mostrarProductos();
    }
    public static void registrarProductos(){
        boolean fin = false;
        while (!fin) {
            try {
                String producto = JOptionPane.showInputDialog(null, "Introduce el nombre del producto");
                if (producto.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío");

               continue;
                }
                String fechaString = JOptionPane.showInputDialog(null, "Introduce la fecha de caducidad(dd/mm/aaaa)");
                DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate fecha = LocalDate.parse(fechaString, patron);
                productos.add(producto);
                fechas.add(fecha);
                 } catch (Exception e) {JOptionPane.showMessageDialog(null,"Introduce la fecha en el formato coorrecto");
            }
            String otra = JOptionPane.showInputDialog(null, "Quieres añadir otro producto?(si/no)");
            if (otra.equalsIgnoreCase("no")) {
                fin = true;
            }
        }
        }
        public static void eliminarProductosCaducados(){
        try {
            String fechaString = JOptionPane.showInputDialog(null, "Introduce una fecha para eliminar los productos caducados(dd/mm/aaaa)");
            DateTimeFormatter patron = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaCaducados = LocalDate.parse(fechaString, patron);
            LocalDate fecha = fechas.poll();
            String producto = productos.poll();
            if(fecha.isBefore(fechaCaducados)){
                JOptionPane.showMessageDialog(null, "Producto caducado eliminado: " + productos);
            }
        } catch (Exception e) {JOptionPane.showMessageDialog(null,"Introduce la fecha en el formato indicado(dd/mm/aaaa)");
            throw new RuntimeException(e);
        }
        }
        public static void mostrarProductos(){
        JOptionPane.showMessageDialog(null,"Los productos que quedan son: " + productos);

        }
    }
