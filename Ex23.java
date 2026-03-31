package pctExercicio23;

import java.util.Scanner;

public class Ex23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);

		int idade;
		System.out.println("Informe a sua idade");
		idade = receba.nextInt();

		if (idade >= 60 || idade <= 10) {
			System.out.println("Pode usar atendimento prioritário");
		} else {
			System.out.println("Não pode usar atendimento prioritário");
		}
	}
}
