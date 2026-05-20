package Repeticao;

import java.util.Scanner;

public class CaixaEletronico {
	
	public static void main(String[] args) {
		
		int escolha = 0;
		double saldo = 1000;
		Boolean sair = false;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Sistema do banco");
		
		do {
			System.out.println("1 - Consultar saldo");
			System.out.println("2 - Depositar dinheiro");
			System.out.println("3 - Sacar dinheiro");
			System.out.println("4 - Encerrar sistema");
			System.out.print("Qual ação deseja realizar: ");
			escolha = ler.nextInt();
			
			switch (escolha) {
			case 1:
				System.out.println("O saldo disponível é de: " + saldo);
				break;
			case 2:
				double depositar = 0;
				System.out.print("Quando voce deseja depositar: ");
				depositar = ler.nextDouble();
				saldo += depositar;
				System.out.println("Valor depositado com sucesso!");
				break;				
			case 3:
				double saque = 0;
				System.out.print("Quanto voce deseja sacar: ");
				saque = ler.nextDouble();
				if (saque < saldo) {
					saldo -= saque;
					System.out.println("Saque realizado com sucesso!");
				}else {
					System.out.println("Valor indisponível");
				}
				break;	
			case 4:
				sair = true;
				break;
			default:
				break;
			}
			
		} while (!sair);
		System.out.println("Sistema encerrado");
		
		ler.close();
	}

}
