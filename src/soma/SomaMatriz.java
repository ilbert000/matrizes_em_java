package soma;

import matriz.Matriz;
import matriz.Matriz3x3;

public class SomaMatriz {

    public static void somaMatriz_3x3() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int soma = Matriz3x3.matriz[i][j] + Matriz3x3.matriz_2[i][j];
                System.out.print("[" + soma + "]");
            }
            System.out.println();
        }
    }

    public static void multiplicacaoMatriz_3x3() {
        int[][] matrizResultado = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrizResultado[i][j] = 0;
                for (int k = 0; k < 3; k++) {
                    matrizResultado[i][j] += Matriz3x3.matriz[i][k] * Matriz3x3.matriz_2[k][j];
                }
            }
        }

        System.out.println();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + matrizResultado[i][j] + "]");
            }
            System.out.println();
        }
    }

    public static void somaMatriz_2x2() {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                int soma = Matriz.matriz_2x2[i][j] + Matriz.matriz_2_2x2[i][j];
                System.out.print("[" + soma + "]");
            }
            System.out.println();
        }
    }

    public static void multiplicacaoMatriz_2x2() {
        int[][] matrizResultado = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                matrizResultado[i][j] = 0;
                for (int k = 0; k < 2; k++) {
                    matrizResultado[i][j] += Matriz.matriz_2x2[i][k] * Matriz.matriz_2_2x2[k][j];
                }
            }
        }

        System.out.println();
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("[" + matrizResultado[i][j] + "]");
            }
            System.out.println();
        }
    }
}