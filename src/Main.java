import java.util.Scanner;
import soma.SomaMatriz;
import matriz.Matriz;
import matriz.Matriz3x3;
import front.Front;

public class Main {
    public static void main(String[] args) {

        Scanner op = new Scanner(System.in);

        Front.front();

        switch(op.nextInt()){
            case 1:
                Matriz3x3.matriz3x3();
                Front.front_2();

                int subOp3x3 = op.nextInt(); // Correção: Captura a opção uma única vez
                if(subOp3x3 == 1){
                    Matriz3x3.matriz3x3_2();
                    System.out.println("\n\nO resultado da soma das matrizes é: ");
                    SomaMatriz.somaMatriz_3x3();

                } else if(subOp3x3 == 2){
                    Matriz3x3.matriz3x3_2();
                    System.out.println("\n\nO resultado da multiplicação das matrizes é: ");
                    SomaMatriz.multiplicacaoMatriz_3x3();

                } else if(subOp3x3 == 3){
                    System.out.println("Voltando...");
                }
                break;

            case 2:
                Matriz.matriz();
                Front.front_2();

                int subOp2x2 = op.nextInt();
                if(subOp2x2 == 1){
                    Matriz.matriz_2();
                    System.out.println("\n\nO resultado da soma das matrizes é: ");
                    SomaMatriz.somaMatriz_2x2();

                } else if(subOp2x2 == 2){
                    Matriz.matriz_2();
                    System.out.println("\n\nO resultado da multiplicação das matrizes é: ");
                    SomaMatriz.multiplicacaoMatriz_2x2();

                } else if(subOp2x2 == 3){
                    System.out.println("Voltando...");
                }
                break;

            case 3:
                System.out.println("Saindo...");
                break;

            default:
                System.out.println("Opção inválida, tente outra.\n\n");
                break;
        }
        op.close();
    }
}