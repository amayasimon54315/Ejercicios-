public class Circunferencia {
    //atributo
    private double radio;

    //constructor
    public Circunferencia(){

    }
    public Circunferencia(double radio) {
        this.radio = radio;
    }

    //setter y getter
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    //metodos
    public double getlongitud() {
        return 2 * Math.PI * radio;
    }

    public double getarea() {
        return Math.PI * radio * radio;
    }

    public double esfera() {
        return 4 * Math.PI * radio + radio * radio / 3;
    }

    @Override
    public String toString() {
        return "Circunferencia{" +
                "radio=" + radio +
                '}';
    }
}
