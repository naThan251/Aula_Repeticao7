package Repeticao;

import java.util.Scanner;

public class While1 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		int num = 0;
		
		System.out.print("Digite um numero: ");
		num = ler.nextInt();
		
		while(num % 2 != 0)
		{
			System.out.print("O numero digitado não é par :(. Digite novamente:");
			num = ler.nextInt();
		}
		
		System.out.println("O numero digitado é par!! :)");
		
		ler.close();
	}
}
