package ex1;

import java.util.Scanner;

public class Ex3 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int primeiroNumero, segundoNumero;
		String result;
	System.out.println("Informe dois numeros, vamos ver qual é maior");
	primeiroNumero = ler.nextInt();
	segundoNumero = ler.nextInt();
	if (primeiroNumero > segundoNumero) {
		result ="O primeiro numero é maior";
	}else {
		result= "O segundo numero é maior";
	}
	System.out.println(result);
	}
}
