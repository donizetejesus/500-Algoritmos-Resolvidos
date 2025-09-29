public class Exercicio44 {
    public static void main(String[] args) {
        String texto = "Programação em Java é muito interessante!";
        
        System.out.println("Texto: " + texto);
        
        int[] contagem = contarVogaisConsoantes(texto);
        
        System.out.println("Vogais: " + contagem[0]);
        System.out.println("Consoantes: " + contagem[1]);
    }
    
    public static int[] contarVogaisConsoantes(String texto) {
        texto = texto.toLowerCase();
        int vogais = 0;
        int consoantes = 0;
        
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            
            if (Character.isLetter(c)) {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                    c == 'á' || c == 'é' || c == 'í' || c == 'ó' || c == 'ú' ||
                    c == 'â' || c == 'ê' || c == 'î' || c == 'ô' || c == 'û' ||
                    c == 'ã' || c == 'õ') {
                    vogais++;
                } else {
                    consoantes++;
                }
            }
        }
        
        return new int[]{vogais, consoantes};
    }
}