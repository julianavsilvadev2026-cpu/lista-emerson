package pctExercicio15;

import java.util.Scanner;

public class Ex15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			Scanner receba = new Scanner(System.in);
			double num;
	 
			System.out.println("Informe a temperatura");
			num = receba.nextDouble();
	 
			if (num <= 15) {
				System.out.println("Frio");
			} else if (num >= 15 && num <= 25) {
				System.out.println("Agradavel");
			} else if (num>25) {
				System.out.println("Calor");
			}
		}
	}