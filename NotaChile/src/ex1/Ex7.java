package ex1;

import java.util.Scanner;

public class Ex7 { //numero inteiro multiplo de 5
public static void main(String[] args) {
	Scanner ler= new Scanner (System.in);
	int numeroInformado;
	
	System.out.println("Informe um numero e vamos verificar se ele é multiplo de 5");
	numeroInformado = ler.nextInt();
	
	System.out.println( numeroInformado % 5 == 0 ? "Numero é multiplo de 5" : "Numero não é multiplo de 5");
}
}
