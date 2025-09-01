package Matriz;

import java.util.Scanner;

public class Mat6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat = new int[4][4];
        int somadiagonalsec = 0;

        System.out.println("digite a matriz 4,4: ");

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (i + j == 3) {
                    somadiagonalsec = somadiagonalsec + mat[i][j];
                }
            }

        }

        System.out.println("a soma da diagonal secundaria é: " + somadiagonalsec);

        sc.close();
    }
}
