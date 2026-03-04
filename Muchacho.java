package IF;

import java.util.Scanner;

public class Muchacho {

	public static void main(String[] args) {
		
		double N1, N2, N3, N4, media;
		
		Scanner Polo = new Scanner(System.in);
		
		System.out.println("Informe o valor da primeira nota:");
		N1 = Polo.nextDouble();
		
		System.out.println("Informe o valor da segunda nota:");
		N2 = Polo.nextDouble();
		
		System.out.println("Informe o valor da terceira nota:");
		N3 = Polo.nextDouble();
		
		System.out.println("Informe o valor da quarta nota:");
		N4 = Polo.nextDouble();
		Polo.close();
		
		media = (N1+N2+N3+N4)/4;
		
		
		if ((N1+N2+N3+N4)/4 >= 6) {
			System.out.println("A média é:" +media +" Aprovado"); }
		else {System.out.println("A média é:" +media +" Reprovado"); }
		}
		
		
	}

