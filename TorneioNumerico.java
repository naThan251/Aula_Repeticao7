package Repeticao;

import java.util.Scanner;

public class TorneioNumerico {
	
	public static void main(String[] args) {
		
		int[] nums = new int[10];
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite 10 numeros - 1 por vez - e eu direi quais são pares e quais são impares");
		
		for (int i = 0; i < nums.length; i++) {
			System.out.print("digite numero: ");
			nums[i] = ler.nextInt();
		}
		
		System.out.println("Digitação completa... Agora a classificação - Envie qualquer coisa para prosseguir");
		ler.next();
		
		for (int i = 0; i < nums.length; i++) {
			if(nums[i] % 2 == 0)
			{
				System.out.println(nums[i] + " é Par");
			}else
			{
				System.out.println(nums[i] + " é Impar");
			}
		}
		
		ler.close();
	}

}
