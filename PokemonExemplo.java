package Repeticao;

import java.util.Scanner;

public class PokemonExemplo {
	
	public static void main(String[] args) {
		
		int escolha;
		Scanner ler = new Scanner(System.in);
		
		do {
			System.out.println("--- Escolha seu Pokemon ---");
			System.out.println("1 - Charmander");
			System.out.println("1 - Bulbassauro");
			System.out.println("1 - Squirtle");
			System.out.print("Digite sua escolha: ");
			escolha = ler.nextInt();
			
			switch (escolha) {
			case 1:
				System.out.println("Um pokemnon de fogo! Ótima escolha");
				break;
			case 2:
				System.out.println("Um pokemnon de Planta! Muito resisitente!!");
				break;
			case 3:
				System.out.println("Um pokemnon de água! Ótimo pr quem é quente");
				break;
			default:
				System.out.println("Escolha inválida");
				break;
			}

		} while (escolha <1 || escolha >3);
		ler.close();
		System.out.println("Saindo do laboratório com seu novo pokemon!");
	}

}
