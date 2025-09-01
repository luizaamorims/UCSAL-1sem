package Matriz;

import java.util.Scanner;

public class Mat3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat = new int[3][4];

        int linhamenor = 0;
        int colunamenor = 0;
        int linhamaior = 0;
        int colunamaior = 0;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        int menor = mat[0][0];
        int maior = mat[0][0];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] > maior) {
                    maior = mat[i][j];
                    linhamaior = i;
                    colunamaior = j;
                }
                if (mat[i][j] < menor) {
                    menor = mat[i][j];
                    linhamenor = i;
                    colunamenor = j;
                }
            }
        }
        System.out.println("o maior valor é " + maior + " e esta na linha " + linhamaior + " e coluna " + colunamaior);
        System.out.println("o menor valor é " + menor + " e esta na linha " + linhamenor + " e coluna " + colunamenor);

        sc.close();
    }
}
