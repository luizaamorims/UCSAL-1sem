package Vetores;

import java.util.Scanner;

public class Vet2 {
    public static void main(String[] args) {
        // Escreva um programa que leia dois vetores A e B de 8 elementos cada um e
        // calcula
        // um terceiro vetor C, cujos elementos são resultado da soma dos elementos
        // correspondentes de A e B.

        Scanner sc = new Scanner(System.in);

        int[] vet1 = new int[8];
        int[] vet2 = new int[8];
        int[] vet3 = new int[8];

        for (int i = 0; i < vet1.length; i++) {
            vet1[i] = sc.nextInt();
        }

        System.out.println("segundo vetor: ");

        for (int i = 0; i <vet2.length; i++) {
            vet2[i] = sc.nextInt();
        }

        for (int i = 0; i < vet3.length; i++) {
            vet3[i] = vet1[i] + vet2[i];
        }


        System.out.println("vetor 3: ");

        for (int i = 0; i < vet3.length; i++) {
            System.out.println(vet3[i]);
        }

        sc.close();

    }
}
