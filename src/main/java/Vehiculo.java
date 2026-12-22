public class Vehiculo {

    private static int totalRegistrados = 0;
    public static final double TARIFA_HORA = 1.00;


    private final String placa;
    private final int horas;

    public Vehiculo(String placa, int horas) {
        this.placa = placa;
        this.horas = horas;
        totalRegistrados++;
    }

 
    public double calcularPago() {
        return horas * TARIFA_HORA;
    }

    public String getPlaca() {
        return placa;
    }

    public static int getTotalRegistrados() {
        return totalRegistrados;
    }
}
