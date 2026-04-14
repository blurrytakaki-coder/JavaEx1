package exjava;

public class ex {
   public class Main {

    public static int maior(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {

        // 3. Uso
        int maximo = maior(10, 42);
        System.out.println("Maior número: " + maximo);
    }
} 
}
