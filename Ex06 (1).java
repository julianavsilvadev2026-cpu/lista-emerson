package pctExercicio06;

import java.util.Scanner;

public class Ex06 {

	public static void main(String[] args) {

		Scanner receba = new Scanner(System.in);

		int num;
		System.out.println("informe o número que você quiser");
		num = receba.nextInt();

		if (num % 2 == 0) {
			System.out.println("★Par");
		} else {
			System.out.println("★Ímpar");

		}

	}
}
