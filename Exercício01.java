package prjExercícios;

import java.util.Scanner;

public class Exercício01 {

public static void main(String[] args) {
    Scanner Scanner = new Scanner(System.in);

    System.out.print("Digite um número: ");
    int numero = Scanner.nextInt();

    if (numero > 20) {
        System.out.println("O número é maior que 20");
    } else {
        System.out.println("O número é menor que 20");
    }

    Scanner.close();
}
}