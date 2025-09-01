package Vetores;

import java.util.Scanner;

public class Vet9 {
    public static void main(String[] args) {
// Escreva um programa que leia duas seqüências de até 10 elementos de números
        //inteiros e positivos (o número 999 indica o término de cada seqüência). Em seguida
        //ele deve gerar um vetor C que seja a união entre estas duas seqüências iniciais e um
        //	vetor D com os elementos do vetor A que não existem no vetor B (A complementar B).
        //Obs: Um vetor não deverá conter elementos repetidos. No entanto poderão existir
        //	elementos de um vetor repetidos em outro vetor.

        int[] a = new int[10];
        int[] b = new int[10];
        int[] uniao = new int[20];

        levet(a);
        levet(b);
        uniaovet(a, b, uniao);
        escrevevet(uniao);
    }

    public static void levet(int vet[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe os dados e 999 pra sair: ");
        for (int i = 0; i < vet.length; i++) {
            int input = sc.nextInt();
            if (input == 999) {
                break;
            }
            vet[i] = input;
        }
        sc.close();

    }

    public static void escrevevet(int vet[]) {
        for (int i = 0; i < vet.length; i++) {
            System.out.println(vet[i]);
        }
    }

    public static void uniaovet(int vet[], int vet2[], int uniao[]) {
        for (int i = 0; i < vet.length; i++) {
            uniao[i] = vet[i];
        }

        for (int i = 0; i < vet.length; i++) {
            uniao[10 + i] = vet2[i];
        }
    }
}
