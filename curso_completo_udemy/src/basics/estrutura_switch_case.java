package basics;

import java.util.Scanner;

public class estrutura_switch_case {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int x = sc.nextInt();
		String dia;

		// if (x == 1) {
		// dia = "domingo";
		// } else if (x == 2) {
		// dia = "segunda";
		// } else if (x == 3) {
		// dia = "ter�a";
		// } else if (x == 4) {
		// dia = "quarta";
		// } else if (x == 5) {
		// dia = "quinta";
		// } else if (x == 6) {
		// dia = "sexta";
		// } else if (x == 7) {
		// dia = "sabado";
		// } else {
		// dia = "Dia escolhido inv�lido";
		// }

		switch (x) {
		case 1:
			dia = "domingo";
			break;
		case 2:
			dia = "segunda";
			break;
		case 3:
			dia = "ter�a";
			break;
		case 4:
			dia = "quarta";
			break;
		case 5:
			dia = "quinta";
			break;
		case 6:
			dia = "sexta";
			break;
		case 7:
			dia = "domingo";
			break;
		default:
			dia = "Dia escolhido inv�lido";
			break;
		}

		System.out.println("Dia da semana: " + dia);

		sc.close();
	}

}
