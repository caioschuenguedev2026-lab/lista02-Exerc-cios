package prjExercícios;

import java.util.Scanner;

public class Exercício06 {

	public static void main(String[] args) {
	
	    Scanner Scanner = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = Scanner .nextInt();

        if (numero % 2 == 0) {
            System.out.println("O número é par");
        } else {
            System.out.println("O número é impar");
        }

        
    }
}