//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Postulante extends Person {
    private double nota1;
    private double nota2;

    public Postulante(String name, String dni, String address, double nota1, double nota2) {
        super(name, dni, address);
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public String generarCodigo() {
        if (getName() != null && !getName().isEmpty() && getDni() != null) {
            return getName().charAt(0) + getDni();
        }
        return "";
    }

    public double calcularPromedio() {
        return (nota1 + nota2 * 2) / 3;
    }

    public String obtenerResultado() {
        if (calcularPromedio() >= 14) {
            return "Aceptado";
        } else {
            return "Rechazado";
        }
    }
}