package proyecto_7;

public class PruebaCuentaBancaria {
    public static void main(String[] args) throws Exception {
      
        System.out.println("--- 1. Creando cuenta bancaria 1 (Ahorros) ---");
        CuentaBancaria cuenta1 = new CuentaBancaria(123456789, "Ahorros", 500000.0);
        cuenta1.mostrarInfoCuenta();

        System.out.println("\n--- 2. Acceso y modificación de atributos ---");
        
        // A. Acceso permitido (atributo público)
        System.out.println("Tipo de cuenta inicial de cuenta1: " + cuenta1.tipoCuenta);
        cuenta1.tipoCuenta = "Corriente";
        System.out.println("Tipo de cuenta modificado: " + cuenta1.tipoCuenta);
        // B. Acceso controlado (setter público)
        System.out.println("\nIntentando depositar 50000.0 usando setSaldo()...");
        cuenta1.setSaldo(cuenta1.getSaldo() + 50000.0);

        //C. Intento de acceso directo al atributo PRIVADO (numeroCuenta)
        // ESTA SECCIÓN GENERA EL ERROR DE COMPILACIÓN
        System.out.println("\n--- 3. Demostración de error de compilación ---");
        System.out.println("Intento de acceso directo a la propiedad 'numeroCuenta' (privada).");
        
      // cuenta1.numeroCuenta = 999999999; 
        
        System.out.println("Error de compilación: 'numeroCuenta' tiene acceso privado y no puede ser modificado directamente.");
        
        System.out.println("\n--- 4. Verificación Final ---");
        cuenta1.mostrarInfoCuenta();
     
    }
}
