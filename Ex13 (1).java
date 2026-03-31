package pctExercicio13;

import java.util.Scanner;

public class Ex13 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		
		int num;

		System.out.println("Informe sua nota");
		num = receba.nextInt();

		if (num >= 7) {
			System.out.println("Parabéns, aprovado!");
		} else if (num >= 5 && num <= 6) {
			System.out.println("Recuperação.");
		} else if (num >= 4) {
			System.out.println("Reprovado.");
		}
	}
}
