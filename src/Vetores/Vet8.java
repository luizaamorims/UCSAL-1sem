package Vetores;

import java.util.Arrays;
import java.util.Scanner;

public class Vet8 {
    public static void main(String[] args) {
// Escreva um programa que leia duas cadeias de até 10 caracteres cada uma e
        // verifica
        // se elas são anagramas, imprimindo a mensagem correspondente.
        // Obs: anagramas: palavras que tem as mesmas letras

        Scanner sc = new Scanner(System.in);
        boolean anagramas = true;

        System.out.println("Digite uma cadeia de até 10 caracteres: ");
        String cadeia1 = sc.next();

        System.out.println("Digite uma segunda cadeia de até 10 caracteres: ");
        String cadeia2 = sc.next();

        if (cadeia1.length() != cadeia2.length()) {
            System.out.println("As cadeias não são anagramas");
        } else {
            char[] array1 = cadeia1.toCharArray();
            char[] array2 = cadeia2.toCharArray();

            Arrays.sort(array1);
            Arrays.sort(array2);

            for (int i = 0; i < array1.length; i++) {
                if (array1[i] != array2[i]) {
                    anagramas = false;
                    break;
                }
            }
            if (anagramas) {
                System.out.println("as cadeias são anagramas");
            } else {
                System.out.println("as cadeias não são anagramas");
            }

        }
        sc.close();

    }
}
