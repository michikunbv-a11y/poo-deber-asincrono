public class Main {
    public static void main(String[] args) {
        System.out.println("Vehículos al inicio: " + Vehiculo.getTotalRegistrados());

        Vehiculo auto1 = new Vehiculo("IBA-1234", 2);
        Vehiculo auto2 = new Vehiculo("PBC-5678", 5);

        System.out.println(auto1.getPlaca() + " paga $" + auto1.calcularPago());
        System.out.println(auto2.getPlaca() + " paga $" + auto2.calcularPago());

        System.out.println("Vehículos registrados: " + Vehiculo.getTotalRegistrados());
    }
}
