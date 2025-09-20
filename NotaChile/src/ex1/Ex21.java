package ex1;

import java.util.Scanner;

public class Ex21 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int escolhaDoUsuario;
		System.out.printf(
				"**CAFE DA MANHÃ**\nEscolha uma opcão!\n1:Pão com manteiga\n2:Café com leite\n3:Suco de Laranja\n4:Omelete\n");
		escolhaDoUsuario = ler.nextInt();
		 switch (escolhaDoUsuario) {
		case 1:
			System.err.println("Voce escolheu Pão com manteiga!");
			break;
		case 2:
			System.err.println("Voce escolheu Café com leite!");
			break;
		case 3:
			System.err.println("Voce escolheu Suco de laranja");
			break;
		case 4:
			System.err.println("Voce escolheu Omelete!");
			break;
		default:
			System.err.println("OPÇÂO INVALIDA, INSIRA UMA OPÇÃO VALIDA!");
			break;
		}
	}
}
