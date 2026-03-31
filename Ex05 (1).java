package pctExercicio05;

import java.util.Scanner;

public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		double temperatura;
		
		System.out.println("Quantos graus está fazendo na sua cidade?");
		temperatura = receba.nextDouble();
		
		if (temperatura >=30) {
		System.out.println("A temperatura da sua cidade está acima de 30°C");
		
		} else {
		System.out.println("Atemperatura da sua cidade está abaixo de 30°C");
		}
	}
	
}
