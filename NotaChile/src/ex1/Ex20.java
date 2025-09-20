package ex1;

import java.sql.PseudoColumnUsage;
import java.util.Scanner;

public class Ex20 {
	public static void main(String[] args) { // Classifique um número em positivo ou negativo, par ou ímpar, e inteiro ou decimal.
		Scanner ler= new Scanner (System.in);
		double numeroInformado;
		String posNeg, parImpar,inteiroDecimal;
		System.out.println("insira um numero e vamos classificar ele!");
		numeroInformado = ler.nextDouble();
		
		if (numeroInformado == 0) {
			System.err.println("o numero informado é zero, por favor insira outro valor para classificarmos");
			return;
		}else {
			
			if (numeroInformado < 0) {
				posNeg = "Negativo";
			}else {
				posNeg = "Positivo";
			}
			
			if (numeroInformado % 2 == 0) {
				parImpar = "Par";
			}else {
				parImpar = "Impar";
			}
			
			if (numeroInformado % 1 == 0) {
				inteiroDecimal = "Inteiro";
			}else {
				inteiroDecimal = "Decimal";
			}
			
			System.out.printf("O numero informado: %.2f\nÉ %s\nÉ %s\nÉ %s\n", numeroInformado, posNeg, parImpar, inteiroDecimal);
		}
	}
}
