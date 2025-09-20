package ex1;

import java.util.Scanner;

public class Ex4 {
public static void main(String[] args) {
	//variveis
	Scanner ler= new Scanner(System.in);
	int numero1,numero2,numero3;
	String result;
	//pedir
	System.out.println("Informe tres numeros, vamos informar qual é o maior");
	numero1 = ler.nextInt();
	numero2 = ler.nextInt();
	numero3 = ler.nextInt();
	//processo
	if (numero1 > numero2 && numero1 > numero3) {
		result = "o numero 1 é o maior dos tres numeros informados";
	}else if (numero2 > numero3 && numero2 > numero1) {
		result = "numero 2 é o maior entre os tres numeros informados";
	}else {
		result = "numero 3 é o maior entre os tres numeros informados";
	}
	System.out.println(result);
}
}
