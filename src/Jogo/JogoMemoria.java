package Jogo;

import java.util.Random;
import java.util.Scanner;

public class JogoMemoria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random gerador = new Random(); // biblioteca para gerar numeros aleatorios.

        int poslinha = 0; //variavel para guardar posicao da linha
        int poscoluna = 0; //variavel para guardar posicao da coluna
        int pontuacao = 0;
        char[] letras = new char[] { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H' };
        char[][] matresposta = new char[4][4];
        char[][] matinicial = new char[][] { { '-', '-', '-', '-' }, { '-', '-', '-', '-' }, { '-', '-', '-', '-' },
                { '-', '-', '-', '-' } };

        System.out.println("                  Seja bem-vindo ao: ");
        System.out.println(" __   __   __  __                                       \r\n"
                + "|_ \\ /__\\ / _]/__\\                                      \r\n"
                + " _\\ | \\/ | [/| \\/ |                                     \r\n"
                + "/___|\\__/ \\__/\\__/                                      \r\n"
                + "                 __   __                                \r\n"
                + "                | _\\ /  \\                               \r\n"
                + "                | v | /\\ |                              \r\n"
                + "                |__/|_||_|                              \r\n"
                + "                       __ __ ___ __ __  __  ___ _  __   \r\n"
                + "                      |  V  | __|  V  |/__\\| _ | |/  \\  \r\n"
                + "                      | \\_/ | _|| \\_/ | \\/ | v | | /\\ | \r\n"
                + "                      |_| |_|___|_| |_|\\__/|_|_|_|_||_| ");
        System.out.println();
        System.out.println("----------------------------------------------------------");
        System.out.println();
        System.out.println("    Regras: terá de ser adivinhado 8 pares de letras.");
        System.out.println("   O jogador podera apenas escolher posicoes de 0 a 3.");
        System.out.println("As cartas viradas para baixo serao representadas por (-). ");
        System.out.println();
        System.out.println("-----------------------Boa sorte!-------------------------");
        System.out.println();

        // populando a matriz inicial com "-"

        for (int i = 0; i < matinicial.length; i++) {
            for (int j = 0; j < matinicial.length; j++) {
                System.out.print(" |" + matinicial[i][j] + "|");
            }
            System.out.println();
        }

        // embaralhando cartas

        for (int i = 0; i < letras.length; i++) {
            int cont = 1; // formar par
            while (cont <= 2) { // limite, duas letras de cada
                do {
                    // gerando valor aleatorio entre 0 e 3
                    poslinha = gerador.nextInt(4);
                    poscoluna = gerador.nextInt(4);

                } while (matresposta[poslinha][poscoluna] != 0); // verificacao (diferente de vazio)

                // matresposta[0][1] = A
                matresposta[poslinha][poscoluna] = letras[i];

                cont++;
            }
        }

        System.out.println();

        do {

            System.out.println("Escolha a primeira carta (linha, coluna) de 0 a 3: ");
            System.out.print("Linha: ");
            int x1 = sc.nextInt();
            System.out.print("Coluna: ");
            int y1 = sc.nextInt();

            System.out.println();

            matinicial[x1][y1] = matresposta[x1][y1];

            // for para mostrar a carta escolhida.

            for (int i = 0; i < matinicial.length; i++) {
                for (int j = 0; j < matinicial.length; j++) {
                    System.out.print(" |" + matinicial[i][j] + "|");
                }
                System.out.println();
            }

            System.out.println();

            System.out.println("Escolha a segunda carta (linha, coluna) de 0 a 3: ");
            System.out.print("Linha: ");
            int x2 = sc.nextInt();
            System.out.print("Coluna: ");
            int y2 = sc.nextInt();

            matinicial[x2][y2] = matresposta[x2][y2];

            System.out.println();

            for (int i = 0; i < matinicial.length; i++) {
                for (int j = 0; j < matinicial.length; j++) {
                    System.out.print(" |" + matinicial[i][j] + "|");
                }
                System.out.println();
            }

            if (matresposta[x1][y1] != matresposta[x2][y2]) {
                matinicial[x1][y1] = '-';
                matinicial[x2][y2] = '-';
                System.out.println();
                System.out.println("As cartas nao correspondem!");
                System.out.println("Tente novamente");
                System.out.println("----------------------------");
            } else {
                pontuacao++;
                System.out.println();
                System.out.println("Parabéns!");
                System.out.println("As cartas correspondem! 👍");
                System.out.println("Sua pontuacao:  " + pontuacao);
                System.out.println();
                System.out.println("Oh tricolor\r\n" + "Tricolor\r\n" + "Tricolor\r\n" + "Grêmio!");

            }

            System.out.println();

            // mostrar resultado da comparacao (cartas na mesa)

            for (int i = 0; i < matinicial.length; i++) {
                for (int j = 0; j < matinicial.length; j++) {
                    System.out.print(" |" + matinicial[i][j] + "|");
                }
                System.out.println();
            }
            System.out.println();

        } while (pontuacao != 8);

        System.out.println("Parabens!, voce finalizou o jogo da memoria :) ");

        sc.close();

    }

}
