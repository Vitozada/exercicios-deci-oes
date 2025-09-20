package ex1;

import java.util.Scanner;

public class Ex11 { // Se for triângulo válido, diga se é equilátero, isósceles ou escaleno.
	public static void main(String[] args) {
//variaveis
		Scanner ler = new Scanner(System.in);
		int primeiroLado, segundolado, terceiroLado, somaDoPrimeiroESegundo, somaDoPrimeiroETerceiro,
				somaDoSegundoETerceiro;
		boolean valido;
		// pegando informações
		System.out.println("informe três lados de um triangulo, sendo o ultimo o terceiro!");
		primeiroLado = ler.nextInt();
		segundolado = ler.nextInt();
		terceiroLado = ler.nextInt();

		// processo
		somaDoPrimeiroESegundo = primeiroLado + segundolado;
		somaDoPrimeiroETerceiro = primeiroLado + terceiroLado;
		somaDoSegundoETerceiro = segundolado + terceiroLado;

		if (somaDoPrimeiroESegundo > terceiroLado && somaDoPrimeiroETerceiro > segundolado
				&& somaDoSegundoETerceiro > primeiroLado) {
			System.out.println("È um triangulo Válido!");
			valido = true;
		} else {
			System.out.println("Não é um triangulo válido");
			valido = false;
			return;
		}
		// verificar o tipo

		if (primeiroLado == segundolado && primeiroLado == terceiroLado) { // EQUILATERO
			System.out.println("ele é um triangulo EQUILATERO");
			
		} else if (primeiroLado == segundolado && primeiroLado != terceiroLado
				|| primeiroLado == terceiroLado && segundolado != primeiroLado
				|| segundolado == terceiroLado && primeiroLado != segundolado) { // ISOSCELES

			System.out.println("ele é um triangulo ISÓCELES");
		}else {
			System.out.println("ele é um triangulo ESCALENO");
		}

	}
}
