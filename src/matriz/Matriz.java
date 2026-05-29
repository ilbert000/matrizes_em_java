package matriz;

import java.util.Scanner;

public class Matriz {

    // Correção: Alterado de [3][3] para [2][2]
    public static int[][] matriz_2x2 = new int[2][2];
    public static int[][] matriz_2_2x2 = new int[2][2];

    public static void matriz() {
        Scanner numero = new Scanner(System.in);

        // Correção: Loops limitados a 2
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 2; b++) {
                System.out.print("Digite o numero da posicao [" + a + "][" + b + "]: ");
                matriz_2x2[a][b] = numero.nextInt();
            }
            System.out.println();
        }

        System.out.println("Matriz 1 (2x2):");
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 2; b++) {
                System.out.print("[" + matriz_2x2[a][b] + "]");
            }
            System.out.println();
        }
    }

    public static void matriz_2() {
        Scanner numero_2 = new Scanner(System.in);

        // Correção: Loops limitados a 2
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 2; b++) {
                System.out.print("Digite o numero da posicao [" + a + "][" + b + "]: ");
                matriz_2_2x2[a][b] = numero_2.nextInt();
            }
            System.out.println();
        }

        System.out.println("Matriz 2 (2x2):");
        for (int a = 0; a < 2; a++) {
            for (int b = 0; b < 2; b++) {
                System.out.print("[" + matriz_2_2x2[a][b] + "]");
            }
            System.out.println();
        }
    }
}