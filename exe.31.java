public class Exercicio31 {
    public static void main(String[] args) {
        int[] numeros = {12345, 9876, 100, 7, 12321};
        
        for (int numero : numeros) {
            System.out.println("Número: " + numero + " | Invertido: " + inverterNumero(numero));
        }
    }
    
    public static int inverterNumero(int numero) {
        int invertido = 0;
        
        while (numero != 0) {
            int digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero /= 10;
        }
        
        return invertido;
    }
}