import javax.swing.*;
import java.sql.Array;
import java.util.*;

public class Main {
    static String[] especies = {"perro", "gato", "conejo", "loro", "tortuga"};
    static ArrayList<String> rescatados;
    static Map<String, String> animalCuidador;
    static Queue<String> colaAdopcion;

    public static void main(String[] args) {
        rescatados = new ArrayList<>();
        animalCuidador = new HashMap<>();
        colaAdopcion = new LinkedList<>();

        menu();

    }

    public static void menu() {
        try {
            boolean salir = false;
            while (!salir) {

                String menu = JOptionPane.showInputDialog(null, "-----  MENÚ  -----\n" +
                        "a)Ver especies aceptadas\n" +
                        "b)Agregar un nuevo animal al listado de rescatados.\n" +
                        "c)Asignar un cuidador a un animal\n" +
                        "d)Pasar un animal a la cola de espera de adopción\n" +
                        "e)Adoptar un animal\n" +
                        "f)Lista todos los animales y sus cuidadores actuales\n" +
                        "g)Salir");

                switch (menu) {
                    case "a" -> verEspeciesAceptadas();
                    case "b" -> agregarAnimalRescatado();
                    case "c" -> asignarCuidadorAnimal();
                    case "d" -> esperaAdopcion();
                    case "e" -> adoptarAnimal();
                    case "f" -> listaAnimalesCuidadores();
                    case "g" -> {
                        JOptionPane.showMessageDialog(null, "Hasta la próxima");
                        salir = true;
                    }default -> {JOptionPane.showMessageDialog(null,"Tienes que elegir una opcion");}
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Problemas " + e.getMessage());
        }

    }

    public static void verEspeciesAceptadas() {
        JOptionPane.showMessageDialog(null, "Las especies aceptadas son: " + Arrays.toString(especies));

    }

    public static void agregarAnimalRescatado() {

        String animal = JOptionPane.showInputDialog(null, "Introduce la especie y el nombre del animal");
        if (!animal.isEmpty()) {
            rescatados.add(animal);
            JOptionPane.showMessageDialog(null,"Animal agregado");
        } else {
            JOptionPane.showMessageDialog(null, "Es obligatorio poner la especie y el nombre");
        }

    }

    public static void asignarCuidadorAnimal() {

        String animal = JOptionPane.showInputDialog(null, "Introdduce el nombre del animal");
        String cuidador = JOptionPane.showInputDialog(null, "Introduce el nombre del cuidador que se le va asignar");
        if (!animal.isEmpty() && !cuidador.isEmpty()) {
            animalCuidador.put(animal, cuidador);
        } else {
            JOptionPane.showMessageDialog(null, "Los campos no pueden estar vacios");
        }
    }

    public static void esperaAdopcion() {
        String nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del animal que pasa de rescatado a la cola de adopcion");
        if (rescatados.contains(nombre)) {
            colaAdopcion.add(nombre);
            JOptionPane.showMessageDialog(null,"Animal añadido correctamente a la lista de adopcion");
        }else {
            JOptionPane.showMessageDialog(null,"El animal no esta en la lista de rescatados o no has escrito bien el nombre");
        }
    }

    public static void adoptarAnimal() {
        String disponibles = JOptionPane.showInputDialog(null, "Los animales en cola de adopción son: " + colaAdopcion);
        String adoptar = JOptionPane.showInputDialog(null, "Introduce el nombre del animal que quieres adoptar");
        if (!adoptar.isEmpty()) {
            String adoptado = colaAdopcion.poll();
            JOptionPane.showMessageDialog(null,"Animal adoptado: "+adoptado);
            rescatados.remove(adoptado);
            animalCuidador.remove(adoptado);
        } else {
            JOptionPane.showMessageDialog(null, "El campo no puede estar vacío");
        }
    }

    public static void listaAnimalesCuidadores() {
        if (!animalCuidador.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Animales y cuidadores: " + animalCuidador);
        } else {
            JOptionPane.showMessageDialog(null, "Hay que adoptar primero el animal que lleva más tiempo en el refugio");
        }

    }
}


