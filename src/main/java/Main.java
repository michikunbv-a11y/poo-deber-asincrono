public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(100);

        System.out.printf("Total con IVA 15%%: $%.2f%n",
                Pedido.CalculadoraImpuestos.calcularTotal(pedido.getSubtotal()));
        System.out.printf("Total con IVA 8%%: $%.2f%n",
                Pedido.CalculadoraImpuestos.calcularTotal(pedido.getSubtotal(), 8));
    }
}
