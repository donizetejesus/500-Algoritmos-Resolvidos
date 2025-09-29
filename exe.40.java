public class Exercicio40 {
    public static void main(String[] args) {
        int[][] matrizA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        int[][] matrizB = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };
        
        System.out.println("Matriz A:");
        imprimirMatriz(matrizA);
        
        System.out.println("\nMatriz B:");
        imprimirMatriz(matrizB);
        
        int[][] soma = somarMatrizes(matrizA, matrizB);
        
        System.out.println("\nSoma das matrizes:");
        imprimirMatriz(soma);
    }
    
    public static int[][] somarMatrizes(int[][] a, int[][] b) {
        int linhas = a.length;
        int colunas = a[0].length;
        int[][] resultado = new int[linhas][colunas];
        
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                resultado[i][j] = a[i][j] + b[i][j];
            }
        }
        
        return resultado;
    }
    
    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}