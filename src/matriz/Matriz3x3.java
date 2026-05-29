package matriz;

import java.util.Scanner;

public class Matriz3x3 {

    public static int[][] matriz = new int[3][3];
    public static int[][] matriz_2 = new int[3][3];

    public static void matriz3x3() {
        Scanner numero = new Scanner(System.in);

        for(int a = 0; a < 3; a++){
            for(int b = 0; b < 3; b++) {
                System.out.print("Digite o numero da posicao [" + a + "][" + b + "]: ");
                matriz[a][b] = numero.nextInt();
            }
            System.out.println();
        }

        System.out.println("Matriz 1 (3x3):");
        for(int a = 0; a < 3; a++){
            for(int b = 0; b < 3; b++){
                System.out.print("[" + matriz[a][b] + "]");
            }
            System.out.println();
        }
    }

    public static void matriz3x3_2(){
        Scanner numero_2 = new Scanner(System.in);

        for(int a = 0; a < 3; a++){
            for(int b = 0; b < 3; b++) {
                System.out.print("Digite o numero da posicao [" + a + "][" + b + "]: ");
                matriz_2[a][b] = numero_2.nextInt();
            }
            System.out.println();
        }

        System.out.println("Matriz 2 (3x3):");
        for(int a = 0; a < 3; a++){
            for(int b = 0; b < 3; b++){
                System.out.print("[" + matriz_2[a][b] + "]");
            }
            System.out.println();
        }
    }
}