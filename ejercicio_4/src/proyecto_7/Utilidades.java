package proyecto_7;

// Archivo: Utilidades.java

public class Utilidades {

    // 1. Método público y estático para SUMAR
    public static double suma(double a, double b) {
        return a + b;
    }

    // 2. Método público y estático para RESTAR
    public static double resta(double a, double b) {
        return a - b;
    }

    // 3. Método público y estático para MULTIPLICAR
    public static double multiplicacion(double a, double b) {
        return a * b;
    }

    // 4. Método público y estático para DIVIDIR (con validación de división por cero)
    public static double division(double a, double b) {
        if (b == 0) {
            System.err.println("No se puede dividir por cero.");
            return Double.NaN; 
        }
        return a / b;
    }
}