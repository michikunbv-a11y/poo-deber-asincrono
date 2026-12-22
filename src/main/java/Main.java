public class Main {
    public static void main(String[] args) {
        double f = Conversor.convertir(25, Conversor.Temperatura.FAHRENHEIT);
        double km = Conversor.convertir(3500, Conversor.Distancia.KILOMETROS);

        System.out.println("25 °C = " + f + " °F");
        System.out.println("3500 m = " + km + " km");
    }
}
