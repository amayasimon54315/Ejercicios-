import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        int nCiudades = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el numero de ciudades"));
        int dias = Integer.parseInt(JOptionPane.showInputDialog("Introduce el numero de dias"));
        int horas = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el numero de horas por dia"));
        String[] ciudades = new String[nCiudades];
        for (int x = 0; x < nCiudades; x++) {
            ciudades[x] = JOptionPane.showInputDialog(null, "Introduce elnombre e la ciudad");
        }
        double[][][] temperaturas = new double[nCiudades][dias][horas];
        for (int x = 0; x < nCiudades; x++) {
            for (int y = 0; y < dias; y++) {
                for (int z = 0; z < horas; z++) {
                    temperaturas[x][y][z] = Double.parseDouble(
                            JOptionPane.showInputDialog(null,
                                    "Temperatura de " + ciudades[x] + ", día " + (y + 1) + ", hora " + (z + 1)));
                }
            }
            double suma = 0;
            for (int y = 0; y < dias; y++) {
                for (int z = 0; z < horas; z++) {
                    suma += temperaturas[x][y][z];
                }
            }
            double media = suma / (dias * horas);
            JOptionPane.showMessageDialog(null,
                    "Temperatura media de " + ciudades[x] + " es: " + media);
        }
    }

}