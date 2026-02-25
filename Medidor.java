package aula03Variaveis;

import java.util.Scanner;

public class Medidor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double valor, distancia, litro, total, consumo;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("=== Informe o valor da Gasolina ===");
		valor = ler.nextDouble();
		
		
		System.out.println("=== Informe a distancia percorrida ===");
		distancia = ler.nextDouble();
		
		System.out.println("=== Informe o consumo medio por Km ===");
		consumo = ler.nextDouble();
		//Processamento
		
		litro = distancia/consumo;
		total = litro*valor;

		System.out.println("=== Você gastou " + litro + " litros, e R$" + total);
	}

}
