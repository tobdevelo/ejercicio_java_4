package proyecto_7;
public class PrincipalEmpleado {
    public static void main(String[] args) throws Exception {
        System.out.println("Creando empleado 1");
        Empleado empleado1 = new Empleado("Mauricio Aguilar", 3500000);
        System.out.println("Nombre: " + empleado1.nombre + ", Salario: " + empleado1.getSalario());

        System.out.println("\nCreando empleado 2 sin parametros (Usando constructor por defecto)");
        Empleado empleado2 = new Empleado();
        System.out.println("Nombre: " + empleado2.nombre + ", Salario: " + empleado2.getSalario());

        System.out.println("\nActualizando el nombre y salario del empleado 2");
        empleado2.nombre = "Diana del castillo";
        empleado2.setSalario(4000000);  
        System.out.println("Nombre: " + empleado2.nombre + ", Salario: " + empleado2.getSalario());

    }
}
