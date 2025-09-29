public class Exercicio27 {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        
        System.out.println("MMC de " + a + " e " + b + " é: " + mmc(a, b));
        
        // Testar com outros valores
        System.out.println("MMC de 8 e 6: " + mmc(8, 6));
        System.out.println("MMC de 15 e 25: " + mmc(15, 25));
    }
    
    public static int mmc(int a, int b) {
        return (a * b) / mdc(a, b);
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