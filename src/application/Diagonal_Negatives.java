package src.application;
import java.util.Locale;
import java.util.Scanner;

public class Diagonal_Negatives {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual a ordem da matriz? ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];


        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Elemento [" + i + "," + j + "]:");
                matrix[i][j] = sc.nextInt();
            }
        }

        sc.nextLine();
        System.out.println("DIAGONAL PRINCIPAL:");
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(matrix[i][i] + " ");
        }

        int count = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] < 0) {
                    count++;
                }
            }
        }
        System.out.println(" ");
        System.out.println("QUANTIDADE DE NEGATIVOS = " + count);

        sc.close();
    }
}
