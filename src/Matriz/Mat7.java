package Matriz;

import java.util.Scanner;

public class Mat7 {
    public static void main(String[] args) {
        int[][] a = new int[5][5];
        int[][] b = new int[5][5];
        leia(a);
        calcula(a, b);
        imprima(a, b);
    }

    public static void leia(int[][] a) {
        System.out.println("Digite os valores da Matriz:");
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("elemento [" + i + "," + j + "]:");
                a[i][j] = sc.nextInt();
            }
        }
        sc.close();
    }

    public static void calcula(int[][] a, int[][] b) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                b[j][i] = a[i][j];
            }
        }

    }

    public static void imprima(int[][] a, int[][] b) {
        System.out.println("Matriz original:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Matriz transposta:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }
}
