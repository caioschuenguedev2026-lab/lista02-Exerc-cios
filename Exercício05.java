package prjExercícios;

import java.util.Scanner;

public class Exercício05 {

public static void main(String[] args) {
    Scanner Scanner = new Scanner(System.in);

    System.out.print("Digite a sua temperatura ");
    int numero = Scanner.nextInt();

    if (numero > 30) {
        System.out.println("sua temperatura é maior que 30");
    } else {
        System.out.println(" sua temperatura é menor que 30");
    }

    Scanner.close(); 
}
}