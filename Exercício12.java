package prjExercícios;

import java.util.Scanner;

public class Exercício12 {

	public static void main(String[] args) {
		 Scanner Scanner = new Scanner(System.in);

	        System.out.print("Digite a idade: ");
	        int idade = Scanner.nextInt();

	        if (idade == 4 && idade <=13) {
	            System.out.println("Criança");
	        }else if (idade <=3) {
	        	System.out.println("Bebê");
	        } else if (idade >= 13 && idade <= 17) {
	            System.out.println("Adolescente");
	        } else {
	            System.out.println("Adulto");
	        }

	       
	    }
}