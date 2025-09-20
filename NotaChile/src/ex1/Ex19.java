package ex1;

import java.util.Scanner;

public class Ex19 {
	public static void main(String[] args) { // insirir a altura com virgula pois é a lingua do OS
		
		Scanner ler = new Scanner(System.in);
		double peso, altura, imc;
		
		System.out.println("Insira seu peso!");
		peso = ler.nextDouble();
		System.out.println("Insira sua altura!");
		altura = ler.nextDouble();
		imc = peso / (altura * altura);
		
		if (imc >= 30) {
			System.out.printf("Seu imc é: %.2f Obesidade", imc);
		}else if (imc >=25 && imc <= 29.9) {
			System.out.printf("Seu imc é: %.2f Sobrepeso", imc);
		}else if (imc >=18.5	 && imc <= 24.9) {
			System.out.printf("Seu imc é: %.2f Normal", imc);
		}else {
			System.out.printf("Seu imc é: %.2f Abaixo do peso", imc);
		}
	}
}
