package ex1;

import java.util.Scanner;

public class Ex9 { // Peça a idade de uma pessoa e diga se o voto é obrigatório (entre 18 e 70 anos).
public static void main(String[] args) {
	Scanner ler= new Scanner (System.in);
	int idade;
	System.out.println("Informe a suda idade e vamos ver se seu voto é obrigatorio");
	idade = ler.nextInt();
	//processo
	if (idade >= 18 && idade <= 70 ) {
		System.out.println("Seu voto é obrigatorio!!");
	}else {
		System.out.println("Seu voto não é obrigatorio!!");
	}
}
}
