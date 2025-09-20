package ex1;

import java.util.Scanner;

public class Ex15 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double numero1, numero2, resultado = 0;
		int opcao;
		System.out.println("Insira dois numeros para fazermos operações matematicas!");
		
		numero1 = ler.nextDouble();
		numero2 = ler.nextDouble();

		System.out.printf("insira uma opção de operação matematica!\n1: Soma\n2: Subtração\n3: Multiplicação\n4: Divisão\n");
		opcao = ler.nextInt();
		
		if (opcao < 0 || opcao > 4) {
			System.err.println("Opção de operação matematica incorreta!");
			return;
		}else {
			
			if (opcao == 1) {
				resultado = numero1 + numero2;
			}else if (opcao == 2) {
				resultado = numero1 - numero2;
			}else if (opcao == 3) {
				resultado = numero1 * numero2;
			}else if (opcao == 4) {
				resultado = numero1 / numero2;
			}
			
			System.out.println("o resultado é: " + resultado);
			
		}
	}
}
