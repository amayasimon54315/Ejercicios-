import javax.swing.*;

public class Main {
    public static void main(String[] args) {
    Circunferencia c1= new Circunferencia();

    double rd = Double.parseDouble(JOptionPane.showInputDialog(null,"Introduce el radio de la circunferencia"));
    c1.setRadio(rd);
    JOptionPane.showMessageDialog(null,"La longitud de la circunferencia es: " + c1.getlongitud() + "\n" +
            "EL área es: "+ c1.getarea() + "\n" +
            "El volumen es:" + c1.esfera());
    }
}