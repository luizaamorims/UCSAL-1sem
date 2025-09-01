package Vetores;

import java.util.Scanner;

public class Vet3 {
    public static void main(String[] args) {
//Escreva um programa que leia um vetor de inteiros de 10 posições e escreva os índices
        //dos elementos que forem impares.

        Scanner sc = new Scanner(System.in);

        int[] vet = new int[10];


        for (int i=0; i<10; i++) {
            vet[i] = sc.nextInt();
        }

        for (int i= 0; i<10; i++) {
            if (vet[i] % 2 != 0) {
                System.out.println("indice: " + i);
            }
        }

        sc.close();
    }
}
