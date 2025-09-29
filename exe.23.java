public class Exercicio23 {
    public static void main(String[] args) {
        int[] vetor = {2, 5, 8, 12, 16, 23, 38, 45, 67, 89};
        int alvo = 23;
        
        System.out.println("Vetor ordenado:");
        imprimirVetor(vetor);
        
        int resultado = buscaBinaria(vetor, alvo);
        
        if (resultado != -1) {
            System.out.println("\nElemento " + alvo + " encontrado na posição: " + resultado);
        } else {
            System.out.println("\nElemento " + alvo + " não encontrado");
        }
    }
    
    public static int buscaBinaria(int[] vetor, int alvo) {
        int esquerda = 0;
        int direita = vetor.length - 1;
        
        while (esquerda <= direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            
            if (vetor[meio] == alvo) {
                return meio;
            }
            
            if (vetor[meio] < alvo) {
                esquerda = meio + 1;
            } else {
                direita = meio - 1;
            }
        }
        
        return -1;
    }
    
    public static void imprimirVetor(int[] vetor) {
        for (int valor : vetor) {
            System.out.print(valor + " ");
        }
    }
}