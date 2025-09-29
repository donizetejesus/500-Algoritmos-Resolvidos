public class Exercicio46 {
    public static void main(String[] args) {
        int[] vetor = {64, 25, 12, 22, 11, 90, 5};
        
        System.out.println("Vetor original:");
        imprimirVetor(vetor);
        
        selectionSort(vetor);
        
        System.out.println("\nVetor ordenado:");
        imprimirVetor(vetor);
    }
    
    public static void selectionSort(int[] vetor) {
        int n = vetor.length;
        
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            
            for (int j = i + 1; j < n; j++) {
                if (vetor[j] < vetor[indiceMenor]) {
                    indiceMenor = j;
                }
            }
            
            // Troca o elemento atual com o menor encontrado
            int temp = vetor[indiceMenor];
            vetor[indiceMenor] = vetor[i];
            vetor[i] = temp;
        }
    }
    
    public static void imprimirVetor(int[] vetor) {
        for (int valor : vetor) {
            System.out.print(valor + " ");
        }
    }
}