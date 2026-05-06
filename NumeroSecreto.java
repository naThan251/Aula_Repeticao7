package Repeticao;

import java.util.Random;
import java.util.Scanner;

public class NumeroSecreto {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		int numUser, numCode, tentativas = 0;
		
		numCode = ale.nextInt(99)+1;
		
		System.out.println("Olá! Estou pensando em um numero de 1 a 100. Será que voce pode adivinhar??");
		System.out.print("Digite seu chute: ");
		numUser = ler.nextInt();
		
		while (numUser != numCode) {
			tentativas++;
			System.out.println("Eitaa :[]!! Tente novamente... Já foram "+ tentativas +" Tentativas!!");
			numUser = ler.nextInt();
		}
		
		System.out.println("Parabéns!! :) ;]");
		
		ler.close();
		
	}

}
