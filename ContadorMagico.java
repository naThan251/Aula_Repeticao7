package Repeticao;

public class ContadorMagico {
	
	public static void main(String[] args) {

		System.out.println("Contador mágico, contarei de 1 a 10 e 10 a 1. Consegue me acompanhar");
		System.out.println();
		
		for (int i = 1; i <= 10; i++) {
			System.out.print(i + "; ");
		}
		System.out.println("e");
		for (int i = 10; i >= 1; i--) {
			System.out.print(i + "; ");
		}
	}

}
