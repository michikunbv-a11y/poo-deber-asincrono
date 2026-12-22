public class Pedido {
    private final double subtotal;

    public Pedido(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Clase estática anidada: no necesita un objeto Pedido
    public static class CalculadoraImpuestos {
        public static final double IVA_ECUADOR = 15;

        public static double calcularTotal(double subtotal) {
            return calcularTotal(subtotal, IVA_ECUADOR);
        }

        public static double calcularTotal(double subtotal, double porcentajeIva) {
            return subtotal + subtotal * porcentajeIva / 100;
        }
    }
}
