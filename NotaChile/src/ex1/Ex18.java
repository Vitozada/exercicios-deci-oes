package ex1;

import java.util.Scanner;

//Verifique se um ano é bissexto (divisível por 4, mas não por 100, exceto se divisível por 400).
public class Ex18 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int anoInformado;

		System.out.println("informe um ano e vamos ver se ele é bisexto!");
		anoInformado = ler.nextInt();
		
		if ((anoInformado % 400 == 0)  || (anoInformado % 4 == 0 && anoInformado % 100 != 0)) {
			System.out.println("é ano bisexto");
		} else {
			System.out.println("não é bisexto");
		}
}}
