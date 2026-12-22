public class Conversor {
    public enum Temperatura { FAHRENHEIT }
    public enum Distancia { KILOMETROS }


    private Conversor() {
    }

 
    public static double convertir(double celsius, Temperatura destino) {
        return celsius * 9 / 5 + 32;
    }

    public static double convertir(double metros, Distancia destino) {
        return metros / 1000;
    }
}
