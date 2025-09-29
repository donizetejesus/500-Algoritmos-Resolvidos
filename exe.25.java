public class Exercicio25 {
    public static void main(String[] args) {
        String[] palavras = {"arara", "java", "radar", "programacao", "rever"};
        
        for (String palavra : palavras) {
            System.out.println("'" + palavra + "' é palíndromo? " + ehPalindromo(palavra));
        }
    }
    
    public static boolean ehPalindromo(String texto) {
        texto = texto.toLowerCase().replaceAll("\\s+", "");
        int esquerda = 0;
        int direita = texto.length() - 1;
        
        while (esquerda < direita) {
            if (texto.charAt(esquerda) != texto.charAt(direita)) {
                return false;
            }
            esquerda++;
            direita--;
        }
        return true;
    }
}