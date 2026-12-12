
import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    static String[] asignaturasvalidas = {"prog", "lm", "ed", "bd", "i", "ipei1", "digi", "sos"};
    static ArrayList<String> nombres = new ArrayList<>();
    static ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
    static ArrayList<ArrayList<Integer>> notas = new ArrayList<>();

    public static void main(String[] args) {
        //Introducir daos alumno
        for (int x = 0; x < 3; x++) {
            String nombre = JOptionPane.showInputDialog(null, "Introduce el nombre del alumno.");
            nombres.add(nombre);
            ArrayList<String> asignaturasAlumno = new ArrayList<>();
            ArrayList<Integer> notasAlumno = new ArrayList<>();
            String asignatura = "";
            while (!asignatura.equalsIgnoreCase("fin")) {
                asignatura = JOptionPane.showInputDialog(null, "Introduce una asignatura o fin para terminar");

                boolean encontrada = false;
                for (int y = 0; y < asignaturasvalidas.length; y++) {
                    if (asignatura.equalsIgnoreCase(asignaturasvalidas[y])) {
                        encontrada = true;
                    }
                }
                if (encontrada) {
                    asignaturasAlumno.add(asignatura);
                    int nota = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la nota"));
                    notasAlumno.add(nota);
                } else {
                    JOptionPane.showMessageDialog(null, "Esta asignatura no es valida");
                }
            }
            asignaturas.add(asignaturasAlumno);
            notas.add(notasAlumno);
        }
        //caluclar la media de programacion
        int sumaProg = 0;
        int contadorProg = 0;
        for (int x = 0; x < nombres.size(); x++) {
            for (int z = 0; z < asignaturas.get(x).size(); z++) {
                if (asignaturas.get(x).get(z).equalsIgnoreCase("prog")) {
                    sumaProg = sumaProg + notas.get(x).get(z);
                    contadorProg++;
                }
            }
        }
        double mediaProg = sumaProg / contadorProg;
        JOptionPane.showMessageDialog(null, "La media de programacion es: " + mediaProg);
        for (int x = 0; x < nombres.size(); x++) {
            int suma = 0;
            for (int y = 0; y < notas.get(x).size(); y++) {
                suma = suma + notas.get(x).get(y);
            }
            double media = suma / notas.get(x).size();
            JOptionPane.showMessageDialog(null, "Alumno: " + nombres.get(x) + " Media: " + media);
        }
    }
}
