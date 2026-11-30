import javax.swing.*;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Main {
    static ArrayList<Double> lista = new ArrayList<>();

    public static void main(String[] args) {
        boolean no = false;
        while (!no) {
            Double numero = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce un numero"));
            lista.add(numero);
            String seguir = JOptionPane.showInputDialog(null, "Quieres introducir mas?(si/no)");
            if (seguir.equalsIgnoreCase("no")){
                no = true;
            }
        }
        boolean finalizar = false;
        while (!finalizar) {
            String opciones = JOptionPane.showInputDialog(null,
                    "a)Visualizar el valos maximo y el minimo\n" +
                            "b)Solicitar un numero y buscarlo\n" +
                            "c)Solicitar un numero, buscarlo y borrarlo\n" +
                            "d)Convertir el arrayList en un array\n" +
                            "e)Mostrar el numero de elementos que contiene\n" +
                            "f)Insertar nuevo elemento por el final\n" +
                            "g)Insertar un nuevo elemento en la posicion deseada\n" +
                            "h)Borrar elemento de la posicion deseada\n" +
                            "i)Calcular la suma y la media aritmetica de los valores\n" +
                            "j)Finalizar");
            switch (opciones) {
                case "a" -> valorMaximoyMinimo();
                case "b" -> solicitarYbuscarNumero();
                case "c" -> solicitarBuscarYborrarNumero();
                case "d" -> convertirArrayListEnArray();
                case "e" -> mostrarNumeroElementos();
                case "f" -> insertarNuevoElementoFinal();
                case "g" -> insertarNuevoElementoPosicion();
                case "h" -> borrarElementoPosicion();
                case "i" -> sumaYmedia();
                case "j" -> {finalizar = true;
                    JOptionPane.showMessageDialog(null, "Hasta la proxima");
                }
                default -> JOptionPane.showMessageDialog(null, "Debes elegir una de las opciones");
            }
        }
    }
    public static void valorMaximoyMinimo() {
        if (!lista.isEmpty()) {
            double maximo = lista.get(0);
            double minimo = lista.get(0);
            for (int x = 0; x < lista.size(); x++) {
                if (lista.get(x) > maximo) {
                    maximo = lista.get(x);
                }
                if (lista.get(x) < minimo) {
                    minimo = lista.get(x);
                }
            }
            JOptionPane.showMessageDialog(null, "El valor maximo es: " + maximo +
                    "\nEl valor minimo es: " + minimo);
        }
    }
    public static void solicitarYbuscarNumero() {
        try {
            double numero = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce un numero y te dire si esta en la lista"));
            if (lista.contains(numero)) {
                JOptionPane.showMessageDialog(null, "El numero " + numero + " si que esta en la lista");
            } else {
                JOptionPane.showMessageDialog(null, "El numero " + numero + " no esta en la lista");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Debes introducir un numero vaildo");
        }
    }
    public static void solicitarBuscarYborrarNumero() {
        try {
            double numero = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce el numero que quieres borar y te dire si esta en la lista y lo borrare"));
            if (lista.contains(numero)) {
                JOptionPane.showMessageDialog(null, "El numero " + numero + " si que esta en la lista");
                lista.remove(Double.valueOf(numero));
            } else {
                JOptionPane.showMessageDialog(null, "El numero " + numero + " no esta en la lista");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Debes introducir un numero valido");
        }
    }
    public static void convertirArrayListEnArray() {
        Double[] nuevoArray = lista.toArray(new Double[0]);
        JOptionPane.showMessageDialog(null, "Array creado con " + nuevoArray.length + " elementos");
    }
    public static void mostrarNumeroElementos() {
        if (!lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "EL numero de elementos que contiene es " + lista.size());
        }
    }
    public static void insertarNuevoElementoFinal() {
        try {
            double numero = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce un numero y lo añadire al final"));
            lista.add(numero);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Debes introducir un numero valido");
        }
    }
    public static void insertarNuevoElementoPosicion() {
        try {
            double elemento = Double.parseDouble(JOptionPane.showInputDialog(null, "Introduce un nuevo elemento"));
            int posicion = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la posicion donde quieres guardarlo"));
            if (posicion >= 0 && posicion <= lista.size()) {
                lista.add(posicion, elemento);
                JOptionPane.showMessageDialog(null, "Elemento " + elemento + " insertado en la posicion " + posicion);
            } else {
                JOptionPane.showMessageDialog(null, "Posicion incorrecta");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Introduce un numero entero");
        }
    }
    public static void borrarElementoPosicion() {
        int posicion = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime una posicion y borrare el elemento que este en dicha posicion"));
        if (posicion >= 0 && posicion < lista.size()) {
            double eliminado = lista.remove(posicion);
            JOptionPane.showMessageDialog(null, "El elemneto  eliminado es: " + eliminado);
        } else {
            JOptionPane.showMessageDialog(null, "Posicion incorrecta");
        }
    }
    public static void sumaYmedia() {
        double suma=0;
        if (!lista.isEmpty()) {
        for (int x = 0; x < lista.size(); x++) {
           suma= suma + lista.get(x);
        }
        double media = suma / lista.size();
            JOptionPane.showMessageDialog(null, "La suma es: " + suma + "\nLa media es: " + media);
        } else {
            JOptionPane.showMessageDialog(null, "La lista esta vacia");
        }
    }
}