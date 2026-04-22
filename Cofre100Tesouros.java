package Repeticao;

public class Cofre100Tesouros {
	
	public static void main(String[] args) {
		
		int resultado = 0;
		
		System.out.println("Um cofre pode ser aberto com a soma de seus 100 primeiros numeros...");
		System.out.println("Vou te ajudar... E soma-los para voce.");
		
		for (int i = 0; i <= 100; i++) {
			resultado += i;
			System.out.println(resultado);
		}
		
		System.out.println("O resultado final é " + resultado);
	}

}
