public class Exercicio16 {
    public static void main(String[] args) {
        int numero = 10;
        System.out.println("Fatorial de " + numero + " é: " + fatorial(numero));
        
        // Mostrar fatoriais de 1 a 10
        System.out.println("\nFatoriais de 1 a 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + "! = " + fatorial(i));
        }
    }
    
    public static long fatorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * fatorial(n - 1);
    }
}