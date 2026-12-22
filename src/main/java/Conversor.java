public class Conversor {
    public enum Temperatura { FAHRENHEIT }
    public enum Distancia { KILOMETROS }

    // Constructor privado: impide crear objetos de esta clase
    private Conversor() {
    }

    // Sobrecarga: mismo nombre, distinta lista de parámetros
    public static double convertir(double celsius, Temperatura destino) {
        return celsius * 9 / 5 + 32;
    }

    public static double convertir(double metros, Distancia destino) {
        return metros / 1000;
    }
}
