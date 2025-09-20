package ex1;

import java.util.Scanner;

public class Ex14 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in); // variaveis
		int nota;
		char conceito;

		System.out.println("Insira a sua nota e vamos ver qual conceito você se encaixa!");
		nota = ler.nextInt();

		if (nota < 0 || nota > 10) {
			System.err.println("Nota Invalida, por favor insira um valor de 0 a 10 na proxima!");
			return;
		} else {

			if (nota >= 9) {
				conceito = 'A';
			} else if (nota >= 8) {
				conceito = 'B';
			} else if (nota >= 7) {
				conceito = 'c';
			} else if (nota >= 6) {
				conceito = 'D';
			} else {
				conceito = 'E';
			}

		}

		System.out.printf("O conceito da sua nota é:\n%c", conceito);

	}
}
