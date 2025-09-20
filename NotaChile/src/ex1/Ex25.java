package ex1;

import java.util.Scanner;

public class Ex25 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int opcaoFigura;
		
		System.err.println("Insira o numero da figura geometrica que vc quer saber a base");
		System.out.printf("1: Circulo\n2: Quadrado\n3: Retangulo\n");
		opcaoFigura = ler.nextInt();
		
		 switch (opcaoFigura) {
         case 1:
             System.out.print("Digite o raio do círculo: ");
             double raio = ler.nextDouble();
             double areaCirculo = Math.PI * Math.pow(raio, 2);
             System.out.printf("A área do círculo é: %.2f\n", areaCirculo);
             break;

         case 2:
             System.out.print("Digite o lado do quadrado: ");
             double lado = ler.nextDouble();
             double areaQuadrado = Math.pow(lado, 2);
             System.out.printf("A área do quadrado é: %.2f\n", areaQuadrado);
             break;

         case 3:
             System.out.print("Digite a base do retângulo: ");
             double base = ler.nextDouble();
             System.out.print("Digite a altura do retângulo: ");
             double altura = ler.nextDouble();
             double areaRetangulo = base * altura;
             System.out.printf("A área do retângulo é: %.2f\n", areaRetangulo);
             break;


         default:
             System.out.println("Opção inválida. Por favor, escolha 1, 2 ou 3.");
     }
	}
}
