package Vetores;

import java.util.Scanner;

public class VetRepeticao {
    public static void main(String[] args) {
        // QUANDO VC N QUER DEFINIR TAMANHO DO VETOR

        Scanner sc = new Scanner(System.in);

        int cont = 0;
        int[] vet = new int[7];
        int[] vet2 = new int[7];

        // System.out.println("Digite os numeros e 999 pra sair: ");

        // for (int i = 0; i < 100; i++) {
        // int input = sc.nextInt();
        // if (input != 999) {
        // vet[i] = input;
        // cont++;
        // } else {
        // break;
        // }
        // }
        // System.out.println("vetor: ");
        // for (int i = 0; i <cont; i++) {
        // System.out.print(vet[i] + " ");
        // }

        System.out.println("Digite 7 numeros: ");

        for (int i = 0; i < vet.length; i++) {
            vet[i] = sc.nextInt();
        }

        System.out.println("Vetor original: ");
        for (int i = 0; i < vet.length; i++) {
            System.out.print(vet[i] + " ");
        }

        for (int i = 0; i < vet.length; i++) {
            boolean existe = false;
            for (int j = 0; j < cont; j++) {
                if (vet2[j] == vet[i]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                vet2[cont] = vet[i];
                cont++;
            }

        }
        System.out.println();

        System.out.println("Vetor sem repeticoes: ");
        for (int i = 0; i < cont; i++) {
            System.out.print(vet2[i] + " ");
        }

        sc.close();
    }
}
