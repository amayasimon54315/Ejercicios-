import javax.swing.*;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Main {
   static Set<String> nombres = new HashSet<>();
    static Set<String> porteros = new HashSet<>();
   static Set<String> defensas = new HashSet<>();
    static Set<String> delanteros = new HashSet<>();
   static Set<String> centrocampistas = new HashSet<>();
    public static void main(String[] args) {
        nombre();
        altasBajasModificar();
        mostrarJugadores();
    }
    public  static void nombre() {
        boolean salir = false;
        while (!salir) {
           String nombre = JOptionPane.showInputDialog(null, "Introduce el nombre, si quieres terminar introduce salir");

            if (nombre==null||nombre.equalsIgnoreCase("salir")) {
                salir = true;
                continue;
            }
            if (nombres.add(nombre)) {
                roles(nombre);
            } else {
                JOptionPane.showMessageDialog(null, "El jugador ya existe");
            }
        }
    }
    public static void roles(String nombre) {
        String rol = JOptionPane.showInputDialog(null, "Elige rol\n" +
                "a)Portero\n" +
                "b)Defensa\n" +
                "c)Delantero\n" +
                "d)Centrocampista");
        switch (rol.toLowerCase()) {
            case "a" -> porteros.add(nombre);
            case "b" -> defensas.add(nombre);
            case "c" -> delanteros.add(nombre);
            case "d" -> centrocampistas.add(nombre);
            default -> {
                JOptionPane.showMessageDialog(null, "Elige una de las opciones");
            }
        }
    }
    public static void altasBajasModificar() {
        String alta = JOptionPane.showInputDialog(null, "Quieres dar de alta a un jugador?");
        if (alta.equalsIgnoreCase("si")) {
            String nuevo = JOptionPane.showInputDialog(null,"Introduce el nombre del jugador");
           if(nombres.add(nuevo)){
               roles(nuevo);
           }
        }
        String baja = JOptionPane.showInputDialog(null, "Quieres dar de baja a un jugador?");
        if (baja.equalsIgnoreCase("si")) {
           String nombre = JOptionPane.showInputDialog(null, "Introduce el nombnre del jugador que quieres dar de baja");
            nombres.remove(nombre);
            porteros.remove(nombre);
            defensas.remove(nombre);
            delanteros.remove(nombre);
            centrocampistas.remove(nombre);
        }
        String modificar = JOptionPane.showInputDialog(null, "Quieres modificar un jugador?");
        if (modificar.equalsIgnoreCase("si")) {
            String modificar1 = JOptionPane.showInputDialog(null, "Introduce el nomnre actual del jugador que quieres modificar.");
            if (nombres.contains(modificar1)) {
                String nuevoNombre = JOptionPane.showInputDialog(null, "Introduce el nuevo nombre");
                nombres.remove(modificar1);
                nombres.add(nuevoNombre);
                if(porteros.remove(modificar1)){
                    porteros.add(nuevoNombre);
                }
                if(defensas.remove(modificar1)){
                    defensas.add(nuevoNombre);
                }
                if( delanteros.remove(modificar1)){
                    delanteros.add(nuevoNombre);
                }
                if(centrocampistas.remove(modificar1)){
                    centrocampistas.add(nuevoNombre);
                }
            }
        }
    }
    public static void mostrarJugadores(){
        JOptionPane.showMessageDialog(null,
                "Porteros: " + porteros +
                        "\nDefensas: " + defensas +
                        "\nDelanteros: " + delanteros +
                        "\nCentrocampistas: " + centrocampistas);

    }
            }


