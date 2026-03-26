package prjExercícios;

import java.util.Scanner;

public class Exercício25 {

	public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = Scanner.nextInt();

        if (!(numero == 0)) { 
            System.out.println("Número diferente de zero");
        } else {
            System.out.println("Número igual a zero");
        }

       
    }
}