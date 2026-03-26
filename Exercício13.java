package prjExercícios;

import java.util.Scanner;

public class Exercício13 {

	public static void main(String[] args) {
		
		Scanner Scanner = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        double nota = Scanner.nextDouble();

        if (nota >= 7) {
            System.out.println("Aprovado");
        } else if (nota >= 5) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }

       
    }
}
