public class Exercicio18 {
    public static void main(String[] args) {
        int[] vetor = {64, 34, 25, 12, 22, 11, 90, 5};
        
        System.out.println("Vetor original:");
        imprimirVetor(vetor);
        
        bubbleSort(vetor);
        
        System.out.println("\nVetor ordenado:");
        imprimirVetor(vetor);
    }
    
    public static void bubbleSort(int[] vetor) {
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    // Troca os elementos
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }
    
    public static void imprimirVetor(int[] vetor) {
        for (int valor : vetor) {
            System.out.print(valor + " ");
        }
    }
}