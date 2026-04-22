package Repeticao;

import java.util.Scanner;

public class Tabuada {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		int n, resultado;
		
		System.out.print("Me diga um numero, e eu direi sua tabuada: ");
		n = ler.nextInt();
		System.out.println();
		
		ler.close();
		
		System.out.println("TÁBUADA DO " + n);
		for (int i = 1; i <= 10; i++) {
			resultado = n * i;
			System.out.println(n + " x " + i + " = " + resultado);
		}
	}

}
