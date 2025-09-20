package ex1;

import java.util.Scanner;

public class ex6 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		int idadeInformada;
		
		System.out.println("Informe a sua idade pra vermos se vc pode se aposentar");
		idadeInformada = ler.nextInt();
		
		if (idadeInformada >= 65) {
			System.out.println("Você pode se aposentar!");
		} else {
			System.out.println("Você não pode se aposentar.");
		}
	}
}
