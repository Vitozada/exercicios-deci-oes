package ex1;

import java.util.Scanner;

public class Ex10 { // Solicite três lados e verifique se formam um triângulo válido. (Soma de dois
					// lados deve ser maior que o terceiro)

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int primeiroLado, segundolado, terceiroLado, somaDosPrimeiros;
		System.out.println("informe três lados de um triangulo!");
		primeiroLado = ler.nextInt();
		segundolado = ler.nextInt();
		terceiroLado = ler.nextInt();
		//processo
		somaDosPrimeiros = primeiroLado + segundolado;
		
		if (somaDosPrimeiros > terceiroLado ) {
		System.out.println("È um triangulo Válido!");
		}else {
			System.out.println("Não é um triangulo válido");
		}
	}
}
