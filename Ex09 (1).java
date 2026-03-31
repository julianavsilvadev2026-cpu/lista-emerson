package pctExercicio09;

import java.util.Scanner;

public class Ex09 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int num1;
		int num2;

		System.out.println("Informe os número que você quer:");
		num1 = receba.nextInt();
		num2 = receba.nextInt();
		if (num1 > num2) {
			System.out.println("O número maior é:" +num1);
		} else {
			System.out.println("O número maior é:"+num2);
		}
	}
}