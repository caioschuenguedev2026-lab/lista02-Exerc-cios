package prjExercícios;

import java.util.Scanner;

public class Exercício21 {

	 public static void main(String[] args) {
	        Scanner Scanner = new Scanner(System.in);

	        System.out.print("Digite a idade: ");
	        int idade = Scanner.nextInt();

	        if (idade >= 18 && idade < 70) {
	            System.out.println("A pessoa pode tirar a carteira de motorista");
	        } else {
	            System.out.println("A pessoa não pode tirar a carteira de motorista");
	        }

	    
	    }
	}