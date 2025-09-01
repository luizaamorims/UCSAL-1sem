package Vetores;

import java.util.Scanner;

public class importante {
    public static void main(String[] args) {
        int[] vet = new int[7];
        int[] vet2 = new int[7];
        int[] vet3 = new int[14];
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

    public static void intercalar(int vet[], int vet2[], int vet3[]) {
        int k = 0;
        for (int i = 0; i < vet.length; i++) {
            vet3[k] = vet[i];
            k++;
            vet3[k] = vet2[i];
            k++;
        }
    }

    public static void unir(int vet[], int vet2[], int vet3[]) {
        for (int i = 0; i < vet.length; i++) {
            vet3[i] = vet[i];
        }

        for (int i = 0; i < vet2.length; i++) {
            vet3[7 + i] = vet2[i];
        }
    }

    public static void semrepeticoes(int vet[], int vet2[], int vet3[]) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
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
        sc.close();
    }
}
