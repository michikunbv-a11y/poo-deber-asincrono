public class Vehiculo {
    // Estáticas: una sola copia, compartida por todos los objetos
    private static int totalRegistrados = 0;
    public static final double TARIFA_HORA = 1.00;

    // De instancia: cada objeto tiene la suya
    private final String placa;
    private final int horas;

    public Vehiculo(String placa, int horas) {
        this.placa = placa;
        this.horas = horas;
        totalRegistrados++;
    }

    // Método de instancia: usa los datos de un objeto concreto
    public double calcularPago() {
        return horas * TARIFA_HORA;
    }

    public String getPlaca() {
        return placa;
    }

    // Método estático: se llama con el nombre de la clase
    public static int getTotalRegistrados() {
        return totalRegistrados;
    }
}
