package prjExercícios;

import java.util.Scanner;

public class Exercício23 {

	public static void main(String[] args) {
		Scanner Scanner = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = Scanner.nextInt();

        if (idade >= 60 || idade < 10) {
            System.out.println("A pessoa pode usar o atendimento prioritário");
        } else {
            System.out.println("A pessoa não pode usar o atendimento prioritário");
        }

        Scanner.close();
    }
}