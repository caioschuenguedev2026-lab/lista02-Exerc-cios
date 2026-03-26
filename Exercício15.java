package prjExercícios;

import java.util.Scanner;

public class Exercício15 {

	  public static void main(String[] args) {
	        Scanner Scanner = new Scanner(System.in);

	        System.out.print("Digite a temperatura: ");
	        double temperatura = Scanner.nextDouble();

	        if (temperatura < 15) {
	            System.out.println("Frio");
	        } else if (temperatura <= 25) {
	            System.out.println("Agradável");
	        } else {
	            System.out.println("Quente");
	        }

	    }
	}