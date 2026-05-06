package Repeticao;
import java.util.Scanner;

public class GabaritoProva {
	
	public static void main(String[] args) {
		
		char[] gabaritoProva = {'A', 'B', 'C', 'D','E', 'E', 'D', 'C', 'B', 'A'};
		char[] gabaritoAluno = new char[10];
		int qAlunos = 0;
		double notasGerais = 0;
		
		int notaAluno = 0;
		boolean temAluno = true;
		
		Scanner ler = new Scanner(System.in);
		
		while(temAluno == true)
		{
			notaAluno = 0;
			System.out.println("Vamos checar os seus resultados da prova,");
			System.out.println("Digite seu gabarito a seguir - Uma questão por vez");
			
			for (int i = 0; i < gabaritoAluno.length; i++) {
				System.out.print("Digite a alternativa: ");
				gabaritoAluno[i] = ler.next().charAt(0);
			}
			
			for (int i = 0; i < gabaritoAluno.length; i++) {
				if(Character.toUpperCase(gabaritoAluno[i]) == gabaritoProva[i]) {
					notaAluno++;
				}
			}
			System.out.println("Ficou com:" + notaAluno);
			qAlunos++;
			notasGerais += notaAluno;
			
			System.out.println("Tem mais alunos para checar nota? (true/false)");
			temAluno = ler.nextBoolean();
		}
		
		System.out.println("Media geral: " + (notasGerais / qAlunos));
		ler.close();
	}

}