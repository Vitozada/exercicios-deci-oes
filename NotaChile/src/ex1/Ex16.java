package ex1;

import java.util.Scanner;
//Peça três números e informe se o terceiro é igual ao primeiro ou ao segundo.
public class Ex16 { 
public static void main(String[] args) {
	Scanner ler=new Scanner (System.in);
	double numero1, numero2,numero3;
	
	System.out.println("Insira o numero 1");
	numero1 = ler.nextDouble();
	
	System.out.println("Insira o numero 2");
	numero2 = ler.nextDouble();
	
	System.out.println("Insira o numero 3");
	numero3 = ler.nextDouble();
	
	if (numero3 == numero1) {
		System.out.println("o terceiro numero é igual o primeiro numero!");
	}else if (numero3 == numero2) {
		System.out.println("o terceiro numero é igual o segundo numero!");
	}else {
		System.out.println("o terceiro numero não é igual aos demais numeros!");
	}
	}
}
