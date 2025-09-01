package Vetores;

import java.util.Scanner;

public class Vet7 {
    public static void main(String[] args) {
// Fazer um programa para ler uma sequência de até 20 números inteiros e
        // positivos, e
        // armazená-los em um vetor. Em seguida deve ser gerado um segundo vetor
        // contendo
        // todos os elementos da sequência lida, sem repetições. No final, o programa
        // deverá
        // imprimir as duas sequências.
        Scanner sc = new Scanner(System.in);

        int[] vet1 = new int[5];
        int[] vet2 = new int[5];
        int cont2 = 0;
        int n;

        System.out.println("Digite uma sequencia de 5 numeros inteiros e positivos: ");

        for (int i = 0; i < vet1.length; i++) {
            boolean existe = false;
            n = sc.nextInt();
            if (n > 0) {
                vet1[i] = n;
            }
            if (n < 0) {
                break;
            }

            for (int j = 0; j < cont2; j++) {
                if (vet2[j] == n) {
                    existe = true;
                    break;
                }
            }
            if (existe == false) {
                vet2[cont2] = n;
                cont2++;
            }
        }

        System.out.println("Vetor original: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(vet1[i] + " ");
        }

        System.out.println(); //pular linha


        System.out.println("Vetor novo sem repetições: ");
        for (int i = 0; i < cont2; i++) {
            System.out.print(vet2[i] + " ");
        }

        sc.close();
    }
}
