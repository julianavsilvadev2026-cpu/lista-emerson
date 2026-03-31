package pctExercicio10;

import java.util.Scanner;

public class Ex10 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int num;

		System.out.println("Informe sua nota");
		num = receba.nextInt();

		if (num >= 7) {
			System.out.println("Parabéns, você passou de ano! :)");
		} else {
			System.out.println("Infelizmente você não passou de ano :(");

		}
	}
}
