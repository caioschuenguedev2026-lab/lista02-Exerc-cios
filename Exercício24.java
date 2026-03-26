package prjExercícios;

import java.util.Scanner;

public class Exercício24 {

	public static void main(String[] args) {
		 Scanner Scanner = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int numero = Scanner.nextInt();

	        if (numero == 10 || numero == 20) {
	            System.out.println("O número é especial.");
	        } else {
	            System.out.println("O número não é especial.");
	        }

	        Scanner.close();
	    }
	}