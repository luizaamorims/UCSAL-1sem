package Matriz;

import java.util.Scanner;

public class Mat8 {
    public static void main(String[] args) {
        // jogo aposta

        int[][] mat = new int[5][3];
        int[][] mat2 = { { 0, 1, 0 }, { 1, 0, 0 }, { 1, 0, 0 }, { 0, 0, 1 }, { 1, 0, 0 } };

        leia(mat);
        int result = comparacao(mat, mat2);
        System.out.println("De 5 jogos, vc acertou " + result);
        System.out.println("Suas apostas: ");
        mostrar(mat);
        System.out.println("Resultado dos jogos: ");
        mostrar(mat2);
    }

    public static void leia(int[][] mat) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite suas apostas: ");
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
                sc.close();

            }

        }
    }

    public static int comparacao(int[][] mat, int[][] mat2) {
        int pontuacao = 0;
        for (int i = 0; i < mat2.length; i++) {
            for (int j = 0; j < mat2[i].length; j++) {
                if (mat2[i][j] == 1 && mat[i][j] == 1) {
                    pontuacao++;
                    break;
                }
            }
        }
        return pontuacao;

    }

    public static void mostrar(int mat2[][]) {
        for (int i = 0; i < mat2.length; i++) {
            for (int j = 0; j < mat2[i].length; j++) {
                System.out.print("| " + mat2[i][j] + " | ");
            }
            System.out.println();
        }
    }
}
