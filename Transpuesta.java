
 import java.util.Scanner;

public class Transpuesta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("agregar numero de filas (n): ");
        int n = scanner.nextInt();

        System.out.print("Ingrese numero de columnas (m): ");
        int m = scanner.nextInt();

        int[][] matriz = new int[n][m];

        System.out.println("Ingrese los elementos de la matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\n matriz original:");
        imprimirMatriz(matriz);

        int[][] traspuesta = new int[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                traspuesta[j][i] = matriz[i][j];
            }
        }

        System.out.println("\n matriz traspuesta:");
        imprimirMatriz(traspuesta);

        scanner.close();
    }

    public static void imprimirMatriz(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }
}   

