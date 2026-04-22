package Repeticao;

import java.util.Scanner;

public class CacaImpar {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		int limite = 1;
		
		System.out.println("Vamos caçar numeros impares!");
		System.out.print("Até qual voce quer caçar?");
		limite = ler.nextInt();
		
		ler.close();
			
		for (int i = 0; i < limite; i++) {
			System.out.println( i % 2 == 1 ? i + " é Impar" : i + " é Par");
		}
	}

}
