package ex1;

import java.util.Scanner;

public class Ex5 {
public static void main(String[] args) {
	//Variveis 
	Scanner ler=new Scanner (System.in);
	int nota;
	//pedir numero
	System.out.println("informe a sua nota de 0 a 10");
	nota = ler.nextInt();
	//verificar se passou >=7
	if (nota >= 7) {
		System.out.println("Parabens! você passou!");
	}else {
		System.out.println("Infelizmente você não passou ");
	}
}
}
