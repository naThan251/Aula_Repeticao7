package Repeticao;

import java.util.Scanner;

public class CofreSecreto {
	public static void main(String[] args) {
		
		int senha = 1234;
		int userDig = 0;
		int tentativas = 0;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Cofre secreto da agência, digite a senha para acessar.");
		do {
			tentativas++;
			System.out.print("Digite a senha: ");
			userDig = ler.nextInt();
			if (userDig != senha) {
				System.out.println("Senha incorreta :( Tente Novamente");	
			}
			
		} while (senha != userDig);
		
		System.out.println("Acesso Liberado!");
		System.out.println("Após " +tentativas+ " Tentativas");
		
		ler.close();
	}

}
