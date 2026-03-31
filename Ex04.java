package pctExercicio04;

import java.util.Scanner;

public class Ex04 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int idade;
		System.out.println("✶⋆.˚Digite sua idade:");
		idade = receba.nextInt();
		if (idade < 0 || idade >= 60) {
			System.out.println("Você tem mais de 60 anos!! 𐔌՞. .՞𐦯");
		} else {
			System.out.println("Você tem menos de 60 anos... ૮◞ ‸ ◟ ა");

		}

		
		

	}

}
