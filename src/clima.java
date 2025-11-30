import java.time.LocalDate;

public class clima { 
    
    private String ciudad;
    private String fechaActual;
    private double gradosCentigrados;
    private double probPrecipitacion;
    private double humedad;
    private double viento;

    // Constructor por defecto
    public clima() {
        this.ciudad = "Desconocida";
        this.fechaActual = LocalDate.now().toString();
        this.gradosCentigrados = 0;
        this.probPrecipitacion = 0;
        this.humedad = 0;
        this.viento = 0;
    }

    // Constructor con parámetros
    public clima(String ciudad, double gradosCentigrados, double probPrecipitacion, double humedad, double viento) {
        this.ciudad = ciudad;
        this.fechaActual = LocalDate.now().toString();
        this.gradosCentigrados = gradosCentigrados;
        this.probPrecipitacion = probPrecipitacion;
        this.humedad = humedad;
        this.viento = viento;
    }

    // Getters y Setters
    public String getCiudad() {return ciudad;}
    public void setCiudad(String ciudad) {this.ciudad = ciudad;}

    public String getFechaActual() {return fechaActual;}
   
    public double getGradosCentigrados() {return gradosCentigrados;}
    public void setGradosCentigrados(double gradosCentigrados) {this.gradosCentigrados = gradosCentigrados;}

    public double getProbPrecipitacion() {return probPrecipitacion;}
    public void setProbPrecipitacion(double probPrecipitacion) {this.probPrecipitacion = probPrecipitacion;}

    public double getHumedad() {return humedad;}
    public void setHumedad(double humedad) {this.humedad = humedad;}

    public double getViento() {return viento;}
    public void setViento(double viento) {this.viento = viento;}

    // Convertir grados
    public double convertirAFahrenheit() {
        return (gradosCentigrados * 9/5) + 32;
    }

    // Mostrar datos
    public void mostrarDatos() {
        System.out.println("----- ESTADO DEL CLIMA -----");
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Fecha: " + fechaActual);
        System.out.println("Temperatura: " + gradosCentigrados + "°C (" + convertirAFahrenheit() + "°F)");
        System.out.println("Precipitaciones: " + probPrecipitacion + "%");
        System.out.println("Humedad: " + humedad + "%");
        System.out.println("Viento: " + viento + " km/h");
    }
}
