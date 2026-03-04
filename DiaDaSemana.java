package IF;

import java.util.Scanner;

public class DiaDaSemana {
	
	public static void main(String[] args) {
		
		int Dia;
		
		Scanner Raul = new Scanner(System.in);
		
		System.out.println("Informe o número:");
		Dia = Raul.nextInt();
		Raul.close();
		
		if (Dia == 1) { System.out.println("Domingo");
		
		}  else if (Dia == 2) { System.out.println("Segunda"); }
		else if (Dia == 3) { System.out.println("Terça"); }
		else if (Dia == 4) { System.out.println("Quarta"); }
		else if (Dia == 5) { System.out.println("Quinta"); }
		else if (Dia == 6) { System.out.println("Sexta"); }
		else if (Dia == 7) { System.out.println("Sábado"); }
		
		else { System.out.println("Dia inválido"); }
	}

}
