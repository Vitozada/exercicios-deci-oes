package ex1;

import java.util.Scanner;

public class Ex13 {
	public static void main(String[] args) { // Leia três números e mostre-os em ordem crescente (sem usar sort).
		Scanner ler = new Scanner(System.in);
		int primeiroNumero, segundoNumero, terceiroNumero;
		int primeiraPosicao = 0, segundaPosicao = 0, terceiraPosicao = 0;

		System.out.println("Insira tres numeros e vamos colocar em ordem crescente");
		primeiroNumero = ler.nextInt();
		segundoNumero = ler.nextInt();
		terceiroNumero = ler.nextInt();

		// processo de colocação
		if (primeiroNumero > segundoNumero && primeiroNumero > terceiroNumero && segundoNumero > terceiroNumero) {
			primeiraPosicao = primeiroNumero;
			segundaPosicao = segundoNumero;
			terceiraPosicao = terceiroNumero;
			System.out.printf("Primeiro: %d\nSegundo:%d\nTerceiro:%d", primeiraPosicao, segundaPosicao,
					terceiraPosicao);
		} else if (primeiroNumero > segundoNumero && primeiroNumero > terceiroNumero
				&& terceiroNumero > segundoNumero) {
			primeiraPosicao = primeiroNumero;
			segundaPosicao = terceiroNumero;
			terceiraPosicao = segundoNumero;

			System.out.printf("Primeiro: %d\nSegundo:%d\nTerceiro:%d", primeiraPosicao, segundaPosicao,
					terceiraPosicao);
		} else if (segundoNumero > terceiroNumero && segundoNumero > primeiroNumero
				&& primeiroNumero > terceiroNumero) {

			primeiraPosicao = segundoNumero;
			segundaPosicao = primeiroNumero;
			terceiraPosicao = terceiroNumero;

			System.out.printf("Primeiro: %d\nSegundo:%d\nTerceiro:%d", primeiraPosicao, segundaPosicao,
					terceiraPosicao);

		} else if (segundoNumero > terceiroNumero && segundoNumero > primeiroNumero
				&& terceiroNumero > primeiroNumero) {

			primeiraPosicao = segundoNumero;
			segundaPosicao = terceiroNumero;
			terceiraPosicao = primeiroNumero;

			System.out.printf("Primeiro: %d\nSegundo:%d\nTerceiro:%d", primeiraPosicao, segundaPosicao,
					terceiraPosicao);

		} else if (terceiroNumero > primeiroNumero && terceiroNumero > segundoNumero & primeiroNumero > segundoNumero) {

			primeiraPosicao = terceiroNumero;
			segundaPosicao = primeiroNumero;
			terceiraPosicao = segundoNumero;

			System.out.printf("Primeiro: %d\nSegundo:%d\nTerceiro:%d", primeiraPosicao, segundaPosicao,
					terceiraPosicao);

		} else {

			primeiraPosicao = terceiroNumero;
			segundaPosicao = segundoNumero;
			terceiraPosicao = primeiroNumero;

			System.out.printf("terceiro: %d\nSegundo:%d\nprimeiro:%d", terceiraPosicao, segundaPosicao, primeiraPosicao	);
		}
	}
}
