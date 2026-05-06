package Repeticao;

import java.util.Random;
import java.util.Scanner;

public class CavernaDragao {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		
		int numUser, numCode, caminhos = 0;
		
		System.out.println("Vamos explorar uma caverna, a cada rodada voce escolhe uma direção. Não chegue no dragão");
		System.out.println("Digite 1 - Esquerda, 2 - Seguir em frente, 3 - Direita");
		
		numCode = ale.nextInt(2)+1;
		System.out.println("Digite um numero de 1 a 3");
		numUser = ler.nextInt();

		
		while (numUser != numCode) {
			caminhos++;
			System.out.println("Caminho " + caminhos);
			System.out.println("Ufaa! :[]. Não encontrou o dragão");
			System.out.println("Agora seguindo em frente... Y.Y");
			
			numCode = ale.nextInt(2)+1;
			System.out.println("Digite um numero de 1 a 3");
			numUser = ler.nextInt();
		}
		
		System.out.println("Achou o dragão... Que pena :(");
		
		ler.close();
	}


}
