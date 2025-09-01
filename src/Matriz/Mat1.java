package Matriz;

import java.util.Scanner;

public class Mat1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat = new int[5][2];
        int produto = 1;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                produto = mat[i][j] * mat[i][j];
            }
        }

        System.out.println(produto);

        sc.close();
    }
}
