package Vetores;

import java.util.Scanner;

public class Vet10 {
    public static void main(String[] args) {
        int[] vet = new int[5];

        leitura(vet);
        ordernar(vet);
        System.out.println("Vetor ordenado: ");
        imprimir(vet);

    }

    public static void leitura(int vet[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva um vetor de tamanho 5");
        for (int i = 0; i < vet.length; i++) {
            vet[i] = sc.nextInt();
            sc.close();
        }

    }

    public static void ordernar(int vet[]) {
        int aux;
        for (int i = 0; i < vet.length; i++) {
            for (int j = i + 1; j < vet.length; j++) {
                if (vet[i] > vet[j]) {
                    aux = vet[i];
                    vet[i] = vet[j];
                    vet[j] = aux;
                }
            }
        }
    }

    public static void imprimir(int vet[]) {
        for (int i = 0; i < vet.length; i++) {
            System.out.print(vet[i] + " ");
        }
    }
}
