public class Contador {
    private static int totalInstancias = 0;

    public Contador() {
        totalInstancias++;
    }

    public static int getTotalInstancias() {
        return totalInstancias;
    }
}
