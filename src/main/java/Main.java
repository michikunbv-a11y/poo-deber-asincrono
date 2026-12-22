public class Main {
    public static void main(String[] args) {
        System.out.println("Instancias: " + Contador.getTotalInstancias());
        new Contador();
        new Contador();
        new Contador();
        System.out.println("Instancias: " + Contador.getTotalInstancias());
    }
}
