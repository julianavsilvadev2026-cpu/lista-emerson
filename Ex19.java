package pctExercicio19;

import java.util.Scanner;

public class Ex19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner(System.in);
		int num;
 
		System.out.println("Informe sua nota");
		num = receba.nextInt();
 
		if (num >= 7) {
			System.out.println("Aprovado");
		} else if (num >= 5 && num <= 6) {
			System.out.println("Recuperação");
		} else if (num<=5) {
			System.out.println("Reprovado");
		}else if (num >9) {
		System.out.println("Exelente");
		}
}

}
