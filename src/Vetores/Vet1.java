package Vetores;

import java.util.Scanner;

public class Vet1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //1. Escreva um programa que leia um vetor com 8 elementos, e imprima a multiplicação
        //dos elementos lidos.

        System.out.println("qual tamanho do vetor?: ");
        int n = sc.nextInt();

        int[] vect = new int[n];

        for (int i=0; i<n; i++) {
            vect[i] = sc.nextInt();
        }

        int multi = 1;

        for (int i=0; i<n; i++) {
            multi = vect[i] * multi;
        }

        System.out.print("multiplicação dos elementos: " + multi);

        sc.close();
    }
}
