package Vetores;

import java.util.Scanner;

public class Vet6 {
    public static void main(String[] args) {
// Fazer um programa que leia um vetor de 10 posições e um valor N. Após
        // pesquise se
        // existe o valor N no vetor lido. Se o valor for encontrado, deve ser impressa
        // a posição
        // do numero no vetor (Índice). Se o valor não foi encontrado, deve ser impressa
        // uma
        // mensagem.

        Scanner sc = new Scanner(System.in);
        int[] vet = new int[] { 7, 8, 11, 22, 14, 13, 45, 72, 93, 2 };
        boolean existe = false;

        System.out.println("Digite um numero para ver se existe no vetor: ");
        int n = sc.nextInt();

        for (int i = 0; i < 10; i++) {
            if (vet[i] == n) {
                existe = true;
                System.out.println("a posicao do " + n + " é " + i);
            }

        }
        if (existe == false) {
            System.out.println("o numero digitado não existe no vetor");
        }

        System.out.println("vetor: ");

        for (int i = 0; i<10; i++) {
            System.out.print(vet[i] + " ");
        }

        sc.close();
    }
}
