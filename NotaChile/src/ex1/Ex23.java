package ex1;

import java.util.Scanner;

public class Ex23 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		final double MEDIA_CARRO = 55.0, MEDIA_BICICLETA = 32.0, MEDIA_ONIBUS = 45.0, MEDIA_AVIAO = 245.0; // variaveis constantes
		int opcaoInformada;
		
		System.err.println("Insira o seu meio de tranporte e vamos mostra qual sua velocidade média!");
		System.out.printf("1: Carro\n2: Bicicleta\n3: Ônibus\n4: Avião\n");
		opcaoInformada = ler.nextInt();
		
		switch (opcaoInformada) {
		case 1:
			System.out.println("A velociade média é: " + MEDIA_CARRO + " KM/H");
			break;
		case 2:
			System.out.println("A velociade média é: " + MEDIA_BICICLETA + " KM/H");
			break;
		case 3:
			System.out.println("A velociade média é: " + MEDIA_ONIBUS + " KM/H");
			break;	
		case 4:
			System.out.println("A velociade média é: " + MEDIA_AVIAO+ " KM/H");
			break;	
		default:
			System.err.println("OPÇÃO INVALIDA!!!");
			
			break;
		}
	}
}