package Repeticao;

import java.util.Scanner;

public class SobrevivenciaGuerreiro {
	
	public static void main(String[] args) {
		
		int vida = 100;
		int danoRecebido;
		int rodada = 0;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Vamos batalhar, voce começa com 100 de vida!");
		
		do {
			System.out.println("A cada rodada voce deve informar o dano recebido pelos inimigos. Quantas rodadas será que voce vai durar?");
			
			rodada++;
			System.out.println("--- Rodada " + rodada + " ---");
			System.out.println("Sua vida atual é: " + vida);
			System.out.println("Quanto de dano voce tomou: ");
			danoRecebido = ler.nextInt();
			vida -= danoRecebido;
			if(vida <= 0)
			{
				vida = 0;
			}
		} while (vida > 0);
		System.out.println("GAME OVER");
		System.out.println("Vida final:" + vida);
		
		ler.close();
	}

}
