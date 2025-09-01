package Vetores;

import java.util.Scanner;

public class Vet5 {
    public static void main(String[] args) {
        // Escreva um programa que lê um vetor com 12 elementos e determine o maior e o
        // menor elemento desse vetor, e também as suas respectivas posições. Admita que
        // exista uma única ocorrência para cada valor.
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[12];

        for (int i = 0; i < 12; i++) {
            vet[i] = sc.nextInt();
        }

        int maior = vet[0];
        int menor = vet[0];
        int posicaomenor = 0;
        int posicaomaior = 0;

        for (int i = 0; i < 12; i++) {
            if (vet[i] > maior) {
                maior = vet[i];
                posicaomaior = i;
            }
            if (vet[i] < menor) {
                menor = vet[i];
                posicaomenor = i;
            }

        }

        System.out.println("o maior valor é " + maior + " e esta na posicao " + posicaomaior);
        System.out.println("o menor valor é " + menor + " e esta na posicao " + posicaomenor);

        sc.close();

    }
}
