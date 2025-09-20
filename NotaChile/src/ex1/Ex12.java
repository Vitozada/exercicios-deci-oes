package ex1;

import java.util.Scanner;

public class Ex12 { // compra >500 10%  entre 200 e 500 5% e abaixo de 200 0%
	public static void main(String[] args) {
		
		double valorCompra;
		double descontoDez = 0.10, descontoCinco = 0.05;
		Scanner ler=new Scanner(System.in);
		
		System.out.println("Informe o Valor da sua compra");
		valorCompra = ler.nextInt();
		//processo
		
		if (valorCompra > 500) {
			valorCompra = valorCompra - (valorCompra * descontoDez);
		}else if (valorCompra > 200 && valorCompra < 500) {
			valorCompra = valorCompra - (valorCompra * descontoCinco);
		}else {
			valorCompra = valorCompra;
		}
		
		System.out.printf("O valor da sua compra com desconto é: R$%.2f", valorCompra);
		
		
	}
}
