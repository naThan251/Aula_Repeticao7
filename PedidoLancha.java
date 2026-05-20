package Repeticao;

import java.util.Scanner;

public class PedidoLancha {

	public static void main(String[] args) {

		int valorFinal = 0;
		int escolha = 0;
		int quantItens = 0;
		Boolean sair = false;
		Scanner ler = new Scanner(System.in);

		System.out.println("Lanchonete, faça seu pedido aqui");

		do {
			System.out.println("Veja os alimentos disponíveis: ");
			System.out.println("1 - Hambúrguer -> R$20");
			System.out.println("2 - Refrigerante -> R$8");
			System.out.println("3 - Batata Frita -> R$15");
			System.out.println("4 - Finalizar pedido");
			System.out.print("Que ação deseja executar: ");
			escolha = ler.nextInt();

			switch (escolha) {
			case 1: {
				int quantia = 0;
				System.out.print("Hambúrguer. Quantos deseja adicionar:");
				quantia = ler.nextInt();
				quantItens += quantia;
				escolha += quantia;
				valorFinal += quantia * 20;
				System.out.println("Adicionado: " + quantia*20);
				break;
			}
			case 2: {
				int quantia = 0;
				System.out.print("Refrigerante. Quantos deseja adicionar:");
				quantia = ler.nextInt();
				quantItens += quantia;
				escolha += quantia;
				valorFinal += quantia * 8;
				System.out.println("Adicionado: " + quantia*8);
				break;
			}
			case 3: {
				int quantia = 0;
				System.out.print("Batata Frita. Quantos deseja adicionar:");
				quantia = ler.nextInt();
				quantItens += quantia;
				escolha += quantia;
				valorFinal += quantia * 15;
				System.out.println("Adicionado: " + quantia*15);
				break;
			}
			case 4: {
				System.out.println("Finalizando a compra....");
				System.out.println("Quantia de itens comprados: " + quantItens);
				System.out.println("Somatória: " + valorFinal);
				 if(valorFinal > 100) {
					 System.out.println("Desconto de 10% aplicado: " + (valorFinal*0.1));
					 valorFinal -= valorFinal*0.1;				
				 }
				System.out.println("Valor a ser pago: " + valorFinal);
				sair = true;
				break;
			}
			default:
				break;
			}

		} while (!sair);
		
		ler.close();

	}

}
