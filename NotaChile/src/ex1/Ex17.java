package ex1;

import java.util.Scanner;

// Informe se dois números têm a mesma paridade (ambos pares ou ambos ímpares).
public class Ex17 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero1, numero2;
		System.out.println("Insira dois numeros");
		numero1 = ler.nextInt();
		numero2 = ler.nextInt();

		if (numero1 % 2 == 0 && numero2 % 2 == 0) {
			System.out.println("Ambos são numeros pares!");
		}else if (numero1 % 2 == 1 && numero2 % 2 == 1) {
			System.out.println("Ambos são numeros impares!");
		}else {
			System.out.println("os numeros não possuem a mesma paridade");
		}
	}
}
