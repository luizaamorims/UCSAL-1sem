package Matriz;

import java.util.Scanner;

public class Mat4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat = new int[2][2];
        int[][] mat2 = new int[2][2];
        int[][] mat3 = new int[2][2];

        System.out.println("digite a primeira matriz 2,2: ");

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("digite a segunda matriz 2,2: ");

        for (int i = 0; i < mat2.length; i++) {
            for (int j = 0; j < mat2[i].length; j++) {
                mat2[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < mat3.length; i++) {
            for (int j = 0; j < mat3[i].length; j++) {
                mat3[i][j] = mat[i][j] * mat2[i][j];
            }
        }
        System.out.println("matriz gerada: ");

        for (int i = 0; i < mat3.length; i++) {
            for (int j = 0; j < mat3[i].length; j++) {
                System.out.print(mat3[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
