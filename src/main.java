public class main {

    public static void main(String[] args) {

        Pasajero p1 = new Pasajero();
        System.out.println("= PASAJERO 1 (Constructor por defecto) =");
        p1.mostrarDatos();

        System.out.println();

        Pasajero p2 = new Pasajero(
                "CC",
                "123456789",
                "Santiago García",
                "08:00",
                "10:30",
                "2h 30min",
                "AV9080",
                "Avianca",
                350000,
                "Airbus A320"
        );

        System.out.println("= PASAJERO 2 (Constructor con parámetros) =");
        p2.mostrarDatos();

        System.out.println();

        System.out.println("= PROBANDO DESCUENTO =");
        p2.aplicarDescuento(true);   // 
        p2.mostrarDatos();           // 

        System.out.println();

        System.out.println("= PROBANDO CANCELACIÓN =");
        p2.cancelarVuelo();
    }
}
