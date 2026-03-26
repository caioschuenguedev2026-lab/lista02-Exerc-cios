package prjExercícios;

import java.util.Scanner;

public class Exercício19 {
	
	 public static void main(String[] args) {
	        Scanner Scanner = new Scanner(System.in);

	        System.out.print("Digite a nota do aluno: ");
	        double nota = Scanner.nextDouble();

	        if (nota >= 7) {
	            System.out.println("Aluno aprovado");

	            if (nota > 9) {
	                System.out.println("Excelente!");
	            }
	        } else {
	            System.out.println("Aluno reprovado");
	        }

	     
	    }
	}