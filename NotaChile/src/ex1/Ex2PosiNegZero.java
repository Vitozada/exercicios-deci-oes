package ex1;

import java.util.Scanner;

public class Ex2PosiNegZero {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero;
		//pegando informações 
		System.out.println("informe o numero pra gente verificar!");
		numero = ler.nextInt();
		//processamento
		if (numero > 0) {
			System.out.println("O numero é positivo");
		}else if(numero < 0) {
			System.out.println("O numero é negativo");
		}else {
			System.out.println("O numero informado é ZERO!");
		}
	}
}
