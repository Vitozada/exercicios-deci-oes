package ex1;

import java.util.Scanner;

public class Ex24 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		final double REAL = 1.0, DOLAR = 5.33, EURO = 5.66;
		double valorInformado, valorFinal;
		int opcaoOrigem, opcaoDestino;

		System.out.println("Insira o valor do seu dinheiro a ser convertido!");
		valorInformado = ler.nextDouble();

		System.err.println("Insira o valor a cotação de origem");
		System.out.printf("1: Real\n2: Dollar\n3: Euro\n");

		opcaoOrigem = ler.nextInt();

		System.err.println("Insira o valor a cotação de DESTINO");
		System.out.printf("1: Real\n2: Dollar\n3: Euro\n");

		opcaoDestino = ler.nextInt();

		double taxaOrigem;

		switch (opcaoOrigem) {
		case 2:
			taxaOrigem = DOLAR;
			break;
		case 3:
			taxaOrigem = EURO;
			break;
		case 1:
			taxaOrigem = REAL;
			break;
		default:
			System.out.println("opção de origem invalida!");
			return;
		}

		double taxaDestino;
		switch (opcaoDestino) {
		case 2:
			taxaDestino = DOLAR;
			break;
		case 3:
			taxaDestino = EURO;
			break;
		case 1:
			taxaDestino = REAL;
			break;

		default:
			System.out.println("opcao de destino invalida!!");
			return;
		}

		double valorEmReal = valorInformado * taxaOrigem;
		valorFinal = valorEmReal / taxaDestino;

		String nomeOrigem;
		switch (opcaoOrigem) {
		case 1:
			nomeOrigem = "BRL";
			break;
		case 2:
			nomeOrigem = "DOL";
			break;
		default:
			nomeOrigem = "EUR";
			break;
		}

		String nomeDestino;
		switch (opcaoDestino) {
		case 1:
			nomeDestino = "BRL";
			break;
		case 2:
			nomeDestino = "DOL";
			break;
		default:
			nomeDestino = "EUR";
			break;
		}

		System.out.printf("%.2f %s equivalem a %.2f %s%n", valorInformado, nomeOrigem, valorFinal, nomeDestino);

	}
}