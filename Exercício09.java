package prjExercícios;

import java.util.Scanner;

public class Exercício09 {

	public static void main(String[] args) {
		 Scanner Scanner = new Scanner(System.in);

	        System.out.print("Digite o primeiro número: ");
	        int numero1 = Scanner.nextInt();

	        System.out.print("Digite o segundo número: ");
	        int numero2 = Scanner.nextInt();

	        if (numero1 > numero2) {
	            System.out.println("O primeiro número é maior");
	        } else if (numero2 > numero1) {
	            System.out.println("O segundo número é maior");
	        } else {
	            System.out.println("Os dois números são iguais");
	        }

	        
	    }
	}	