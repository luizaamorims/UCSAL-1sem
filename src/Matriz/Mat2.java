package Matriz;

import java.util.Scanner;

public class Mat2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat = new int[3][5];
        boolean encontrado = false;

        System.out.println("Digite uma matriz 3,5: ");

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.print("Digite um numero: ");
        int n = sc.nextInt();

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == n) {
                    encontrado = true;
                    System.out.println("o elemento está na linha " + i + " e na coluna " + j);
                    break;
                }
            }
        }

        if (encontrado == false) {
            System.out.println("elemento não encontrado");
        }

        sc.close();

    }
}
