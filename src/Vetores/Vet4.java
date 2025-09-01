package Vetores;

import java.util.Scanner;

public class Vet4 {
    public static void main(String[] args) {
        // Leia dois vetores VET1 e VET2, ambos com 10 elementos cada, sendo que só
        // devem
        // ser aceitos valores em ordem crescente. Após gere e imprima o vetor VET3,
        // resultado
        // da intercalação de VET1 e VET2.

        Scanner sc = new Scanner(System.in);

        int vet1[] = new int[5];
        int vet2[] = new int[5];
        int vet3[] = new int[10];
        int k = 0;

        System.out.println("Informe 5 numeros: ");
        for (int i = 0; i < vet1.length; i++) {
            vet1[i] = sc.nextInt();
            if ((i > 0) && (vet1[i] < vet1[i - 1])) {
                System.out.println("Informe um numero maior");
                i--;

            }
        }

        System.out.println("Informe mais 5 numeros: ");
        for (int i = 0; i < vet2.length; i++) {
            vet2[i] = sc.nextInt();
            if ((i > 0) && (vet2[i] < vet2[i - 1])) {
                System.out.println("Informe um numero maior");
                i--;

            }
        }
        for (int i = 0; i < vet1.length; i++) {
            vet3[k] = vet1[i];
            k++;
            vet3[k] = vet2[i];
            k++;
        }

        System.out.println("Valores intercalados: ");
        for (int i = 0; i < vet3.length; i++) {
            System.out.print(vet3[i] + " ");

        }
    }
}
