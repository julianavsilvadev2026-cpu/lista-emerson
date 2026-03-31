package pctExercicio02;

import java.util.Scanner;

public class Ex02 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);

		int num;
		System.out.println("informe o número que você quiser");
		num = receba.nextInt();

		if (num == 0) {
			System.out.println("Seu número é igual a 0!");
		} else {
			System.out.println("Seu número não é igual a 0...");
		}

	}
}

