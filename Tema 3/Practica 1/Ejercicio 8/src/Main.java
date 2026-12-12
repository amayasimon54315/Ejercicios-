import javax.swing.*;

public class Main {
    public static double[][] notas;
    static int alumnos = 0;
    static int asignaturas = 0;

    public static void main(String[] args) {
        alumnos = Integer.parseInt(JOptionPane.showInputDialog(null, "¿Cuantos alumnos hay?"));
        asignaturas = Integer.parseInt(JOptionPane.showInputDialog(null, "¿Cuantas asignaturas hay?"));
        notas = new double[alumnos][asignaturas];
        solicitarNotas();
        calcularMediaAlumno();
        calcularMediaAsignatura();
        calcularNotas();
    }
    public static void solicitarNotas() {
        for (int x = 0; x < alumnos; x++) {
            for (int y = 0; y < asignaturas; y++) {
                int nota = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce la nota del alumno " + (x+1)+
                        " en la asignatura "+ (y+1)));
                notas[x][y] = nota;
            }
        }
    }
    public static void calcularMediaAlumno(){
        for (int x = 0; x < alumnos; x++) {
            double suma = 0;
            for (int y = 0; y < asignaturas; y++) {
                suma = suma + notas[x][y];
            }
            double media = suma / asignaturas;
            JOptionPane.showMessageDialog(null, "La media del alumno " + (x + 1) + " es: " + media);
        }
    }
    public static void calcularMediaAsignatura(){
        for (int x = 0; x < asignaturas; x++) {
            double suma = 0;
            for (int y = 0; y < alumnos; y++) {
                suma = suma + notas[y][x];
            }
            double media = suma / alumnos;
            JOptionPane.showMessageDialog(null,"La media de la asignatura  " + (x+1) + " es: "+ media);
        }
    }
    public  static void calcularNotas(){
        double notaMayor= notas[0][0];
        double notaMenor= notas[0][0];
        for (int x = 0; x < alumnos; x++) {
            for (int y = 0; y < asignaturas; y++) {
                if (notas[x][y] > notaMayor) {
                    notaMayor = notas[x][y];
                }
                if (notas[x][y] < notaMenor) {
                    notaMenor = notas[x][y];
                }
            }
        }
        JOptionPane.showMessageDialog(null,"La nota mas alta es: "+ notaMayor + "\n" +
                "La nota mas baja es: " + notaMenor);
    }
}






