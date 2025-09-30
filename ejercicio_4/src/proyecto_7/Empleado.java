package proyecto_7;

public class Empleado {
    public String nombre;
    private double salario;

    public Empleado() {
        this.nombre = "desconocido";
        this.salario = 0.0;
    }
    public Empleado(String nombre, double salarioInicial) {
        this.nombre = nombre;
        setSalario(salarioInicial);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double nuevoSalario) {
        if (nuevoSalario >= 0) {
            this.salario = nuevoSalario;
            System.out.println("Salario actualizado correctamente.");
        } else {
            System.out.println("Error, El salario no puede ser un valor negativo. No se realizó la modificación.");
        }
    
    }
}
