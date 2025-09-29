public class Exercicio48 {
    public static void main(String[] args) {
        int[] numeros = {10, 25, 37, 128, 255, 1024};
        
        System.out.println("Conversão Decimal para Binário:");
        System.out.println("DECIMAL\tBINÁRIO");
        
        for (int numero : numeros) {
            System.out.println(numero + "\t" + decimalParaBinario(numero));
        }
    }
    
    public static String decimalParaBinario(int decimal) {
        if (decimal == 0) return "0";
        
        StringBuilder binario = new StringBuilder();
        
        while (decimal > 0) {
            int resto = decimal % 2;
            binario.insert(0, resto); // Insere no início
            decimal /= 2;
        }
        
        return binario.toString();
    }
}