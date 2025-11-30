public class main {
    public static void main(String[] args) {
        
        // Crear objeto con el constructor por defecto
        System.out.println("=== PRUEBA CONSTRUCTOR POR DEFECTO ===");
        clima clima1 = new clima();
        clima1.mostrarDatos();

        System.out.println("\n====================================\n");
        
        // Crear objeto con el constructor con parámetros
        System.out.println("=== PRUEBA CONSTRUCTOR CON PARAMETROS ===");
        clima clima2 = new clima(
                "Cartagena",
                32.5,
                40,
                70,
                15
        );

        clima2.mostrarDatos();

        System.out.println("\n====================================\n");

        // Modificar valores con setters
        System.out.println("=== PRUEBA SETTERS ===");
        clima2.setGradosCentigrados(28.3);
        clima2.setHumedad(80);
        clima2.setProbPrecipitacion(50);
        clima2.setViento(10);

        System.out.println("Nuevos valores después de usar SETTERS:");
        clima2.mostrarDatos();

        System.out.println("\n====================================\n");

        // Mostrar conversión a Fahrenheit
        System.out.println("=== PRUEBA CONVERSION A FAHRENHEIT ===");
        System.out.println("Temperatura en °F: " + clima2.convertirAFahrenheit());
    }
}
