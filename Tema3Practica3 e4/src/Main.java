import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Map<String,String>nombreYtelefono;

    public static void main(String[] args) {
    nombreYtelefono=new HashMap<>();
boolean salir = false;
while(!salir) {
    String opciones = JOptionPane.showInputDialog(null, "=====  MENÚ  =====\n" +
            "a) Añadir un nuevo número\n" +
            "b) Borrar un número\n" +
            "c) Buuscar un número\n" +
            "d) Borrar por nombre\n" +
            "e) Buscar por nombre\n" +
            "f) Salir");
    switch (opciones){
        case "a"->{
            añadirNumero();
                  mostrar();
        }
       case "b"->{
           borrarPorNumero();
                 mostrar();
       }
         case "c"->{
             buscarPorNumero();
                    mostrar();
         }
        case "d"->{
            borrarPorNombre();
            mostrar();
        }

        case "e"->{
            buscarPorNombre();
            mostrar();
        }
        case "f"-> {
            JOptionPane.showMessageDialog(null,"Hasta la próxima");
                    salir=true;
        }
        default -> JOptionPane.showMessageDialog(null,"Opción incorrecta");
    }
}
    }
    public static void añadirNumero(){

        boolean salir=false;
        while(!salir){
            String nombre = JOptionPane.showInputDialog(null,"Introduce el nombre");
            String numero = JOptionPane.showInputDialog(null,"Introduce el numero de teléfono");
           if(!nombre.isEmpty() && nombre!=null && !numero.isEmpty()&& numero!=null){
               nombreYtelefono.put(nombre,numero);
           }else{
               JOptionPane.showMessageDialog(null,"Es obligatorio rellenar los dos campos");
           }
            String seguir = JOptionPane.showInputDialog(null,"¿Quieres añadir más?(si/no)");
            if(seguir.equalsIgnoreCase("no")){
                salir=true;
            }
        }

    }
    public static void borrarPorNumero(){
       String borrar = JOptionPane.showInputDialog(null,"Introduce el número que quieres borrar");
    if(!nombreYtelefono.isEmpty() && nombreYtelefono.containsValue(borrar)){
         nombreYtelefono.remove(borrar);
    }else{
        JOptionPane.showMessageDialog(null,"El número no existe");
    }
    }
    public static void buscarPorNumero(){
        String buscar = JOptionPane.showInputDialog(null,"Introduce el número que quieres buscar");
        if(nombreYtelefono.containsValue(buscar)) {
            JOptionPane.showMessageDialog(null, "El contacto si que está en la lista");
        }else {
            JOptionPane.showMessageDialog(null,"El contacto no esta en la lista");
        }

    }
    public static void borrarPorNombre(){
        String borrar = JOptionPane.showInputDialog(null,"Introduce el nombre del contacto que quieres borrar");
        if(nombreYtelefono.containsKey(borrar)){
            nombreYtelefono.remove(borrar);
        }
    }
    public static void buscarPorNombre(){
        String buscar = JOptionPane.showInputDialog(null,"Introduce el nombre del contacto que quieres buscar");
    if(nombreYtelefono.containsKey(buscar)){
        JOptionPane.showMessageDialog(null, "El contacto si que está en la lista");
    }
    }
    public static void mostrar(){
        JOptionPane.showMessageDialog(null,"Los contactos son: "+ nombreYtelefono);
    }
}