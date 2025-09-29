public class Exercicio43 {
    public static void main(String[] args) {
        int[][] matriz2x2 = {
            {4, 3},
            {2, 1}
        };
        
        int[][] matriz3x3 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("Matriz 2x2:");
        imprimirMatriz(matriz2x2);
        System.out.println("Determinante: " + determinante2x2(matriz2x2));
        
        System.out.println("\nMatriz 3x3:");
        imprimirMatriz(matriz3x3);
        System.out.println("Determinante: " + determinante3x3(matriz3x3));
    }
    
    public static int determinante2x2(int[][] matriz) {
        return matriz[0][0] * matriz[1][1] - matriz[0][1] * matriz[1][0];
    }
    
    public static int determinante3x3(int[][] matriz) {
        return matriz[0][0] * (matriz[1][1] * matriz[2][2] - matriz[1][2] * matriz[2][1])
             - matriz[0][1] * (matriz[1][0] * matriz[2][2] - matriz[1][2] * matriz[2][0])
             + matriz[0][2] * (matriz[1][0] * matriz[2][1] - matriz[1][1] * matriz[2][0]);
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