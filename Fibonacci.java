package Repeticao;

public class Fibonacci {
	
	public static void main(String[] args) {
		
		int a = 0, b = 1, temp, resultado = 0;
		System.out.println("Vamos somar os 10 primeiros numeros da sequencia do Fibonacci!");
		
		for (int i = 0; i < 10; i++) {
			resultado += b;
			
			temp = b;
			b += a;
			a = temp;
			
			System.out.println(a +" ,"+ b +" ,"+ temp +" ,"+ resultado);
		}
		
		System.out.println("O resultado da soma dos 10 primeiro numeros é " + resultado);
	}

}
