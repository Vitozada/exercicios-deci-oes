package ex1;

import java.util.Scanner;

public class Ex8 { // divisivel por 3 e por 4
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numeroInformado;
		System.out.println("informe um numero e vamos ver se ele é divisivel por 3 e por 4");
		numeroInformado = ler.nextInt();
		//processo
		if(numeroInformado % 3 == 0 && numeroInformado % 4 == 0) {
			System.out.println("O numero é divisivel tanto por 4 e por 3");
		}else {
			System.out.println("O numero não é divisivel pelo 3 e por 4");
		}
	}
}
