package Repeticao;

import java.util.Scanner;

public class CorridaMaluca {
	
	public static void main(String[] args) {
		
		int carroA = 0;
		int carroB = 0;
		int rodada = 0;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Corrida de carros: Carro A vs. Carro B");
		System.out.println("A cada rodada informe quanto cada carro avançou");
		
		do {
			rodada++;
			System.out.println("--- RODADA " + rodada + " ---");
			System.out.print("Quanto andou o Carro A: ");
			carroA += ler.nextInt();
			System.out.print("Quanto andou o Carro B: ");
			carroB += ler.nextInt();
			System.out.print("Eitaa!! ");
			if (carroA == carroB) {
				System.out.println("Empate acirrado!");
			}else if (carroA > carroB) {
				System.out.println("Carro A esta ganhando!!");
			}else {
				System.out.println("Carro B esta ganhando!!");
			}
			
			if(carroA > 100) {
				carroA = 100;
			}
			if(carroB > 100) {
				carroB = 100;
			}
			
		} while (carroA < 100 && carroB < 100);
		System.out.println("------ LINHA DE CHEGADA! ------");
		System.out.println("Carro A: " + carroA);
		System.out.println("Carro B: " + carroB);
		
		ler.close();
	}

}
