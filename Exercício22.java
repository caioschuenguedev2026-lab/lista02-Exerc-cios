package prjExercícios;

import java.util.Scanner;

public class Exercício22 {

	public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        double nota = Scanner.nextDouble();

        System.out.print("Digite a frequência do aluno (em %): ");
        double frequencia = Scanner.nextDouble();

        if (nota >= 6 && frequencia >= 75) {
            System.out.println("Aluno aprovado!");
        } else {
            System.out.println("Aluno reprovado");
        }

        Scanner.close();
    }
}
