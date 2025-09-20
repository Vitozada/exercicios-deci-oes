package ex1;

import java.util.Scanner;

public class Ex22 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int opcaoSelecionada;
		double num1, num2, resultado;
		
		System.out.println("Insira o primeiro numero!");
		num1 = ler.nextDouble();
		System.out.println("Insira o segundo numero!");
		num2 = ler.nextDouble();
		
		System.err.println("AGORA INSIRA A OPERAÇÃO MATEMATICA QUE QUER FAZER:");
		System.out.printf("1: Soma\n2: Subtração\n3: Multiplicação\n4: Divisão\n");
		opcaoSelecionada = ler.nextInt();
		
		switch (opcaoSelecionada) {
		case 1:
			resultado = num1 + num2;
			System.out.println("O resultado é: " + resultado);
			break;
		case 2:
			resultado = num1 - num2;
			System.out.println("O resultado é: " + resultado);
			break;
		case 3:
			resultado = num1 * num2;
			System.out.println("O resultado é: " + resultado);
			break;
		case 4: 
			resultado = num1 / num2;
			System.out.println("O resultado é: " + resultado);
			break;
		default:
			System.err.println("OPÇÃO SELECIONADA INVALIDA!");
			break;
		}
	}
}
