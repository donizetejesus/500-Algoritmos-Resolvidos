public class Exercicio26 {
    public static void main(String[] args) {
        int a = 48;
        int b = 18;
        
        System.out.println("MDC de " + a + " e " + b + " é: " + mdc(a, b));
        
        // Testar com outros valores
        System.out.println("MDC de 56 e 32: " + mdc(56, 32));
        System.out.println("MDC de 81 e 27: " + mdc(81, 27));
    }
    
    public static int mdc(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}