package basics;

import java.util.Scanner;

public class entrada_de_dados_1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String x;
		x = sc.next();  // deixa disponivel para vc escrever no console
		
		System.out.println("Voc� digitou: " + x);	// so vai imprimir ap�s escrito no console
		
		int y;
		y = sc.nextInt();
		
		System.out.println("Voc� digitou o n�mero " + y);
		
		double z;
		z = sc.nextDouble();
		
		System.out.println("Voc� digitou o n�mero " + z);
			
		char w;
		w = sc.next().charAt(0);
		
		System.out.println("Voc� digitou " + w);
		
		String a;
		int b;
		double c;
		a = sc.next();
		b = sc.nextInt();
		c = sc.nextDouble();
		
		System.out.println("Dados digitados:");		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
		sc.close();		// precisa declarar no final
	}

}
