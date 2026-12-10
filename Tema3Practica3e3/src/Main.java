import javax.swing.*;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    static Deque<String>libros;
    public static void main(String[] args) {
        libros= new ArrayDeque<>();
        boolean salir = false;
        while (!salir) {
            String opciones = JOptionPane.showInputDialog(null, "====  MENU  ====\n" +
                    "a)Añadir libro\n" +
                    "b)Consultar libro parte superior\n" +
                    "c)Restirar libro parte superior\n" +
                    "d)Mostrar todos los libros\n" +
                    "e)Verificar si la pila esta vacía\n" +
                    "f)Salir del programa");

            switch (opciones) {
                case "a" -> añadirLibro();
                case "b" -> consultarLibro();
                case "c" -> borrarLibro();
                case "d" -> mostrarLibros();
                case "e" -> estaVacia();
                case "f" ->{
                    JOptionPane.showMessageDialog(null, "Hasta la proxima");
                salir = true;
                }
            }

        }
    }
    public  static void añadirLibro(){
       boolean correcto = false;
       while (!correcto) {
           String libro = JOptionPane.showInputDialog(null, "Introduce el titulo del libro que quioeres añadir");
           if (libro != null && !libro.trim().isEmpty()) {
               libros.addLast(libro);
               correcto=true;
           } else {
               JOptionPane.showMessageDialog(null, "No has introducido el titulo");
           }
       }
    }
    public static void consultarLibro(){
        String consulta = JOptionPane.showInputDialog(null,"Introduce el titulo del libro que quieres consultar y te dire si esta en la parte superior y te lo mostrare");
        if(consulta==null||consulta.trim().isEmpty()){
            JOptionPane.showMessageDialog(null,"El titulo esta vacio o no es correcto");
        }
        if(!libros.isEmpty()&&libros.peekLast().equalsIgnoreCase(consulta.trim())) {
            JOptionPane.showMessageDialog(null,"El libro "+ libros.peekLast() + " está en la parte superior.");
        }else {
            JOptionPane.showMessageDialog(null,"El libro "+consulta+" no esta em la parte superior");
        }

    }
    public static void borrarLibro(){
        String borrar = JOptionPane.showInputDialog(null,"Introduce el titulo del libro que quieres borrar");
        if(libros.isEmpty()){
            JOptionPane.showMessageDialog(null,"La pila esta vacia");
        }
        else{
            String eliminado = libros.removeLast();a

            JOptionPane.showMessageDialog(null,"Libro eliminado: "+eliminado);
        }
    }
    public static void mostrarLibros(){
        JOptionPane.showMessageDialog(null,"Los libros que hay son: " + libros);
    }
public static void estaVacia(){
        if(libros.isEmpty()){
            JOptionPane.showMessageDialog(null,"La pila esta vacia");
        }else {
            JOptionPane.showMessageDialog(null,"La pila no esta vacia");
        }
}
}