public class Exercicio12 {
    public static void main(String[] args) {
        int n = 20;
        System.out.println("Sequência de Fibonacci até " + n + " termos:");
        
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
    
    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}