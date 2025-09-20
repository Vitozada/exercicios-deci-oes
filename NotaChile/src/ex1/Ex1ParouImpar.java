package ex1;

import java.util.Scanner;

//Receber um numero e ver se ele é par ou impar
public class Ex1ParouImpar {
	public static void main(String[] args) {
		//variaveis
		Scanner ler = new Scanner(System.in);
		int numero;
		//entrada de dados
		System.out.println("Informe um numero");
		numero = ler.nextInt();
		//processamento
		if (numero % 2 == 0) {
			System.out.println("O numero é par!");
		}else {
			System.out.println("O numero é impar!");
		}
		//resolvendo com ternario
		//System.out.println(numero % 2 == 0 ? "O numero é par" : "O numero é impar");
	}
}
