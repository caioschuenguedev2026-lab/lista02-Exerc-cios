package prjExercícios;

import java.util.Scanner;

public class Exercício03 {

public static void main(String[] args) {
    Scanner Scanner = new Scanner(System.in);

    System.out.print("Digite um número: ");
    int numero = Scanner.nextInt();

    if (numero < 100) {
        System.out.println("O número é menor que 100");
    } else {
        System.out.println("O número não é menor que 100");
    }

    
}
}