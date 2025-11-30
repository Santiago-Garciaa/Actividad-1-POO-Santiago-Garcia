public class Pasajero {

    private String tipoDocumento;
    private String numeroDocumento;
    private String nombresApellidos;
    private String horaPartida;
    private String horaLlegada;
    private String duracionVuelo;
    private String codigoVuelo;
    private String aerolinea;
    private double valorPasaje;
    private String claseAvion;

    // Constructor por defecto
    public Pasajero() {
        this.tipoDocumento = "CC";
        this.numeroDocumento = "0000000";
        this.nombresApellidos = "Sin Nombre";
        this.horaPartida = "00:00";
        this.horaLlegada = "00:00";
        this.duracionVuelo = "0h";
        this.codigoVuelo = "AV000";
        this.aerolinea = "Avianca";
        this.valorPasaje = 0.0;
        this.claseAvion = "Airbus A320";
    }

    // Constructor con parámetros
    public Pasajero(String tipoDocumento, String numeroDocumento, String nombresApellidos,
                    String horaPartida, String horaLlegada, String duracionVuelo,
                    String codigoVuelo, String aerolinea, double valorPasaje, String claseAvion) {

        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombresApellidos = nombresApellidos;
        this.horaPartida = horaPartida;
        this.horaLlegada = horaLlegada;
        this.duracionVuelo = duracionVuelo;
        this.codigoVuelo = codigoVuelo;
        this.aerolinea = aerolinea;
        this.valorPasaje = valorPasaje;
        this.claseAvion = claseAvion;
    }

    // Getters y Setters
    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

    public String getNombresApellidos() { return nombresApellidos; }
    public void setNombresApellidos(String nombresApellidos) { this.nombresApellidos = nombresApellidos; }

    public String getHoraPartida() { return horaPartida; }
    public void setHoraPartida(String horaPartida) { this.horaPartida = horaPartida; }

    public String getHoraLlegada() { return horaLlegada; }
    public void setHoraLlegada(String horaLlegada) { this.horaLlegada = horaLlegada; }

    public String getDuracionVuelo() { return duracionVuelo; }
    public void setDuracionVuelo(String duracionVuelo) { this.duracionVuelo = duracionVuelo; }

    public String getCodigoVuelo() { return codigoVuelo; }
    public void setCodigoVuelo(String codigoVuelo) { this.codigoVuelo = codigoVuelo; }

    public String getAerolinea() { return aerolinea; }
    public void setAerolinea(String aerolinea) { this.aerolinea = aerolinea; }

    public double getValorPasaje() { return valorPasaje; }
    public void setValorPasaje(double valorPasaje) { this.valorPasaje = valorPasaje; }

    public String getClaseAvion() { return claseAvion; }
    public void setClaseAvion(String claseAvion) { this.claseAvion = claseAvion; }

    // Método Mostrar Datos
    public void mostrarDatos() {
        System.out.println("------ DATOS DEL PASAJERO ------");
        System.out.println("Documento: " + tipoDocumento + " " + numeroDocumento);
        System.out.println("Nombre: " + nombresApellidos);
        System.out.println("Vuelo: " + codigoVuelo + " (" + aerolinea + ")");
        System.out.println("Partida: " + horaPartida + " - Llegada: " + horaLlegada);
        System.out.println("Duración: " + duracionVuelo);
        System.out.println("Clase de avión: " + claseAvion);
        System.out.println("Valor del pasaje: $" + valorPasaje);
    }

    // Método Descuento
    public void aplicarDescuento(boolean esFrecuente) {
        if (esFrecuente) {
            valorPasaje = 0;
            System.out.println("Pasajero frecuente: ¡Pasaje gratis!");
        } else {
            System.out.println("No se aplica descuento.");
        }
    }

    // Método Cancelación
    public void cancelarVuelo() {
        System.out.println("Vuelo cancelado exitosamente.");
    }
}
