public class Exercicio41 {
    public static void main(String[] args) {
        int[][] matrizA = {
            {1, 2, 3},
            {4, 5, 6}
        };
        
        int[][] matrizB = {
            {7, 8},
            {9, 10},
            {11, 12}
        };
        
        System.out.println("Matriz A (2x3):");
        imprimirMatriz(matrizA);
        
        System.out.println("\nMatriz B (3x2):");
        imprimirMatriz(matrizB);
        
        int[][] multiplicacao = multiplicarMatrizes(matrizA, matrizB);
        
        System.out.println("\nMultiplicação das matrizes (2x2):");
        imprimirMatriz(multiplicacao);
    }
    
    public static int[][] multiplicarMatrizes(int[][] a, int[][] b) {
        int linhasA = a.length;
        int colunasA = a[0].length;
        int colunasB = b[0].length;
        
        int[][] resultado = new int[linhasA][colunasB];
        
        for (int i = 0; i < linhasA; i++) {
            for (int j = 0; j < colunasB; j++) {
                for (int k = 0; k < colunasA; k++) {
                    resultado[i][j] += a[i][k] * b[k][j];
                }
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