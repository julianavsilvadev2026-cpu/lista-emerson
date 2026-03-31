package pctExercicio07;

import java.util.Scanner;

public class Ex07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int idade;
	    Scanner receba = new Scanner(System.in);

	    System.out.println("⤷ ゛Informe sua idadeˎˊ˗");
	    idade = receba.nextInt();
	    if(idade >= 18) {
	    	System.out.println("Você é maior de idade!! (˶ˆᗜˆ˵)");
	    }else {
	    	System.out.println("Você ainda é menor de idade.(｡ᵕ ◞ _◟)");
	}

}
}
