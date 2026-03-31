package pctExercicio24;

import java.util.Scanner;

public class Ex24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		int num;
		int idade;
		System.out.println("Informe a sua idade");
		num = receba.nextInt();

		if (num == 20 || num == 10) {
			System.out.println("Pode usar atendimento prioritário");
		} else {
			System.out.println("Não pode usar atendimento prioritário");
		}
	}
}
